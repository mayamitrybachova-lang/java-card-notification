package ru.practice.cardnotification.repository;

import org.junit.jupiter.api.Test;
import ru.practice.cardnotification.client.Client;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class ClientRepositoryTest {

    @Test
    void shouldThrowExceptionWhenDuplicateEmailAdded() {

        ClientRepository repository = new ClientRepository();

        Client client1 =
                new Client(1L, "Ivan", "ivan@mail.ru");

        Client client2 =
                new Client(2L, "Ivan2", "ivan@mail.ru");

        repository.addClient(client1);

        assertThrows(
                IllegalArgumentException.class,
                () -> repository.addClient(client2)
        );
    }
}