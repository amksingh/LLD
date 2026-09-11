package observer;

import domain.Message;

public class EmailSubcriber implements  SubscriberObserver{

    private String email;

    public EmailSubcriber(String email) {
        this.email = email;
    }

    @Override
    public void update(Message message) {
        System.out.println("Sending the email "+ email +" with message id "+message.getId());
    }
}
