package observer;

import domain.Message;
import domain.Subscriber;

import java.util.ArrayList;
import java.util.List;

public class MessageSubject {
    private List<SubscriberObserver> emailSubscriber;
    private List<SubscriberObserver> realTimeSubscriber;

    public MessageSubject() {
        this.emailSubscriber = new ArrayList<>();
        this.realTimeSubscriber = new ArrayList<>();
    }

    public List<SubscriberObserver> getEmailSubscriber() {
        return emailSubscriber;
    }

    public List<SubscriberObserver> getRealTimeSubscriber() {
        return realTimeSubscriber;
    }

    public void addEmailSubcriber(SubscriberObserver subscriberObserver){
        this.emailSubscriber.add(subscriberObserver);
    }
    public void removeEmailSubscriber(SubscriberObserver observer){
        this.emailSubscriber.remove(observer);
    }

    public void addRealTimeSubcriber(SubscriberObserver observer){
        this.realTimeSubscriber.add(observer);
    }
    public void removeRealTimeSubscriber(SubscriberObserver observer){
        this.realTimeSubscriber.remove(observer);
    }
    public void notify(Message message){
        notifyEmailSubscriber(message);
        notifyRealTimeSubscriber(message);
    }

    private void notifyEmailSubscriber(Message message) {
        for(SubscriberObserver observer : emailSubscriber){
            observer.update(message);
        }
    }

    private void notifyRealTimeSubscriber(Message message) {
        for(SubscriberObserver observer: realTimeSubscriber){
            observer.update(message);
        }
    }
}
