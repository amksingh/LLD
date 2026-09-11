package repository;

import domain.Message;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MessageRepository {

    private Map<String, Message> messageMap = new ConcurrentHashMap<>();

    public void save(Message message){
        messageMap.putIfAbsent(message.getId(), message);
    }
}
