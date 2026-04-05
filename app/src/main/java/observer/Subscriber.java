package observer;

public abstract class Subscriber {
    /*
        Método para receber o evento do publisher sempre que chamado.
    */
    public abstract boolean  beNotified(String state);
}