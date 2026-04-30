package map;

import events.Event;

/**
 * Classe para controlar as informações de um nó no mapa.
 * 
 * @version 4.0
 */
public class NodeLevel {
  
    /** Lista de inimigos do nível */
    /** Nome do nível */
    private String name;

    /** Evento do nível */
    private Event event;

    /**
     * Construtor da Classe NodeLevel
     * 
     * @param name Nome do nível
     * @param event evento do nível
     */
    public NodeLevel(String name, Event event){
      this.name = name;
      this.event = event;
    }
    
    /**
     * Inicia o evento
     */
    public void start(){
      event.start();
    }

    /**
     * Retorna o nome do nível
     * 
     * @return name Nome do nível
     */
    public String getName(){
      return this.name;
    }
}
