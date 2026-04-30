package events;

import java.util.Random;
import java.util.Scanner;

import events.strategy.Context;
import tools.Printer;

public abstract  class Choice extends Event{
 
  /** É o context que chama as Strategy para cada escolha */
  protected Context context;
  /** Variável do Jogador */

  public Choice(){
    context = new Context();
  }

  /**
   * Classe para ler o input
   * @return Escolha do jogador
   */
  protected abstract int input();
}
