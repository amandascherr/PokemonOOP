package src;
import java.util.Scanner;

/* === TODO LIST ===
TODO: Melhorar alternativa ao comando não reconhecido
TODO: Deixar tudo da mesma largura no terminal */

public class App {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    Hero myPokemon = new Hero();
    Enemy enemy = new Enemy();
    char answer;


    System.out.println("======= PRESS ENTER TO PLAY =======");
    scanner.nextLine();

    System.out.println("======= Bem-vindo ao POKÉMON Showdown =======");

    // Obtém os dados do Pokémon
    do {
      System.out.print("---> Insira o nome do seu Pokémon: ");
      myPokemon.name = scanner.nextLine();
      System.out.print("---> Insira os pontos de vida do seu Pokémon: ");
      myPokemon.life = scanner.nextInt();
      scanner.nextLine();
      System.out.print("---> Insira os pontos de escudo do seu Pokémon: ");
      myPokemon.shield = scanner.nextInt();
      scanner.nextLine();
  
      System.out.println("\n======= Os status do seu Pokémon estão corretos? (s/n)  =======");
      System.out.println("---> Nome: " + myPokemon.name);
      System.out.println("---> Vida: " + myPokemon.life);
      System.out.println("---> Escudo: " + myPokemon.shield);
  
      answer = scanner.nextLine().charAt(0);
      if (answer == 'n')
      {
        System.out.println("======= Por favor, insira os dados corretos =======");
      } else if (answer != 's') {
        System.out.println("======= Comando não reconhecido. Por favor, reinsira os dados do seu Pokémon e digite 's' ou 'n' =======");
      }

    } while (answer != 's');

    // Obtém os dados do Pokémon Adversário
    System.out.println("======= Ótimo! Agora, vamos conhecer o Pokémon adversário =======");
    do {
      System.out.print("---> Insira o nome do Pokémon adversário: ");
      enemy.name = scanner.nextLine();
      System.out.print("---> Insira os pontos de vida do Pokémon adversário: ");
      enemy.life = scanner.nextInt();
      scanner.nextLine();
      System.out.print("---> Insira os pontos de escudo do Pokémon adversário: ");
      enemy.shield = scanner.nextInt();
      scanner.nextLine();
  
      System.out.println("\n======= Os status do Pokémon adversário estão corretos? (s/n)  =======");
      System.out.println("---> Nome: " + enemy.name);
      System.out.println("---> Vida: " + enemy.life);
      System.out.println("---> Escudo: " + enemy.shield);
  
      answer = scanner.nextLine().charAt(0);
      if (answer == 'n')
      {
        System.out.println("======= Por favor, insira os dados corretos =======");
      } else if (answer != 's') {
        System.out.println("======= Comando não reconhecido. Por favor, reinsira os dados do Pokémon adversário e digite 's' ou 'n' =======");
      }

    } while (answer != 's');

    System.out.println("======= Batalha encontrada! =======");
    System.out.println("======= " + myPokemon.name + " vs " + enemy.name + " =======");

    // Turnos


    scanner.close();
  }
}
