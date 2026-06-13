package ru.practice.cardnotification.repository;

import ru.practice.cardnotification.client.Client;

import java.util.ArrayList;
import java.util.List;

public class ClientRepository implements ClientStorage {

    private final List<Client> clients = new ArrayList<>();

    @Override
    public void addClient(Client client) {

        for (Client existingClient : clients) {

            if (existingClient.getEmail()
                    .equalsIgnoreCase(client.getEmail())) {

                throw new IllegalArgumentException(
                        "Client with email "
                                + client.getEmail()
                                + " already exists"
                );
            }
        }

        clients.add(client);
    }

    @Override
    public List<Client> getAllClients() {
        return clients;
    }
}