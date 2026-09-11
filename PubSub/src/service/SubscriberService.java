package service;

import domain.Subscriber;
import domain.Subscription;
import observer.RealTimeSubcriber;
import repository.SubscriberRepository;
import repository.SubscriptionRepository;
import repository.TopicRepository;

import java.util.List;

public class SubscriberService {


    private SubscriberRepository subscriberRepository;
    private SubscriptionRepository subscriptionRepository;
    private TopicRepository topicRepository;

    public SubscriberService(SubscriberRepository subscriberRepository, SubscriptionRepository subscriptionRepository, TopicRepository topicRepository) {
        this.subscriberRepository = subscriberRepository;
        this.subscriptionRepository = subscriptionRepository;
        this.topicRepository = topicRepository;
    }

    public Subscriber register(String name, String email) {
        Subscriber subscriber = new Subscriber(name, true, email, null);
        return subscriberRepository.save(subscriber);
    }

    public void goOnline(String subscriberId, String connectionId) {
        Subscriber subscriber = subscriberRepository.findById(subscriberId)
                .orElseThrow(() -> {
                    new RuntimeException("Subscriber not presetn");
                    return null;
                });
        subscriber.setOnline(true);
        subscriberRepository.save(subscriber);

        //we need to add them to the messageObserver of each topic
        List<Subscription> subscriptionList = subscriptionRepository.findBySubscirberId(subscriberId);
        for (Subscription subscription : subscriptionList) {
            String topicId = subscription.getTopicId();
            topicRepository.getById(topicId).ifPresent(topic -> {
                RealTimeSubcriber realTimeSubcriber = new RealTimeSubcriber(connectionId, subscriberId);
                topic.getMessageSubject().addRealTimeSubcriber(realTimeSubcriber);
            });
        }

    }

    public  void goOffline(String subscriberId){
        Subscriber subscriber = subscriberRepository.findById(subscriberId)
                .orElseThrow(() -> new RuntimeException("Subscriber not presetn"));
        subscriber.setOnline(false);
        subscriberRepository.save(subscriber);
        List<Subscription> subscriptionList = subscriptionRepository.findBySubscirberId(subscriberId);
        for (Subscription subscription : subscriptionList) {
            String topicId = subscription.getTopicId();
            topicRepository.getById(topicId).ifPresent(topic -> {
                topic.getMessageSubject().removeRealTimeSubscriber(null);
            });
        }
    }
}
