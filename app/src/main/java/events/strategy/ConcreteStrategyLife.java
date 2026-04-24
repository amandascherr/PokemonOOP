package events.strategy;

import entities.Hero;

public class ConcreteStrategyLife implements Strategy {

  @Override
  public void execute(Hero myPokemon, boolean luck) {

    if (luck) {
      myPokemon.setLife(myPokemon.getLife() + 5);
    } else {
      myPokemon.setLife(myPokemon.getLife() - 5);

    }
    
  }
  
}
