package events.strategy;

import entities.Hero;
import tools.Printer;

public class ConcreteStrategyLife implements Strategy {

  @Override
  public void execute(Hero myPokemon, boolean luck) {
    if (luck) {
      myPokemon.setLife(myPokemon.getLife() + 10);
      Printer.typingEffect("Voce curou 10 de vida!\n", 30);
    } else {
      myPokemon.setLife(myPokemon.getLife() - 10);
      Printer.typingEffect("Voce Perdeu 10 de vida!\n", 30);

    }
    
  }
  
}
