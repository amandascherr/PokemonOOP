package src;
import java.util.Scanner;

/* === TODO LIST ===
TODO: Melhorar alternativa ao comando não reconhecido
TODO: Deixar tudo da mesma largura no terminal
TODO: Lucky Card
TODO: Deseja configurar o jogo ou utilizar os valores padrão
TODO: Quando puder usar herança, unificar o método de getDetails e criar um método isThisCorrect */

public class App {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    Hero myPokemon = new Hero();
    Enemy enemy = new Enemy();
    char input = '0';
    int roundCount = 1;

    System.out.println("======= PRESS ENTER TO PLAY =======");
    scanner.nextLine();
    System.out.println("======= Bem-vindo ao POKÉMON Showdown =======");
    
    getBattleDetails(myPokemon, enemy, scanner, input);

    System.out.println("\n======= Batalha encontrada! =======");
    System.out.println("======= " + myPokemon.name + " vs " + enemy.name + " =======");

    // Turnos
    while (myPokemon.isAlive() && enemy.isAlive()) {
      do {
        System.out.println("\n======= Turno #" + roundCount + " =======");
        myPokemon.resetTurn();
        enemy.resetTurn();
        System.out.println("---> Vida de " + myPokemon.name + " : " + myPokemon.life);
        System.out.println("---> Energia de " + myPokemon.name + " : " + myPokemon.energy);
        System.out.println("---> O que deseja fazer?\n 1 - Usar carta de dano [" + myPokemon.damageCard.cost + " energia(s)]");
        System.out.println(" 2 - Usar carta de escudo [" + myPokemon.shieldCard.cost + " energia(s)]\n 3 - Encerrar turno");
        input = scanner.nextLine().charAt(0);

      } while (myPokemon.energy > 0 && input != '3');
      roundCount += 1;
    }

    scanner.close();
  }

  public static void getBattleDetails(Hero myPokemon, Enemy enemy, Scanner scanner, char input) {

    // Obtém os dados do Pokémon
    do {
      System.out.print("---> Insira o nome do seu Pokémon: ");
      myPokemon.name = scanner.nextLine();
      System.out.print("---> Insira os pontos de vida do seu Pokémon: ");
      myPokemon.life = scanner.nextInt();
      scanner.nextLine();
      System.out.print("---> Insira os pontos de energia do seu Pokémon: ");
      myPokemon.maxEnergy = scanner.nextInt();
      scanner.nextLine();
  
      System.out.println("\n======= Os status do seu Pokémon estão corretos? (s/n)  =======");
      System.out.println("---> Nome: " + myPokemon.name);
      System.out.println("---> Vida: " + myPokemon.life);
      System.out.println("---> Energia: " + myPokemon.maxEnergy);
  
      input = scanner.nextLine().charAt(0);
      if (input == 'n')
      {
        System.out.println("======= Por favor, insira os dados corretos =======");
      } else if (input != 's') {
        System.out.println("======= Comando não reconhecido. Por favor, reinsira os dados do seu Pokémon e digite 's' ou 'n' =======");
      }

    } while (input != 's');

    // Obtém os dados do Pokémon Adversário
    System.out.println("\n======= Ótimo! Agora, vamos conhecer o Pokémon adversário =======");
    do {
      System.out.print("---> Insira o nome do Pokémon adversário: ");
      enemy.name = scanner.nextLine();
      System.out.print("---> Insira os pontos de vida do Pokémon adversário: ");
      enemy.life = scanner.nextInt();
      scanner.nextLine();
      System.out.print("---> Insira os pontos de energia do Pokémon adversário: ");
      enemy.maxEnergy = scanner.nextInt();
      scanner.nextLine();
  
      System.out.println("\n======= Os status do Pokémon adversário estão corretos? (s/n)  =======");
      System.out.println("---> Nome: " + enemy.name);
      System.out.println("---> Vida: " + enemy.life);
      System.out.println("---> Energia: " + enemy.maxEnergy);
  
      input = scanner.nextLine().charAt(0);
      if (input == 'n')
      {
        System.out.println("======= Por favor, insira os dados corretos =======");
      } else if (input != 's') {
        System.out.println("======= Comando não reconhecido. Por favor, reinsira os dados do Pokémon adversário e digite 's' ou 'n' =======");
      }

    } while (input != 's');
  }
}
