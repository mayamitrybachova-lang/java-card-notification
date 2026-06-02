package ru.practice.cardnotification.repository;

import ru.practice.cardnotification.card.Card;

import java.util.ArrayList;
import java.util.List;

public class CardRepository {

    private final List<Card> cards = new ArrayList<>();

    public void addCard(Card card) {
        cards.add(card);
    }

    public List<Card> getAllCards() {
        return cards;
    }
}