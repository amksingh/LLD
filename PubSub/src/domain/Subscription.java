package domain;

public class Subscription {
    private String id;
    private String topicId;
    private String subscriberId;
    private boolean isActive;
    private long createdAt;

    public Subscription(String id, String topicId, String subscriberId, boolean isActive, long createdAt) {
        this.id = id;
        this.topicId = topicId;
        this.subscriberId = subscriberId;
        this.isActive = isActive;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public String getTopicId() {
        return topicId;
    }

    public String getSubscriberId() {
        return subscriberId;
    }

    public boolean isActive() {
        return isActive;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
