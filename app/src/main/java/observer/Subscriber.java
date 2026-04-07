package observer;

/**
 * Classe abstrata subscriber do padrão de projeto observer para implementação de efeitos de combate
 * 
 * @version 1.0
 */
public abstract class Subscriber {

    /**
     * Construtor padrão da classe Subscriber
     */
    public Subscriber() {
    }

    /**
     * Método para receber o evento do publisher sempre que chamado
     * 
     * @param state Evento a ser notificado
     * @return True se os acúmulos do efeito acabaram, e False se não
     */
    public abstract boolean beNotified(String state);
}