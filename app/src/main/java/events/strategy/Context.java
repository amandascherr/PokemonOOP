package events.strategy;

import entities.Hero;

public class Context {
  
  private Strategy strategy;



  public void executeStrategy(Hero myPokemon){
    strategy.execute(myPokemon);
  }

  public void setStrategy(Strategy strategy){
    this.strategy = strategy;
  }


}
