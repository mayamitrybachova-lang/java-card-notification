package ru.practice.cardnotification.card;

import ru.practice.cardnotification.client.Client;

import java.time.LocalDate;

public class Card {

    private Long id;
    private String cardNumber;

    private LocalDate issueDate;
    private LocalDate expirationDate;

    private Client client;

    private boolean active;

    public Card(Long id,
                String cardNumber,
                LocalDate issueDate,
                LocalDate expirationDate,
                Client client) {

        this.id = id;
        this.cardNumber = cardNumber;
        this.issueDate = issueDate;
        this.expirationDate = expirationDate;
        this.client = client;
        this.active = true;
    }

    public Long getId() {
        return id;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public Client getClient() {
        return client;
    }

    public String getClientName() {
        return client.getFullName();
    }

    public String getStatus() {
        return active ? "ACTIVE" : "CLOSED";
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate() {
        this.active = false;
    }
    public boolean isExpired() {

        return expirationDate.isBefore(LocalDate.now())
                || expirationDate.isEqual(LocalDate.now());
    }
}
