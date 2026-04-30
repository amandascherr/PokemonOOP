package events.strategy.store;

import java.util.Random;

import cards.Card;
import entities.Hero;
import events.strategy.Strategy;
import handlers.CardHandler;
import tools.Printer;

public class ConcreteBuyStoreStrategy implements Strategy {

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
