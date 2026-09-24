package repository;

import domain.Card;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class CardRepository {

    Map<String, Card> repository = new ConcurrentHashMap<>();

    public Optional getCard(String cardId){
        return Optional.ofNullable(repository.get(cardId));
    }

    public void save(Card id) {
        repository.put(id.getId(), id);
    }
}
