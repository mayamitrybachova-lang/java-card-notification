package ru.practice.cardnotification.thread;

import ru.practice.cardnotification.card.Card;
import ru.practice.cardnotification.service.NotificationService;

import java.util.List;

public class NotificationThread extends Thread {

    private final NotificationService notificationService;

    public NotificationThread(
            NotificationService notificationService) {

        this.notificationService =
                notificationService;
    }

    @Override
    public void run() {

        while (true) {

            List<Card> expiredCards =
                    notificationService.findExpiredCards();

            System.out.println(
                    "=== Notification Check ==="
            );

            for (Card card : expiredCards) {

                System.out.println(
                        "Notification sent to "
                                + card.getClient()
                                .getEmail()
                );

                System.out.println(
                        "Card "
                                + card.getCardNumber()
                                + " expired"
                );

                card.deactivate();

                System.out.println(
                        "Card deactivated"
                );
            }

            try {

                Thread.sleep(10000);

            } catch (InterruptedException e) {

                Thread.currentThread()
                        .interrupt();

                break;
            }
        }
    }
}