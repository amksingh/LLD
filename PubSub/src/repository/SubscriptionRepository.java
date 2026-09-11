package repository;

import domain.Subscription;
import domain.Topic;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class SubscriptionRepository {
    Map<String, Subscription> subscriptionMap = new ConcurrentHashMap<>();
    Map<String,List<Subscription>> subcriber_subscription = new ConcurrentHashMap<>();
    Map<String, List<Topic>> topic_subscription = new ConcurrentHashMap<>();

    public Subscription save(Subscription subscription){
        subscriptionMap.put(subscription.getId(), subscription);
        return subscription;
    }
    public List<Subscription> findBySubscirberId(String subscriberId) {
        return subscriptionMap.values().stream()
                .filter(sub -> sub.getSubscriberId().equals(subscriberId)
                && sub.isActive())
                .collect(Collectors.toList());
    }

    public List<Subscription> findByTopicId(String topicId){
        return subscriptionMap.values().stream()
                .filter(sub -> sub.getTopicId().equals(topicId) &&
                        sub.isActive())
                .toList();
    }
}
