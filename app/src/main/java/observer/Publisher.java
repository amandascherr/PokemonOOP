package observer;
import java.util.ArrayList;

public class Publisher {
    private ArrayList<Subscriber> subscribers;
    private ArrayList<Subscriber> removingSubscribers;

    public Publisher() {
        subscribers = new ArrayList<>();
        removingSubscribers = new ArrayList<>();
    }
    
    /*
        Adiciona subscribers ao Publisher
        @param subscriber -> Evento a ocorrer
    */
    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    /*
        Adiciona subscribers a uma fila de remoção.
        @param subscriber -> Evento a ser removido

    */
    public void unsubscribe(Subscriber subscriber) {
        removingSubscribers.add(subscriber);
    }


    /*
        Remove definitvamente os subscribers na fila.
    */
    private void removeSubscribers(){
        for (int i = removingSubscribers.size() - 1; i >= 0; i--){
            subscribers.remove(removingSubscribers.get(i));
            removingSubscribers.remove(i);
        }
    }

     /*
        Envia uma call para os subscribers ao fim de algum turno.
        @param state faz referencia ao estado do jogo, nesse caso, de quem foi o turno finalizado.
    */
    public void sendNotification(String state) {
        for (Subscriber subscriber : subscribers) {
            boolean shouldRemove = subscriber.beNotified(state);
            if (shouldRemove) unsubscribe(subscriber);
            
        }
        removeSubscribers();
    }
}
