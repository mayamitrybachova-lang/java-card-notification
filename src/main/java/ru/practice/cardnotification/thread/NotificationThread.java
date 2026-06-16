package ru.practice.cardnotification.thread;

import ru.practice.cardnotification.card.Card;
import ru.practice.cardnotification.repository.CardStorage;
import ru.practice.cardnotification.service.CardReissueService;
import ru.practice.cardnotification.service.NotificationService;

import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

public class NotificationThread extends Thread {

    private final NotificationService notificationService;
    private final CardReissueService cardReissueService;

    public NotificationThread(
            NotificationService notificationService,
            CardStorage cardRepository) {

        this.notificationService = notificationService;

        this.cardReissueService =
                new CardReissueService(cardRepository);
    }

    @Override
    public void run() {

        while (true) {

            List<Card> expiredCards =
                    notificationService.findExpiredCards();

            for (Card card : expiredCards) {

                writeNotification(card);

                Card newCard =
                        cardReissueService.reissueCard(card);

                System.out.println(
                        "Создана новая карта: "
                                + newCard.getCardNumber()
                );
            }

            try {

                Thread.sleep(10000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    private void writeNotification(Card card) {

        try (OutputStreamWriter writer =
                     new OutputStreamWriter(
                             new FileOutputStream(
                                     "notifications.txt",
                                     true
                             ),
                             StandardCharsets.UTF_8
                     )) {

            writer.write(
                    LocalDate.now()
                            + System.lineSeparator()
            );

            writer.write(
                    "Карта "
                            + card.getCardNumber()
                            + " клиента "
                            + card.getClient().getFullName()
                            + " просрочена"
                            + System.lineSeparator()
            );

            writer.write(
                    "Автоматически выпущена новая карта"
                            + System.lineSeparator()
                            + System.lineSeparator()
            );

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}