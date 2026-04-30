package events;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

import cards.Card;
import entities.Hero;
import events.strategy.store.ConcreteBuyStoreStrategy;
import events.strategy.store.ConcreteLoseStoreStrategy;
import handlers.CardHandler;
import tools.Printer;

/**
 * Classe para representar a loja
 * 
 * @version 1.0
 */
public class Store extends Choice {

  ArrayList<Card> storeCards = new ArrayList<Card>();
  Hero myPokemon;
  Scanner scanner = new Scanner(System.in);
  private ConcreteBuyStoreStrategy buyStrategy;
  private ConcreteLoseStoreStrategy loseStrategy;
  
  /**
   * Construtor da classe
   * 
   * @param myPokemon Pokémon do jogador
   */
  public Store(Hero myPokemon){
    super();
    this.myPokemon = myPokemon;
    buyStrategy = new ConcreteBuyStoreStrategy();
    loseStrategy = new ConcreteLoseStoreStrategy();
  }

  /**
   * Inicia o evento
   */
  @Override
  public void start() {

    int choice = input();

    if(choice == 0){
      context.setStrategy(buyStrategy);
    } else {
      context.setStrategy(loseStrategy);
    }

    context.executeStrategy(myPokemon);
  }

  /**
   * Lê a escolha do usuário
   * 
   * @return escolha
   */
  @Override
  protected int input() {
    Printer.clearTerminal();
    Printer.typingEffect("Voce está na loja agora...\n", 30);
    Printer.typingEffect("Seu ouro: " + myPokemon.getGold() + "\n", 30);

    Printer.typingEffect("[0] - Comprar carta aleatória. 5 de ouro \n", 30);
    Printer.typingEffect("[1] - Remover carta aleatória. 3 de ouro \n", 30);

    int choice = scanner.nextInt();
    scanner.nextLine();

    return choice;
  }
}
