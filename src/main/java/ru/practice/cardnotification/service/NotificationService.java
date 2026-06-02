package ru.practice.cardnotification.service;

import ru.practice.cardnotification.card.Card;
import ru.practice.cardnotification.repository.CardRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private final CardRepository cardRepository;

    public NotificationService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public List<Card> findExpiredCards() {

        List<Card> expiredCards = new ArrayList<>();

        for (Card card : cardRepository.getAllCards()) {

            if (!card.isActive()) {
                continue;
            }

            if (card.getExpirationDate().isBefore(LocalDate.now())
                    || card.getExpirationDate().isEqual(LocalDate.now())) {

                expiredCards.add(card);
            }
        }

        return expiredCards;
    }
}