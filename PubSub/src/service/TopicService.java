package service;

import domain.Topic;
import repository.TopicRepository;

public class TopicService {
    private TopicRepository topicRepository;

    public TopicService(TopicRepository topicRepository) {
        this.topicRepository = topicRepository;
    }

    public Topic createTopic(String name) {
        Topic topic = new Topic("FreeLife", true);
        return topicRepository.save(topic);
    }

    public void deactivateTopic(String topicId) {
        Topic topic = topicRepository.getById(topicId).orElseThrow(() ->{
        throw new RuntimeException("Topic is not available");});

        topic.setActive(false);
        topicRepository.save(topic);
    }

}
