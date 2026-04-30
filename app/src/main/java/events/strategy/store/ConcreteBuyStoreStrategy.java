package events.strategy.store;

import java.util.Random;

import cards.Card;
import entities.Hero;
import events.strategy.Strategy;
import handlers.CardHandler;
import tools.Printer;

/**
 * Classe para representar a estratégia de compra de cartas
 * 
 * @version 1.0
 */
public class ConcreteBuyStoreStrategy implements Strategy {

  /**
   * Construtor padrão da classe
   */
  public ConcreteBuyStoreStrategy() {
  }

  /**
   * Executa a estratégia de compra de carta
   * 
   * @param myPokemon Pokémon do jogador
   */
  @Override
  public void execute(Hero myPokemon) {
      CardHandler cardHandler = new CardHandler();

      if(myPokemon.getGold() >= 5){
        Random random = new Random();
        Card card = CardHandler.everyCard.get(random.nextInt(10));
        cardHandler.addCard(card);
        Printer.typingEffect("Voce Ganhou a carta: " + card.getName() + "\n", 30);
        myPokemon.addGold(-5);
      } else {
        Printer.typingEffect("Ouro insuficiente! \n", 30);
      }
      
  }

}
