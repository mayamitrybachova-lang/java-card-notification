package ru.practice.cardnotification;

import ru.practice.cardnotification.card.Card;
import ru.practice.cardnotification.client.Client;
import ru.practice.cardnotification.repository.CardRepository;
import ru.practice.cardnotification.repository.ClientRepository;
import ru.practice.cardnotification.service.NotificationService;
import ru.practice.cardnotification.thread.NotificationThread;
import ru.practice.cardnotification.service.CardReissueService;
import ru.practice.cardnotification.repository.ClientStorage;
import ru.practice.cardnotification.repository.CardStorage;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        ClientStorage clientRepository = new ClientRepository();
        CardStorage cardRepository = new CardRepository();

        Client client1 = new Client(
                1L,
                "Иван Иванов",
                "ivan@mail.ru",
                LocalDate.of(1995, 5, 15)
        );

        clientRepository.addClient(client1);

        Card card1 = new Card(
                1L,
                "1234567890123456",
                LocalDate.of(2022, 1, 1),
                LocalDate.of(2024, 12, 31),
                client1
        );

        Card card2 = new Card(
                2L,
                "1111222233334444",
                LocalDate.of(2025, 1, 1),
                LocalDate.of(2028, 12, 31),
                client1
        );

        cardRepository.addCard(card1);
        cardRepository.addCard(card2);

        CardReissueService reissueService =
                new CardReissueService(cardRepository);

        Card newCard =
                reissueService.reissueCard(card1);

        System.out.println(
                "New card created: "
                        + newCard.getCardNumber()
        );

        NotificationService notificationService =
                new NotificationService(cardRepository);

        NotificationThread notificationThread =
                new NotificationThread(notificationService);

        notificationThread.start();
    }
}