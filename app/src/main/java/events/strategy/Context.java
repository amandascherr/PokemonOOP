package events.strategy;

import entities.Hero;

/**
 * Classe para representar um contexto capaz de chamar uma estratégia
 * 
 * @version 1.0
 */
public class Context {
  
  /** Estratégia */
  private Strategy strategy;

  /**
   * Construtor padrão da classe
   */
  public Context() {
  }

  /**
   * Executa uma estratégia
   * 
   * @param myPokemon Pokémon do jogador
   */
  public void executeStrategy(Hero myPokemon){
    strategy.execute(myPokemon);
  }

  /**
   * Define a estratégia atualmente aplicada
   * 
   * @param strategy Estratégia atual
   */
  public void setStrategy(Strategy strategy){
    this.strategy = strategy;
  }
}
