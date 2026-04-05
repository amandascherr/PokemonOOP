package handlers;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import entities.Enemy;
import entities.Entity;
import entities.Hero;
import tools.Printer;
import tools.SoundEffect;

public class UIHandler {

    private String[] ascii;

    public UIHandler() {
        try {
            String content = Files.readString(Paths.get("../text/ascii.txt"));
            this.ascii = content.split("=======");
        } catch (Exception ex) {
            System.out.println("Não foi possível extrair as artes Ascii");
        }
    }
    
    // Roda a introdução do jogo
    public void playIntro(Scanner scanner) {
        Printer.clearTerminal();
        SoundEffect.playSound("sounds/opening_theme.wav");
        Printer.typingEffect("======= PRESS ENTER TO PLAY =======\n", 30);
        scanner.nextLine();
        Printer.clearTerminal();
        Printer.typingEffect(ascii[0], 15);
        Printer.typingEffect("=========== Bem-vindo ao POKÉMON Showdown ===========\n", 30);
    }
    
    // Anuncia uma batalha
    public void announceBattle(Entity myPokemon, ArrayList<Enemy> enemiesList) {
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

    // Gera uma associação entre o nome da entidade e o seu avatar ascii
    private Map<String, String[]> loadSprites() {
        Map<String, String[]> sprites = new HashMap<>();
        try {
            String content = Files.readString(Paths.get("../text/sprites.txt"));
            String[] arts = content.split("=====");

            for (String art : arts) {
                String[] lines = art.split("\n");
                
                String name = lines[0];
                String[] sprite = Arrays.copyOfRange(lines, 1, lines.length);

                sprites.put(name, sprite);
            }
            return sprites;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return sprites;
    }

    // Loga os status de todas as entidades vivas
    public void printEntities(Hero myPokemon, ArrayList<Enemy> enemiesList) {
        Map<String, String[]> sprites = loadSprites();
        ArrayList<String[]> livingSprites = new ArrayList<>();

        livingSprites.add(sprites.get(myPokemon.getName()));
        for (Enemy enemy : enemiesList) {
            if (enemy.isAlive()) {
                livingSprites.add(sprites.get(enemy.getName()));
            }
        }

        for (int i = 0; i < 15; i++) {
            for (String[] sprite : livingSprites) {
                if (i < sprite.length) {
                    System.out.printf("%-40s", sprite[i]);
                } else {
                    System.out.printf("%-40s", "");
                }
            }
            System.out.println();
        }

    }

    // Roda a interface de vitória
    public void victory(Entity myPokemon, ArrayList<Enemy> enemiesList) {
        System.out.println("======= Adversários desmaiados! " + myPokemon.getName() + " venceu a batalha! =======");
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
    public void defeat(Entity myPokemon, Entity enemy) {
        SoundEffect.stopSound();
        System.out.println("======= " + myPokemon.getName() + " desmaiou! " + enemy.getName() + " venceu a batalha! =======");
        Printer.typingEffect("======= DERROTA =======\n", 30);
        System.exit(0);
    }
}
