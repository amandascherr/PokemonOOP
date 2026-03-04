package src;
import java.util.Scanner;

/* === TODO LIST ===
TODO: Melhorar alternativa ao comando não reconhecido
TODO: Deixar tudo da mesma largura no terminal
TODO: Lucky Card
TODO: Deseja configurar o jogo ou utilizar os valores padrão
TODO: Quando puder usar herança, unificar o método de getDetails e criar um método isThisCorrect
TODO: Quando puder usar herança, fazer o use das cartas com target e user
TODO: Custo pras ações do inimigo */

public class App {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    BattleBuilder battleBuilder = new BattleBuilder();
    ShiftHandler shiftHandler = new ShiftHandler();
    Hero myPokemon = new Hero();
    Enemy enemy = new Enemy();
    char input = '0';

    System.out.println("======= PRESS ENTER TO PLAY =======");
    scanner.nextLine();
    System.out.println("======= Bem-vindo ao POKÉMON Showdown =======");
    System.out.println("---> Como gostaria de jogar?\n 1 - Partida clássica\n 2 - Partida personalizada");
    input = scanner.nextLine().charAt(0);
    if (input == '1') {
      battleBuilder.setStandardDetails(myPokemon, enemy);
    } else if (input == '2') {
      battleBuilder.getBattleDetails(myPokemon, enemy, scanner, input);
    }

    System.out.println("\n======= Batalha encontrada! =======");
    System.out.println("======= " + myPokemon.name + " vs " + enemy.name + " =======");

    // Turnos
    int shiftCount = 1;
    while (myPokemon.isAlive() && enemy.isAlive()) {
      do {
        System.out.println("\n======= Turno #" + shiftCount + " =======");
        myPokemon.resetShift();
        enemy.resetShift();
        shiftHandler.myShift(myPokemon, enemy, scanner, input);
        if (enemy.isAlive() == false) {
          break;
        }
        shiftHandler.enemyShift(myPokemon, enemy);
        if (myPokemon.isAlive() == false) {
          break;
        }

        shiftCount ++;
      } while (myPokemon.energy > 0 && input != '3');
    }

    scanner.close();
  }
}
