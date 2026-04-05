package observer;
import java.util.ArrayList;

public class Publisher {
    private ArrayList<Subscriber> subscribers;
    private ArrayList<Subscriber> removingSubscribers;

    public Publisher() {
        subscribers = new ArrayList<>();
        removingSubscribers = new ArrayList<>();
    }

    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void unsubscribe(Subscriber subscriber) {
        removingSubscribers.add(subscriber);
    }

    private void removeSubscribers(){
        for (int i = removingSubscribers.size() - 1; i >= 0; i--){
            subscribers.remove(removingSubscribers.get(i));
            removingSubscribers.remove(i);
        }
    }


    public void sendNotification(String state) {
        for (Subscriber subscriber : subscribers) {
            boolean shouldRemove = subscriber.beNotified(state);
            if (shouldRemove) unsubscribe(subscriber);
            
        }
        removeSubscribers();
    }
}
