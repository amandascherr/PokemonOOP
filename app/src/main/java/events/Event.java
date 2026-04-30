package events;

/**
 * Classe que representa de um evento
 * 
 * @version 4.0
 */
public abstract class Event {

  /**
   * Construtor padrão da classe
   */
  public Event() {
  }

  /**
   * Executa um evento
   */
  public abstract void start();
}
