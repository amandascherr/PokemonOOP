package events;

import events.strategy.Context;

/**
 * Classe abstrata para representar uma escolha
 * 
 * @version 1.0
 */
public abstract  class Choice extends Event{
 
  /** É o context que chama as Strategy para cada escolha */
  protected Context context;
  /** Variável do Jogador */

  /**
   * Construtor da classe
   */
  public Choice(){
    context = new Context();
  }

  /**
   * Classe para ler o input
   * @return Escolha do jogador
   */
  protected abstract int input();
}
