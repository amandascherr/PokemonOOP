// package src;
import java.util.Scanner;

public class BattleBuilder {

    // Define os stats da partida padrão
    public void setStandardDetails(Hero myPokemon, Enemy enemy) {
      myPokemon.setName("Pikachu");
      myPokemon.setLife(50);
      myPokemon.setMaxEnergy(20);

      enemy.setName("Mewtwo");
      enemy.setLife(70);
      enemy.setMaxEnergy(14);

      myPokemon.damageCard.setName("Choque do Trovão");
      myPokemon.shieldCard.setName("Proteger");
    }

    // Define os stats da partida personalizada
    public void getBattleDetails(Hero myPokemon, Enemy enemy, Scanner scanner) {
    // Obtém os dados do Pokémon
    char input;
    do {
      System.out.print("---> Insira o nome do seu Pokémon: ");
      myPokemon.setName(scanner.nextLine());
      System.out.print("---> Insira os pontos de vida do seu Pokémon: ");
      myPokemon.setLife(scanner.nextInt());
      scanner.nextLine();
      System.out.print("---> Insira os pontos de energia do seu Pokémon: ");
      myPokemon.setMaxEnergy(scanner.nextInt());
      scanner.nextLine();
  
      System.out.println("\n======= Os status do seu Pokémon estão corretos? (s/n)  =======");
      System.out.println("---> Nome: " + myPokemon.getName());
      System.out.println("---> Vida: " + myPokemon.getLife());
      System.out.println("---> Energia: " + myPokemon.getMaxEnergy());
  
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
      enemy.setName(scanner.nextLine());
      System.out.print("---> Insira os pontos de vida do Pokémon adversário: ");
      enemy.setLife(scanner.nextInt());
      scanner.nextLine();
      System.out.print("---> Insira os pontos de energia do Pokémon adversário: ");
      enemy.setMaxEnergy(scanner.nextInt());
      scanner.nextLine();
  
      System.out.println("\n======= Os status do Pokémon adversário estão corretos? (s/n)  =======");
      System.out.println("---> Nome: " + enemy.getName());
      System.out.println("---> Vida: " + enemy.getLife());
      System.out.println("---> Energia: " + enemy.getMaxEnergy());
  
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
