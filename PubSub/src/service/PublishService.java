package service;

import domain.Message;
import domain.Topic;
import repository.MessageRepository;
import repository.TopicRepository;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class PublishService {

    public TopicRepository topicRepository;
    public MessageRepository messageRepository;

    public PublishService(TopicRepository topicRepository) {
        this.topicRepository = topicRepository;
    }

    public Message publishMessage(String content, String topicId) {
        Topic topic = topicRepository.getById(topicId).orElseThrow(() -> new RuntimeException("Topic with the given id not preset"));
        if(!topic.isActive()){
            throw new RuntimeException("Topic is inactive");
        }

        //create a message
        Message message = new Message(content, topicId);
        messageRepository.save(message);
        
        //Background Notification processing
        // by default it uses the fork join common poll
        // we can use the executor service to controll the thread pool size
        CompletableFuture.runAsync(() -> {
            processMessageDeliveryAsync(message, topic);
        });
        return message;

    }

    private void processMessageDeliveryAsync(Message message, Topic topic) {
        topic.getMessageSubject().notify(message);
        System.out.println("Backgroud processing is completed all the messsage id deliverd");
    }
}
