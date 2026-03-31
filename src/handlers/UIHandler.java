package handlers;
import entities.Enemy;
import entities.Entity;
import java.util.ArrayList;
import java.util.Scanner;
import tools.Printer;
import tools.SoundEffect;

public class UIHandler {
    
    // Roda a introdução do jogo
    public static void playIntro(Scanner scanner) {
        Printer.clearTerminal();
        SoundEffect.playSound("sounds/opening_theme.wav");
        Printer.typingEffect("======= PRESS ENTER TO PLAY =======\n", 30);
        scanner.nextLine();
        Printer.clearTerminal();
        Printer.printAscii();
        Printer.typingEffect("=========== Bem-vindo ao POKÉMON Showdown ===========\n", 30);
    }
    
    // Anuncia uma batalha
    public static void announceBattle(Entity myPokemon, ArrayList<Enemy> enemiesList) {
        Printer.clearTerminal();
        SoundEffect.stopSound();
        SoundEffect.playSound("sounds/battle_trainer.wav");
        System.out.println("\n========= Batalha encontrada! =========");
        Printer.typingEffect("========== " + myPokemon.getName() + " vs " + enemiesList.get(0).getName() + " ==========\n", 30);

        if (enemiesList.size() > 1) {
            Printer.typingEffect("========== Mais inimigos se aproximaram! ==========\n", 30);
            for (int i = 1; i < enemiesList.size(); i++) {
                Printer.typingEffect("---> Mais um adversário! Cuidado com " + enemiesList.get(i).getName() + "\n", 30);
            }
        } 
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Roda a interface de vitória
    public static void victory(Entity myPokemon, ArrayList<Enemy> enemiesList) {
        System.out.println("======= " + enemiesList.get(0).getName() + " desmaiou! " + myPokemon.getName() + " venceu a batalha! =======");
        SoundEffect.stopSound();
        SoundEffect.playSound("sounds/victory_trainer.wav");
        Printer.typingEffect("======= VITÓRIA =======\n", 30);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.exit(0);
    }

    // Roda a interface de derrota
    public static void defeat(Entity myPokemon, Entity enemy) {
        SoundEffect.stopSound();
        System.out.println("======= " + myPokemon.getName() + " desmaiou! " + enemy.getName() + " venceu a batalha! =======");
        Printer.typingEffect("======= DERROTA =======\n", 30);
        System.exit(0);
    }
}
