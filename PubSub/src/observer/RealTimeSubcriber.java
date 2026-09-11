package observer;

import domain.Message;

public class RealTimeSubcriber implements  SubscriberObserver{

    private String connectionId;
    private String subscriberId;

    public RealTimeSubcriber(String connectionId, String subscriberId) {
        this.connectionId = connectionId;
        this.subscriberId = subscriberId;
    }

    @Override
    public void update(Message message) {
        System.out.println("Sending real time message "+subscriberId+" the message id "+message.getId());
    }
}
