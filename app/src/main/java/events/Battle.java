package events;
import entities.Enemy;
import entities.Hero;
import entities.Entity;
import map.GameMap;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import observer.Publisher;
import tools.Printer;
import handlers.UIHandler;
/**
 * Classe responsável por gerenciar ações recorrentes na batalha
 * 
 * <p>É necessário instanciar a classe.</p>
 * 
 * @author Amanda Scherr
 * @version 1.0
 */
public class Battle extends Event{

    /** Passível de escanear uma entrada do usuário */
    Scanner scanner = new Scanner(System.in);
    /** Objeto capaz de gerenciar saídas no terminal */
    UIHandler uiHandler = new UIHandler();
    /** Pokémon do jogador */
    Hero myPokemon;
    ArrayList<Enemy> enemiesList;
    Publisher publisher;
    GameMap map;

    /**
     * Construtor padrão da classe GameHandler
     * 
     * @param myPokemon Pokémon do herói
     * @param enemiesList Lista de inimigos
     * @param map Mapa do jogo
     */
    public Battle(Hero myPokemon, ArrayList<Enemy> enemiesList, GameMap map) {
        this.myPokemon = myPokemon;
        this.enemiesList = enemiesList;
        this.publisher = new Publisher();
        this.map = map;
    }

    /**
     * Construtor da classe
     */
    public void start(){
        battleFight(myPokemon, enemiesList, publisher, map);
    }

    /**
     * Monta a mão do jogador para a rodada
     * 
     * @param myPokemon Pokémon do jogador
     */     
    public void getNextHand(Hero myPokemon) {
        myPokemon.getCardHandler().shuffleDeck();
        for (int i = 0; i < 4; i++) {
            myPokemon.getCardHandler().buyCurCard();
        }
    }

    /**
     * Gerencia uma batalha, fazendo um loop de turnos
     * 
     * @param myPokemon Pokémon do jogador
     * @param enemiesList Lista de todos os inimigos da batalha
     * @param publisher Publica eventos, parte do padrão observer
     * @param map Mapa do jogo
     */     
    public void battleFight(Hero myPokemon, ArrayList<Enemy> enemiesList, Publisher publisher, GameMap map){
        int shiftCount = 0;
        
        // Introdução
        uiHandler.announceBattle(myPokemon, enemiesList, map);
        while (myPokemon.isAlive() && !isEveryEnemyDead(enemiesList)) {
            shiftCount ++;
            Printer.clearTerminal();
            Printer.typingEffect("\n============ Turno #" + shiftCount + " ============", 30);
        
            // Turno do jogador
            Printer.typingEffect("\n========= Vez de " + myPokemon.getName() + " =========\n", 30);
            myPokemon.resetShift();
            getNextHand(myPokemon);
            Printer.typingEffect("\n========= A pilha de compra foi embaralhada! Pegando as 4 primeiras cartas... =========\n", 30);
            playerShift(myPokemon, enemiesList);
            // Fim do turno do jogador
            publisher.sendNotification("EndPlayer");

            isSomeoneDead(enemiesList);

            if (isEveryEnemyDead(enemiesList)) {
                uiHandler.victory(myPokemon, enemiesList);
                myPokemon.getCardHandler().discardCurCards();
                myPokemon.getCardHandler().discardToDeck();
                onVictory();
                return;
            }
            
            // Turno dos inimigos
            for (int i = 0; i < enemiesList.size(); i++) {
                Printer.typingEffect("\n======= Vez de " + enemiesList.get(i).getName() + " =======\n", 30);
                enemiesList.get(i).resetShift();
                enemyShift(myPokemon, enemiesList.get(i), publisher, enemiesList);
            }

            if (isEveryEnemyDead(enemiesList)) {
                uiHandler.victory(myPokemon, enemiesList);
                myPokemon.getCardHandler().discardCurCards();
                myPokemon.getCardHandler().discardToDeck();
                onVictory();
                return;
            }

            publisher.sendNotification("EndEnemy");
            if (!myPokemon.isAlive()) {
                uiHandler.defeat(myPokemon, enemiesList.get(0));
                System.exit(0);
                return;
            }
        }
    }


    /**
     * Concede 5 de ouro para o jogador ao vencer uma batalha.
     */
    private void onVictory(){
        myPokemon.addGold(5);
    }

    /**
     * Anuncia no terminal a intenção de movimento de todos os inimigos
     * 
     * @param enemiesList Lista de todos os inimigos da batalha
     */     
    private void enemiesIntentions(ArrayList<Enemy> enemiesList) {
        for (int i = 0; i < enemiesList.size(); i++) {
            enemiesList.get(i).decideNextMove();
        }
    }

