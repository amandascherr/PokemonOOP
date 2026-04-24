package events;

import java.util.Random;
import java.util.Scanner;

import entities.Hero;
import events.strategy.ConcreteStrategyCard;
import events.strategy.Context;
import tools.Printer;

public class Choice extends Event{
 
  /** É o context que chama as Strategy para cada escolha */
  private Context context;
  /** Scanner para ler inputs.*/
  Scanner scanner = new Scanner(System.in);
  /** Variável do Jogador */
  Hero myPokemon;
  /** Estratégia da carta */
  ConcreteStrategyCard strategyCard;


  /**
   * Construtor da classe
   * @param myPokemon
   */
  public Choice(Hero myPokemon){
    context = new Context();
    this.myPokemon = myPokemon;
    strategyCard = new ConcreteStrategyCard();
  }

  /**
   * A depender da escolha do jogador, instancia as Strategies e roda a consequencia.
   */
  @Override
  public void start(){
    int choice = input();
    if(choice == 1){
      // ConcreteStrategyCard
      context.setStrategy(strategyCard);
    } else if (choice == 2){
      // ConcreteStrategyLife
    } else if (choice == 3){
      // ConcreteStrategyGold
    } else {
      Printer.typingEffect("Número inválido! Tente novamente com um número válido.", 30);
      start();
      return;
    }

    Random random = new Random();
    

    context.executeStrategy(myPokemon, (random.nextInt(100) >= 60));

  }


  private int input(){
    Printer.typingEffect("Digite a sua Escolha: ", 30);
    System.out.println("[1] 60% de chance de Ganhar uma carta e 40% de chance de perder uma carta.");
    System.out.println("[2] 60% de chance de Recuperar 10 vida e 40% de chance de perder 10 de vida.");
    System.out.println("[3] 60% de chance de Ganhar 5 de ouro  e 40% de chance de perder 5 de ouro.");

    int inputAnswer = scanner.nextInt();
    scanner.nextLine();

    return inputAnswer;

  }


}
