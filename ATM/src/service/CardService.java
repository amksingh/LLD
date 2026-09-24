package service;

import domain.Card;
import repository.CardRepository;

public class CardService {

    public CardRepository cardRepository;
    public Card getCard(String cardId) {
        return (Card) cardRepository.getCard(cardId).orElse(null);
    }

    public boolean authenticatCard(String cardId, String pin) {
        Card card = getCard(cardId);
        if(card == null){
            System.out.println("card not found");
            return false;
        }
        boolean isValidPin = true;

        if(isValidPin){
            card.resetPinRetries();
        }else{
            card.decrementPinRetries();
        }
        cardRepository.save(card);
        return isValidPin;
    }
}
