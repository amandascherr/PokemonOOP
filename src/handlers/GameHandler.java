package handlers;
import java.util.ArrayList;
import entities.Hero;
import tools.Printer;
import entities.Enemy;

public class GameHandler {
    
    // Permite que o jogador use cartas até que a sua energia acabe
    public static void playersTurn(Hero myPokemon, ArrayList<Enemy> enemiesList) {
        enemiesIntentions(enemiesList);
        while (myPokemon.getEnergy() > 0){
        int input = shiftHandler.myShift(myPokemon, Mewtwo, scanner);

        if (isEveryEnemyDead(enemiesList)) {
            UIHandler.victory(myPokemon, enemiesList);
        }

        if (input == 0) {
            break;
        }
    }

    // Se este for o primeiro turno, o jogador recebe cartas aleatórias; Se não, compra cartas
    public static void getNextHand(int shiftCount, Hero myPokemon) {
        if (shiftCount != 1) {
            shiftHandler.buyCards(myPokemon);
            Printer.clearTerminal();
        } else {
            myPokemon.getCardHandler().shuffleDeck();
        }
    }

    // Verifica se todo inimigo já está morto
    private static boolean isEveryEnemyDead(ArrayList<Enemy> enemiesList) {
        for (int i = 0; i <= enemiesList.size(); i++) {
            if (enemiesList.get(i).alive == true) {
                return false;
            } else {
                enemiesList.remove(i);
            }
        }
        return true;
    }

    // Anuncia a intenção de movimento de cada inimigo
    private static void enemiesIntentions(ArrayList<Enemy> enemiesList) {
        for (int i = 0; i <= enemiesList.size(); i++) {
            enemiesList.get(i).decideNextMove();
        }
    }

}
