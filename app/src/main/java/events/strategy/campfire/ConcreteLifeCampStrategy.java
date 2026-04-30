package events.strategy.campfire;

import entities.Hero;
import events.strategy.Strategy;
import tools.Printer;

public class ConcreteLifeCampStrategy implements Strategy {

  /**
   * Execute o recuperar vida da Fogueira.
   */
  @Override
  public void execute(Hero myPokemon) {
     Printer.clearTerminal();
    Printer.typingEffect("Voce está na fogueira...\n", 30);
    Printer.typingEffect("Descansando enquanto recupera vida...\n", 30);
    System.out.println("+1 de vida...");
    Printer.sleep(400);
    System.out.println("+4 de vida...");
    Printer.sleep(400);
    System.out.println("+9 de vida...");

    Printer.typingEffect("Voce recuperou 14 de vida!! \n", 30);
    myPokemon.setLife(myPokemon.getLife() + 11);
  }
  
}
