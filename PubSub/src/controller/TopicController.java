package controller;

import domain.Topic;
import repository.TopicRepository;
import service.TopicService;

public class TopicController {

    private TopicService topicService;

    public Topic createTopic(String name){
        return topicService.createTopic(name);
    }

    public void deactivateTopic(String topicId){
        topicService.deactivateTopic(topicId);
    }
}
