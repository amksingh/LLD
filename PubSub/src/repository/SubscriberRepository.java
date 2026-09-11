package repository;

import domain.Subscriber;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class SubscriberRepository {

    Map<String, Subscriber> subscriberMap = new ConcurrentHashMap<>();


    public Subscriber save(Subscriber subscriber) {
        subscriberMap.put(subscriber.getId(), subscriber);
        return  subscriber;
    }

    public Optional<Subscriber> findById(String subscriberId){
        return Optional.ofNullable(subscriberMap.get(subscriberId));
    }

}
