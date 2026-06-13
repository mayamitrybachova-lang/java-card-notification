package ru.practice.cardnotification.service;

import ru.practice.cardnotification.card.Card;
import ru.practice.cardnotification.repository.CardRepository;

import java.time.LocalDate;

public class CardReissueService {

    private final CardRepository cardRepository;

    public CardReissueService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public Card reissueCard(Card oldCard) {

        oldCard.deactivate();

        Card newCard = new Card(
                oldCard.getId() + 1000,
                oldCard.getCardNumber() + "_NEW",
                LocalDate.now().plusYears(3),
                oldCard.getClient()
        );

        cardRepository.addCard(newCard);

        return newCard;
    }
}