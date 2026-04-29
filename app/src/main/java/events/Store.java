package events;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

import cards.Card;
import entities.Hero;
import handlers.CardHandler;
import tools.Printer;

public class Store extends Event {

  ArrayList<Card> storeCards = new ArrayList<Card>();
  Hero myPokemon;
  Scanner scanner = new Scanner(System.in);
  
  public Store(Hero myPokemon){
    this.myPokemon = myPokemon;
  }

  @Override
  public void start() {
    // Roda a loja de forma aleatória!
    CardHandler cardHandler = myPokemon.getCardHandler();
    getStoreCards(cardHandler);
    Printer.clearTerminal();
    Printer.typingEffect("Voce está na loja agora...\n", 30);
    Printer.typingEffect("Seu ouro: " + myPokemon.getGold() + "\n", 30);
    Printer.typingEffect("Escolha uma das cartas para comprar por 10 de ouro.\n", 30);
    for (int i = 0; i < 3; i++){
      System.out.println("[" + i + "] " + storeCards.get(i).getName());
    }
    int choice = scanner.nextInt();
    scanner.nextLine();

    if(myPokemon.getGold() >= 10){
      Printer.typingEffect("Voce comprou a carta: " + storeCards.get(choice).getName() + "\n", 100);
      cardHandler.addCard(storeCards.get(choice));
      myPokemon.addGold(-10);
    } else {
      Printer.typingEffect("Ouro insuficiente!\n", 30);
      Printer.sleep(1000);
    }
  }

  private void getStoreCards(CardHandler cardHandler){
    ArrayList<Card> deckCopy = new ArrayList<>( CardHandler.everyCard); 
    Collections.shuffle(deckCopy);
    for(int i = 0 ; i <  3; i++){
      storeCards.add(deckCopy.get(i));
    }
  }
}
