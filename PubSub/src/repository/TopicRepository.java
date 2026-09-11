package repository;

import domain.Message;
import domain.Topic;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class TopicRepository {

    Map<String, Topic> topicMap = new ConcurrentHashMap<>();

    public Optional<Topic> getById(String id){
        return Optional.ofNullable(topicMap.get(id));
    }

    public Topic save(Topic topic) {
        topicMap.putIfAbsent(topic.getId(), topic);
        return topic;
    }
}
