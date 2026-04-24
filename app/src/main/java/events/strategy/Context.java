package events.strategy;

import entities.Hero;

public class Context {
  
  private Strategy strategy;



  public void executeStrategy(Hero myPokemon, boolean luck){
    strategy.execute(myPokemon,  luck);
  }

  public void setStrategy(Strategy strategy){
    this.strategy = strategy;
  }


}
