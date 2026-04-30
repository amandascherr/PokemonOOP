package events;

import java.util.Scanner;

import entities.Hero;
import events.strategy.campfire.ConcreteLifeCampStrategy;
import events.strategy.campfire.ConcreteMaxLifeCampStrategy;
import tools.Printer;

/**
 * Classe para representar a fogueira
 * 
 * @version 1.0
 */
public class Campfire extends Choice {

  Hero myPokemon;
  Scanner scanner = new Scanner(System.in);
  private ConcreteLifeCampStrategy lifeStrategy;
  private ConcreteMaxLifeCampStrategy maxLifeStrategy;

  /**
   * Construtor da classe
   * 
   * @param myPokemon Pokémon do jogador
   */
  public Campfire(Hero myPokemon){
    super();
    this.myPokemon = myPokemon;
    lifeStrategy = new ConcreteLifeCampStrategy();
    maxLifeStrategy = new ConcreteMaxLifeCampStrategy();
  }

  /**
   * Inicia o evento
   */
  @Override
  public void start() {
    int choice = input();

    if(choice == 0){
       context.setStrategy(lifeStrategy);
    } else {
        context.setStrategy(maxLifeStrategy);     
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
    Printer.typingEffect("Voce está na fogueira...\n", 30);
    Printer.typingEffect("Escolha o que prefere: \n", 30);
    Printer.typingEffect("[0] - Recuperar até 11 de vida\n", 30);
    Printer.typingEffect("[1] - Aumentar a vida máxima em 5\n", 30);
    int choice = scanner.nextInt();
    scanner.nextLine();
    return choice;
  }
}