    /**
     * Loga os status de todas as entidades vivas
     * 
     * @param myPokemon Pokémon do jogador
     * @param enemiesList Lista de todos os inimigos da batalha
     * Usa o método {@link UIHandler#printEntities(Hero, ArrayList<Enemy>)} para imprimir os sprites
     */     
    private void showEveryEntity(Hero myPokemon, ArrayList<Enemy> enemiesList) {
        uiHandler.printEntities(myPokemon, enemiesList); 

        ArrayList<Entity> alive = new ArrayList<>();
        alive.add(myPokemon);
        for (Enemy enemy : enemiesList) {
            alive.add(enemy);
        }

        String names = "";
        String healthBars = "";
        int maxEffectSize = 0;
        for (int i = 0; i < alive.size(); i++) {
            names = names + String.format("%-48s", alive.get(i).getColoredName());
            healthBars = healthBars + String.format("%-40s", alive.get(i).getHealthBar());
            if (alive.get(i).getNumOfEffects() > maxEffectSize){
                maxEffectSize = alive.get(i).getNumOfEffects();
            }
        }

        System.out.println(names);
        System.out.println(healthBars);
        String curLine = "";
        int j = 0;
        while (j < maxEffectSize){
            for (int i = 0; i < alive.size(); i++){
                String effectName = " ";
                if(alive.get(i).getNumOfEffects() > j){
                    ArrayList<String> namesEffect = alive.get(i).getEffectsName();
                    effectName = namesEffect.get(j);
                }
                curLine += String.format("%-40s", effectName);

            }
            System.out.println(curLine);
            j += 1;
            curLine = "";
        }       
    }

    /**
     * Verifica se algum inimigo está morto para removê-lo da lista de inimigos
     * 
     * @param enemiesList Lista de todos os inimigos da batalha
     */     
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

    /**
     * Verifica se todos os inimigos estão mortos
     * 
     * @param enemiesList Lista de todos os inimigos da batalha
     * @return [False] se algum inimigo estiver vivo; [True] se todos estiverem mortos
     */     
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

    /**
     * Gerencia as escolhas do jogador em um turno
     * 
     * @param myPokemon Pokémon do jogador
     * @param enemiesList Lista de todos os inimigos da batalha
     * @return Retorna um char que representa a escolha do usuário
     */   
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
          myPokemon.use(choice - 1, enemiesList.get(target), publisher);
        }
        return input;
    }

    /**
     * Permite que o jogador escolha quem deseja atacar
     * 
     * @param enemiesList Lista de todos os inimigos da batalha
     * @return Retorna um int que representa o alvo selecionado
     */   
    private int chooseTarget(ArrayList<Enemy> enemiesList) {
        int target = 0;
        if (enemiesList.size() > 1) {
            Printer.typingEffect("\n---> Em quem você deseja usar esse movimento?\n", 20);
            for (int i = 0; i < enemiesList.size(); i++) {
                System.out.println("[" + i + "] " + enemiesList.get(i).getName());
            }
            target = scanner.nextInt();
            scanner.nextLine();
            Printer.clearTerminal();
        }
        return target;
    }

    /**
     * Permite que o jogador faça jogadas até que sua energia acabe, ou decida encerrar o turno
     * 
     * @param myPokemon Pokémon do jogador
     * @param enemiesList Lista de todos os inimigos da batalha
     */   
    public void playerShift(Hero myPokemon, ArrayList<Enemy> enemiesList) {
        enemiesIntentions(enemiesList);
        while (myPokemon.getEnergy() > 0){
            showEveryEntity(myPokemon, enemiesList);
            char input = myChoice(myPokemon, enemiesList);
            isSomeoneDead(enemiesList);

            if (isEveryEnemyDead(enemiesList)) {
                //uiHandler.victory(myPokemon, enemiesList);
                return;
            }

            if (input == '0') {
                break;
            }
        }
    }

    /**
     * Realiza a ação previamente decidida de um inimigo
     * 
     * @param myPokemon Pokémon do jogador
     * @param enemy Inimigo que que joga no turno em questão
     * @param publisher Para publicar uma nova ação
     * @param enemiesList Lista de todos os inimigos da batalha
     */   
    public void enemyShift(Hero myPokemon, Enemy enemy, Publisher publisher, ArrayList<Enemy> enemiesList) {
        if(enemy.getState().equals( "normal")){
            if (enemy.decision == 3) {
                enemy.addShield(6);
                Printer.typingEffect("---> " + enemy.getName() + " usou Proteger e ganhou 6 de escudo!", 30); 
                enemy.attack(myPokemon, "Ataque Rápido", 3);
            } else if (enemy.decision == 2){
                Printer.typingEffect("---> " + enemy.getName() + " usou Poison e Envenenou o adversário!\n", 30); 
                enemy.enemyPoisonPlayer(myPokemon, publisher);
            }  
            else {
                enemy.attack(myPokemon, enemy.mainAttack, 8);
            }
        } else if (enemy.getState().equals("confused")){
            Random rand = new Random();
            enemy.attack(enemiesList.get(rand.nextInt(enemiesList.size())), enemy.mainAttack, 5);
        } else if (enemy.getState().equals("Paralyzed")){
            Printer.typingEffect("---> " + enemy.getName() + " está paralisado e não pôde atacar!", 30); 
        }

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
