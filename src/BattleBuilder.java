package src;
import java.util.Scanner;

public class BattleBuilder {

    // Define os stats da partida padrão
    public void setStandardDetails(Hero myPokemon, Enemy enemy) {
      myPokemon.name = "Pikachu";
      myPokemon.life = 70;
      myPokemon.maxEnergy = 20;
      myPokemon.energy = 15;

      enemy.name = "Mewtwo";
      enemy.life = 100;
      enemy.maxEnergy = 16;
      enemy.energy = 9;

      myPokemon.damageCard.cost = 5;
      myPokemon.damageCard.name = "Choque do Trovão";

      myPokemon.shieldCard.cost = 4;
      myPokemon.shieldCard.name = "Proteger";
    }

    // Define os stats da partida personalizada
    public void getBattleDetails(Hero myPokemon, Enemy enemy, Scanner scanner, char input) {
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
