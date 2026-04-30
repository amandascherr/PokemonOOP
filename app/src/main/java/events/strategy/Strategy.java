package events.strategy;

import entities.Hero;

/**
 * Interface para representar uma estratégia
 * 
 * @version 1.0
 */
public interface Strategy {

  /**
   * Executa a estratégia
   * 
   * @param myPokemon Pokémon do jogador
   */
  public void execute(Hero myPokemon);
}
