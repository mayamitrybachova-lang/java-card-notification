package ru.practice.cardnotification.repository;

import ru.practice.cardnotification.client.Client;

import java.util.ArrayList;
import java.util.List;

public class ClientRepository implements ClientStorage {

    private final List<Client> clients = new ArrayList<>();

    @Override
    public void addClient(Client client) {

        Client existingClient =
                findByEmail(client.getEmail());

        if (existingClient != null) {

            throw new IllegalArgumentException(
                    "CLIENT_EXISTS:" +
                            existingClient.getId()
            );
        }

        clients.add(client);
    }

    public Client findByEmail(String email) {

        for (Client client : clients) {

            if (client.getEmail()
                    .equalsIgnoreCase(email)) {

                return client;
            }
        }

        return null;
    }

    @Override
    public List<Client> getAllClients() {
        return clients;
    }
}