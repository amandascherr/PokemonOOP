package events;

import java.util.Random;
import java.util.Scanner;

import entities.Hero;
import events.strategy.ConcreteStrategyCard;
import events.strategy.ConcreteStrategyGold;
import events.strategy.ConcreteStrategyLife;
import events.strategy.Context;
import tools.Printer;

public class Choice extends Event{
 
  /** É o context que chama as Strategy para cada escolha */
  private Context context;
  /** Scanner para ler inputs.*/
  Scanner scanner = new Scanner(System.in);
  /** Variável do Jogador */
  Hero myPokemon;
  /** Estratégias de Escolha */
  ConcreteStrategyCard strategyCard;
  ConcreteStrategyLife strategyLife;
  ConcreteStrategyGold strategyGold;


  /**
   * Construtor da classe
   * 
   * @param myPokemon Pokémon do jogador
   */
  public Choice(Hero myPokemon){
    context = new Context();
    this.myPokemon = myPokemon;
    strategyCard = new ConcreteStrategyCard();
    strategyLife = new ConcreteStrategyLife();
    strategyGold = new ConcreteStrategyGold();
  }

  /**
   * A depender da escolha do jogador, instancia as Strategies e roda a consequencia.
   * 
   * @return vazio
   */
  @Override
  public void start(){
    Printer.typingEffect("Voce está na fase da Escolha!\n", 30);
    Printer.typingEffect("Faça com uma escolha e arque com suas consequencias!\n", 30);
    int choice = input();
    Printer.clearTerminal();
    if(choice == 1){
      // ConcreteStrategyCard
      context.setStrategy(strategyCard);
    } else if (choice == 2){
      // ConcreteStrategyLife
      context.setStrategy(strategyLife);
    } else if (choice == 3){
      // ConcreteStrategyGold
      context.setStrategy(strategyGold);
    } else {
      Printer.typingEffect("Número inválido! Tente novamente com um número válido.", 30);
      start();
      return;
    }
    Random random = new Random();
    
    context.executeStrategy(myPokemon, (random.nextInt(100) >= 40));
  }

  private int input(){
    Printer.typingEffect("Digite a sua Escolha: \n", 30);
    System.out.println("[1] 60% de chance de Ganhar uma carta e 40% de chance de perder uma carta.");
    System.out.println("[2] 60% de chance de Recuperar 10 vida e 40% de chance de perder 10 de vida.");
    System.out.println("[3] 60% de chance de Ganhar 5 de ouro  e 40% de chance de perder 5 de ouro.");

    int inputAnswer = scanner.nextInt();
    scanner.nextLine();

    return inputAnswer;

  }
}
