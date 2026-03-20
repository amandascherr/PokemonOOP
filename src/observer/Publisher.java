package observer;
import java.util.ArrayList;

public abstract class Publisher {
    private ArrayList<Subscriber> subscribers;

    public Publisher() {
        subscribers = new ArrayList<>();
    }

    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void unsubscribe() {
        subscribers.remove(subscribers);
    }

    public void sendNotification() {
        for (Subscriber subscriber : subscribers) {
            subscriber.beNotified();
        }
    }
}
