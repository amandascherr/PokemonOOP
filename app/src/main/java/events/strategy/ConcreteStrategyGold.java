package events.strategy;

import entities.Hero;
import tools.Printer;

public class ConcreteStrategyGold implements Strategy{

  @Override
  public void execute(Hero myPokemon, boolean luck) {
    if (luck){
      myPokemon.addGold(5);
      Printer.typingEffect("Voce ganhou 5 de ouro!\n", 30);

    } else {
      myPokemon.addGold(-5);
      Printer.typingEffect("Voce Perdeu 5 de ouro!\n", 30);

    }
  }

  
  
}
