package ru.practice.cardnotification.repository;

import ru.practice.cardnotification.client.Client;

import java.util.List;

public interface ClientStorage {

    void addClient(Client client);

    List<Client> getAllClients();
}