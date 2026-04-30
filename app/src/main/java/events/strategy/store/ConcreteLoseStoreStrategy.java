package events.strategy.store;

import cards.Card;
import entities.Hero;
import events.strategy.Strategy;
import handlers.CardHandler;
import tools.Printer;

public class ConcreteLoseStoreStrategy implements Strategy {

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
