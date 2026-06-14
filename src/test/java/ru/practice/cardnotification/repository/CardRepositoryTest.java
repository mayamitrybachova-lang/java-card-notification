package ru.practice.cardnotification.repository;

import org.junit.jupiter.api.Test;
import ru.practice.cardnotification.card.Card;
import ru.practice.cardnotification.client.Client;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class CardRepositoryTest {

    @Test
    void shouldDeactivateCard() {

        CardRepository repository = new CardRepository();

        Client client =
                new Client(
                        1L,
                        "Ivan",
                        "ivan@mail.ru",
                        LocalDate.of(1990, 1, 1)
                );

        Card card =
                new Card(
                        1L,
                        "1234567890123456",
                        LocalDate.of(2024, 1, 1),
                        LocalDate.of(2026, 12, 31),
                        client
                );

        repository.addCard(card);

        repository.deactivateCard(1L);

        assertFalse(card.isActive());
    }
}