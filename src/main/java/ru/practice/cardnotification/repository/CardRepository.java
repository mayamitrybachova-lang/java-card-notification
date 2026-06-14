package ru.practice.cardnotification.repository;

import ru.practice.cardnotification.card.Card;

import java.util.ArrayList;
import java.util.List;

public class CardRepository implements CardStorage {

    private final List<Card> cards = new ArrayList<>();

    @Override
    public void addCard(Card card) {

        Card existingCard =
                findByCardNumber(
                        card.getCardNumber()
                );

        if (existingCard != null) {

            throw new IllegalArgumentException(
                    "Card number already exists"
            );
        }

        cards.add(card);
    }

    public Card findByCardNumber(
            String cardNumber) {

        for (Card card : cards) {

            if (card.getCardNumber()
                    .equals(cardNumber)) {

                return card;
            }
        }

        return null;
    }

    @Override
    public List<Card> getAllCards() {
        return cards;
    }

    @Override
    public void deactivateCard(Long cardId) {

        for (Card card : cards) {

            if (card.getId().equals(cardId)) {
                card.deactivate();
                return;
            }
        }

        throw new IllegalArgumentException(
                "Card with id " + cardId + " not found"
        );
    }
}