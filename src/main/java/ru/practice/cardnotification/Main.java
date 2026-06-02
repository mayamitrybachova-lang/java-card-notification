package ru.practice.cardnotification;

import ru.practice.cardnotification.card.Card;
import ru.practice.cardnotification.client.Client;
import ru.practice.cardnotification.repository.CardRepository;
import ru.practice.cardnotification.repository.ClientRepository;
import ru.practice.cardnotification.service.NotificationService;

import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        ClientRepository clientRepository = new ClientRepository();
        CardRepository cardRepository = new CardRepository();

        Client client1 = new Client(
                1L,
                "Иван Иванов",
                "ivan@mail.Фru"
        );

        clientRepository.addClient(client1);


        Card card1 = new Card(
                1L,
                "1234567890123456",
                LocalDate.of(2024, 12, 31),
                client1
        );

        Card card2 = new Card(
                2L,
                "1111222233334444",
                LocalDate.of(2028, 12, 31),
                client1
        );

        cardRepository.addCard(card1);
        cardRepository.addCard(card2);

        cardRepository.deactivateCard(1L);



        NotificationService notificationService =
                new NotificationService(cardRepository);

        List<Card> expiredCards =
                notificationService.findExpiredCards();

        System.out.println("Просроченные карты:");

        for (Card card : expiredCards) {
            System.out.println(
                    card.getCardNumber()
                            + " "
                            + card.getClient().getFullName()
            );
        }
    }
}