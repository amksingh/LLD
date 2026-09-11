package domain;

import java.util.UUID;

public class Message {
    private String id;
    private String content;
    private String topicId;
    private long createAt;

    public Message(String content, String topicId) {
        this.content = content;
        this.topicId = topicId;
        this.id = UUID.randomUUID().toString();
        this.createAt = System.currentTimeMillis();
    }

    public String getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public String getTopicId() {
        return topicId;
    }

    public long getCreateAt() {
        return createAt;
    }


}
