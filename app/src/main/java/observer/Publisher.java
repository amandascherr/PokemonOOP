package observer;
import java.util.ArrayList;

/**
 * Classe abstrata publisher do padrão de projeto observer para implementação de efeitos de combate
 * 
 * @version 1.0
 */
public class Publisher {

    /** Lista de subscribers que serão notificados pelo publisher */
    private ArrayList<Subscriber> subscribers;
    private ArrayList<Subscriber> removingSubscribers;

    /**
     * Construtor da classe publisher
     */
    public Publisher() {
        subscribers = new ArrayList<>();
        removingSubscribers = new ArrayList<>();
    }
    

    /**
     * Adiciona subscribers ao Publisher
     * 
     * @param subscriber Inscrito que reagirá ao evento
     */
    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }


    /**
     * Adiciona subscribers a uma fila de remoção
     * 
     * @param subscriber Inscrito que será removido
     */
    public void unsubscribe(Subscriber subscriber) {
        removingSubscribers.add(subscriber);
    }


    /**
     * Remove definitvamente os subscribers na fila de remoção
     * 
     * @param subscriber Inscrito que será removido
     */
    private void removeSubscribers(){
        for (int i = removingSubscribers.size() - 1; i >= 0; i--){
            subscribers.remove(removingSubscribers.get(i));
            removingSubscribers.remove(i);
        }
    }

    /**
     * Envia uma call para os subscribers
     * 
     * @param state Evento que disparou a call
     */
    public void sendNotification(String state) {
        for (Subscriber subscriber : subscribers) {
            boolean shouldRemove = subscriber.beNotified(state);
            if (shouldRemove) unsubscribe(subscriber);
            
        }
        removeSubscribers();
    }
}
