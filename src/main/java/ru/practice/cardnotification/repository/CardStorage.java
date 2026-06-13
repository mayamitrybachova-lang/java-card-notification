package ru.practice.cardnotification.repository;

import ru.practice.cardnotification.card.Card;

import java.util.List;

public interface CardStorage {

    void addCard(Card card);

    List<Card> getAllCards();

    void deactivateCard(Long cardId);
}