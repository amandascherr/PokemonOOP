package src;
import java.util.Random;
import java.util.Scanner;

public class ShiftHandler {

    public void myShift(Hero myPokemon, Enemy enemy, Scanner scanner, char input) {

        System.out.println("---> Vida de " + myPokemon.name + " : " + myPokemon.life);
        System.out.println("---> Energia de " + myPokemon.name + " : " + myPokemon.energy);
        System.out.println("---> O que deseja fazer?\n 1 - Usar carta de dano [" + myPokemon.damageCard.cost + " energia(s)]");
        System.out.println(" 2 - Usar carta de escudo [" + myPokemon.shieldCard.cost + " energia(s)]\n 3 - Encerrar turno");
        input = scanner.nextLine().charAt(0);

    }

    public void enemyShift(Hero myPokemon, Enemy enemy) {
      Random random = new Random();

      int choice = random.nextInt(3);
      if (choice == 1) {
        int damage = random.nextInt(10);
        myPokemon.takeDamage(damage);
        System.out.println("---> " + enemy.name + " atacou e deu " + damage + "de dano!");
      } else if (choice == 2) {
        
      }
    }
}