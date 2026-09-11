package controller;

import domain.Subscriber;
import service.SubscriberService;

public class SubscriberController {
    private SubscriberService subscriberService;

    public SubscriberController(SubscriberService subscriberService) {
        this.subscriberService = subscriberService;
    }

    public Subscriber register(String name, String email){
        return subscriberService.register(name, email);
    }

    public void goOnline(String subscriberId, String connectionId){
        subscriberService.goOnline(subscriberId, connectionId);
    }
}
