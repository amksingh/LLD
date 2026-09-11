package service;

import domain.Subscription;
import repository.SubscriptionRepository;

import java.util.UUID;

public class SubscriptionService {

    private SubscriptionRepository subscriptionRepository;

    public SubscriptionService(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    public Subscription subscribeToTopic(String topicId, String subscriberId) {
        //check topic and subcriber are present
        // create subscription
        Subscription subscription = new Subscription(UUID.randomUUID().toString(),
                topicId, subscriberId, true, System.currentTimeMillis());
        subscriptionRepository.save(subscription);
        //now add this to topic messageObserver
        //emailsubcriber
        //add to realtimeifOnline
        return subscription;
    }

    public void unsubscribeToTopic(String topicId, String subscriberId) {
        //unsubscribe create a method in the subcripiton to delet or mark inactive
    }
}
