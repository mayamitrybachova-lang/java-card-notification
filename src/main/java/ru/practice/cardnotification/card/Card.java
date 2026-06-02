package ru.practice.cardnotification.card;

import ru.practice.cardnotification.client.Client;
import java.time.LocalDate;

public class Card {

    private Long id;
    private String cardNumber;
    private LocalDate expirationDate;
    private Client client;

    public Card(Long id,
                String cardNumber,
                LocalDate expirationDate,
                Client client) {
        this.id = id;
        this.cardNumber = cardNumber;
        this.expirationDate = expirationDate;
        this.client = client;
    }

    public Long getId() {
        return id;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public Client getClient() {
        return client;
    }
}