package domain;

public class MessageDelivery {
    private String id;
    private String messageId;
    private  String subscriberId;
    private DeliveryChannel channel;
    private DeliveryStatus status;
    private long createdAt;
    private Long acknowledgeAt;

    public MessageDelivery(String messageId, String subscriberId, DeliveryChannel channel, DeliveryStatus status, Long acknowledgeAt) {
        this.messageId = messageId;
        this.subscriberId = subscriberId;
        this.channel = channel;
        this.status = status;
        this.acknowledgeAt = acknowledgeAt;
    }

    public Long getAcknowledgeAt() {
        return acknowledgeAt;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public DeliveryStatus getStatus() {
        return status;
    }

    public DeliveryChannel getChannel() {
        return channel;
    }

    public String getSubscriberId() {
        return subscriberId;
    }

    public String getMessageId() {
        return messageId;
    }

    public String getId() {
        return id;
    }

    public void setChannel(DeliveryChannel channel) {
        this.channel = channel;
    }

    public void setStatus(DeliveryStatus status) {
        this.status = status;
    }

    public void setAcknowledgeAt(Long acknowledgeAt) {
        this.acknowledgeAt = acknowledgeAt;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }
}
