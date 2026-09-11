package controller;

import domain.Message;
import jdk.jfr.MemoryAddress;
import service.PublishService;

public class PublishController {

    private PublishService publishService;

    public PublishController(PublishService publishService) {
        this.publishService = publishService;
    }

    public Message publishMessage(String content, String topicId){
        return publishService.publishMessage(content, topicId);
    }
}
