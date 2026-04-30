package events.strategy.campfire;

import entities.Hero;
import events.strategy.Strategy;
import tools.Printer;

/**
 * Classe para representar a estratégia de aumento de vida máxima
 * 
 * @version 1.0
 */
public class ConcreteMaxLifeCampStrategy implements Strategy {

  /**
   * Construtor padrão da classe
   */
  public ConcreteMaxLifeCampStrategy() {
  }

  /**
   * Aumenta a vida máxima do jogador na escolha da fogueira
   */
  @Override
  public void execute(Hero myPokemon) {
    Printer.typingEffect("Aumentando vida máxima...\n", 30);
    Printer.typingEffect("Voce aumentou 5 de vida máxima!!", 30);
    myPokemon.addMaxLife(5);
  }
  
}
