package events.strategy;

import entities.Hero;

public interface Strategy {

  public void execute(Hero myPokemon, boolean luck);

}
