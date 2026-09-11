package domain;

import observer.MessageSubject;

import java.time.LocalDateTime;
import java.util.UUID;

public class Topic {

    private String id;
    private String name;
    private boolean isActive;
    private long createdAt;
    private MessageSubject messageSubject;

    public Topic(String name, boolean isActive) {
        this.name = name;
        this.isActive = isActive;
        this.id = UUID.randomUUID().toString();
        this.createdAt = System.currentTimeMillis();
        this.messageSubject = new MessageSubject();
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return isActive;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public MessageSubject getMessageSubject() {
        return messageSubject;
    }
}
