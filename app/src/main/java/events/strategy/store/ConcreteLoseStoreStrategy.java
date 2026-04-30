package events.strategy.store;

import cards.Card;
import entities.Hero;
import events.strategy.Strategy;
import handlers.CardHandler;
import tools.Printer;

/**
 * Classe para representar a estratégia de remoção de cartas
 * 
 * @version 1.0
 */
public class ConcreteLoseStoreStrategy implements Strategy {

  /**
   * Construtor padrão da classe
   */
  public ConcreteLoseStoreStrategy() {
  }

  /**
   * Executa a estratégia de perda de carta
   * 
   * @param myPokemon Pokémon do jogador
   */
  @Override
  public void execute(Hero myPokemon) {

    if(myPokemon.getGold() >= 3){
        CardHandler cardHandler = myPokemon.getCardHandler();
        Card card = cardHandler.removeCard();
        Printer.typingEffect("Voce perdeu a carta: " + card.getName() + "\n", 30);
        myPokemon.addGold(-3);
    } else {
      Printer.typingEffect("Ouro Insuficiente! \n", 30);
    }
  }
}
