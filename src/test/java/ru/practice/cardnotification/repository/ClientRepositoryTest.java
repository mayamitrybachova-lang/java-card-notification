package ru.practice.cardnotification.repository;

import org.junit.jupiter.api.Test;
import ru.practice.cardnotification.client.Client;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class ClientRepositoryTest {

    @Test
    void shouldThrowExceptionWhenDuplicateEmailAdded() {

        ClientRepository repository = new ClientRepository();

        Client client1 =
                new Client(
                        1L,
                        "Ivan",
                        "ivan@mail.ru",
                        LocalDate.of(1990, 1, 1)
                );

        Client client2 =
                new Client(
                        2L,
                        "Ivan2",
                        "ivan@mail.ru",
                        LocalDate.of(1995, 5, 5)
                );

        repository.addClient(client1);

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.addClient(client2)
        );
    }
}