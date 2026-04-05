package handlers;
import entities.Enemy;
import entities.Hero;
import entities.Entity;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;
import observer.Publisher;
import tools.Printer;

public class GameHandler {
    Scanner scanner = new Scanner(System.in);
    UIHandler uiHandler = new UIHandler();

    // Se este for o primeiro turno, o jogador recebe cartas aleatórias; Se não, compra cartas
    public void getNextHand(int shiftCount, Hero myPokemon) {
        if (shiftCount != 1) {
            buyCards(myPokemon);
            Printer.clearTerminal();
        } else {
            myPokemon.getCardHandler().shuffleDeck();
        }
    }

    public void battleFight(Hero myPokemon, ArrayList<Enemy> enemiesList, Publisher publisher){
        int shiftCount = 0;
    while (myPokemon.isAlive() && !isEveryEnemyDead(enemiesList)) {
        shiftCount ++;
        Printer.clearTerminal();
        Printer.typingEffect("\n============ Turno #" + shiftCount + " ============", 30);
      
      // Turno do jogador
      Printer.typingEffect("\n========= Vez de " + myPokemon.getName() + " =========\n", 30);
      myPokemon.resetShift();
      getNextHand(shiftCount, myPokemon);
      playerShift(myPokemon, enemiesList);
      // Fim do turno do jogador
      publisher.sendNotification("EndPlayer");

      isSomeoneDead(enemiesList);

      if (isEveryEnemyDead(enemiesList)) {
                uiHandler.victory(myPokemon, enemiesList);
            }
      
      // Turno dos inimigos
      for (int i = 0; i < enemiesList.size(); i++) {
        Printer.typingEffect("\n======= Vez de " + enemiesList.get(i).getName() + " =======\n", 30);
        enemiesList.get(i).resetShift();
        enemyShift(myPokemon, enemiesList.get(i), publisher);
      }

      publisher.sendNotification("EndEnemy");
      if (!myPokemon.isAlive()) {
        uiHandler.defeat(myPokemon, enemiesList.get(0));
      }
    }
    }

    // Gerencia a compra de cartas no início de um turno
    public void buyCards(Hero myPokemon){
      int input;
      int cardsLeft = 4;

      while (!myPokemon.getCardHandler().isCurFull()){
        myPokemon.getCardHandler().printBuyList(cardsLeft);
        input = scanner.nextInt();
        scanner.nextLine();
        myPokemon.getCardHandler().buyCurCard(input - 1);
        cardsLeft--;
      }
    }

    // Anuncia a intenção de movimento de cada inimigo
    private void enemiesIntentions(ArrayList<Enemy> enemiesList) {
        for (int i = 0; i < enemiesList.size(); i++) {
            enemiesList.get(i).decideNextMove();
        }
    }

    // Loga os status de todas as entidades vivas
    private void showEveryEntity(Hero myPokemon, ArrayList<Enemy> enemiesList) {
        uiHandler.printEntities(myPokemon, enemiesList); 

        ArrayList<Entity> alive = new ArrayList<>();
        alive.add(myPokemon);
        for (Enemy enemy : enemiesList) {
            alive.add(enemy);
        }

        String names = "";
        String healthBars = "";
        for (int i = 0; i < alive.size(); i++) {
            names = names + String.format("%-40s", alive.get(i).getName());
            healthBars = healthBars + String.format("%-40s", alive.get(i).getHealthBar());
        }

        System.out.println(names);
        System.out.println(healthBars);
    }

    private void isSomeoneDead(ArrayList<Enemy> enemiesList) {
        ArrayList<Enemy> dead = new ArrayList<Enemy>();
        for (int i = 0; i < enemiesList.size(); i++) {
            if (enemiesList.get(i).alive == false) {
                Printer.typingEffect("======= " + enemiesList.get(i).getName() + " desmaiou! =======\n", 30);
                dead.add(enemiesList.get(i));
            }
        }

        enemiesList.removeAll(dead);
    }

    // Verifica se todo inimigo já está morto
    private boolean isEveryEnemyDead(ArrayList<Enemy> enemiesList) {
        for (int i = 0; i < enemiesList.size(); i++) {
            if (enemiesList.get(i).alive == true) {
                return false;
            } else {
                enemiesList.remove(i);
            }
        }
        return true;
    }

    // Gerencia o turno do pokemon
    public char myChoice(Hero myPokemon, ArrayList<Enemy> enemiesList) {
        Printer.typingEffect("\n---> O que deseja fazer?\n", 20);
        Printer.typingEffect("\n---> Sua energia: " + myPokemon.getEnergy() + "\n", 20);
        myPokemon.getCardHandler().printCurCards();
        System.out.println("[0] Encerrar Turno");

        char input = scanner.nextLine().charAt(0);
        Printer.clearTerminal();
        int choice = input - '0';
        if (choice != 0){
          int target = chooseTarget(enemiesList);
          myPokemon.use(choice - 1, enemiesList.get(target));
        }
        return input;
    }

    // Permite que o jogador escolha que oponente atacar
    private int chooseTarget(ArrayList<Enemy> enemiesList) {
        Printer.typingEffect("\n---> Em quem você deseja usar esse movimento?\n", 20);
        for (int i = 0; i < enemiesList.size(); i++) {
            System.out.println("[" + i + "] " + enemiesList.get(i).getName());
        }
        int target = scanner.nextInt();
        scanner.nextLine();
        Printer.clearTerminal();
        return target;
    }

    // Permite que o jogador use cartas até que a sua energia acabe
    public void playerShift(Hero myPokemon, ArrayList<Enemy> enemiesList) {
        enemiesIntentions(enemiesList);
        while (myPokemon.getEnergy() > 0){
            showEveryEntity(myPokemon, enemiesList);
            char input = myChoice(myPokemon, enemiesList);
            isSomeoneDead(enemiesList);

            if (isEveryEnemyDead(enemiesList)) {
                uiHandler.victory(myPokemon, enemiesList);
            }

            if (input == '0') {
                break;
            }
        }
    }

    // Gerencia o turno do inimigo
    public void enemyShift(Hero myPokemon, Enemy enemy, Publisher publisher) {
      
    if(!enemy.getState().equals( "Paralyzed")){

      if (enemy.decision == 3) {
        enemy.addShield(6);
        Printer.typingEffect("---> " + enemy.getName() + " usou Proteger e ganhou 6 de escudo!", 30); 
        enemy.attack(myPokemon, "Ataque Rápido", 3);
      } else if (enemy.decision == 2 || enemy.decision == 1){
        Printer.typingEffect("---> " + enemy.getName() + " usou Poison e Envenenou o adversário!\n", 30); 
        enemy.enemyPoisonPlayer(myPokemon, publisher);
      }  
      else {
        enemy.attack(myPokemon, enemy.mainAttack, 8);
      }
    }
      try {
        Thread.sleep(2000);
      } catch (InterruptedException e) {
          e.printStackTrace();
      }
    }

}
