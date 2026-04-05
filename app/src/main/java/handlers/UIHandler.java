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

/**
 * Classe responsável pelo conteúdo de saída no terminal
 * 
 * <p>É necessário instanciar a classe.</p>
 * 
 * @author Amanda Scherr
 * @version 1.0
 */
public class UIHandler {

    private String[] ascii;

    /**
     * Construtor da classe
     */
    public UIHandler() {
        try {
            String content = Files.readString(Paths.get("../text/ascii.txt"));
            this.ascii = content.split("=======");
        } catch (Exception ex) {
            System.out.println("Não foi possível extrair as artes Ascii");
        }
    }

    /**
     * Roda a abertura do jogo
     * 
     * @param scanner Scanner para interatividade com o usuário
     */ 
    public void playIntro(Scanner scanner) {
        Printer.clearTerminal();
        SoundEffect.playSound("sounds/opening_theme.wav");
        Printer.typingEffect("======= PRESS ENTER TO PLAY =======\n", 30);
        scanner.nextLine();
        Printer.clearTerminal();
        Printer.typingEffect(ascii[0], 2);
        Printer.typingEffect("=========== Bem-vindo ao POKÉMON Showdown ===========\n", 30);
    }
    
    /**
     * Anuncia uma batalha entre Pokemon
     * 
     * @param myPokemon Pokémon do jogador
     * @param enemiesList Lista de todos os inimigos da batalha
     * @throws InterruptedException Por exceções na pausa do fluxo de execução
     */     
    public void announceBattle(Entity myPokemon, ArrayList<Enemy> enemiesList) {
        Printer.clearTerminal();
        SoundEffect.stopSound();
        SoundEffect.playSound("sounds/battle_trainer.wav");
        System.out.println("\n========= Batalha encontrada! =========");
        Printer.typingEffect("========== " + myPokemon.getColoredName() + " vs " + enemiesList.get(0).getColoredName() + " ==========\n", 30);

        if (enemiesList.size() > 1) {
            Printer.typingEffect("========== Mais inimigos se aproximaram! ==========\n", 30);
            for (int i = 1; i < enemiesList.size(); i++) {
                Printer.typingEffect("---> Mais um adversário! Cuidado com " + enemiesList.get(i).getColoredName() + "\n", 30);
            }
        } 
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * Gera uma associação entre o nome de uma entidade e sua arte ASCII
     * 
     * @throws InterruptedException Por exceções na obtenção dos sprites contidos no arquivo .txt
     * @return HashMap de associação entre nomes de entidades e sprites ASCII
     */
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
            System.out.println("Não foi possível ler o arquivo.txt");
            e.printStackTrace();
        }
        return sprites;
    }

    /**
     * Imprime, formatado no terminal, as artes ASCII de todas as entidades vivas
     * 
     * @param myPokemon Pokémon do jogador
     * @param enemiesList Lista de todos os inimigos da batalha
     */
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

    /**
     * Roda a cena de vitória do jogo
     * 
     * @param myPokemon Pokémon do jogador
     * @param enemiesList Lista de todos os inimigos da batalha
     * @throws InterruptedException Por exceções na pausa do fluxo de execução
     */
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

    /**
     * Roda a cena de derrota do jogo
     * 
     * @param myPokemon Pokémon do jogador
     * @param enemiesList Lista de todos os inimigos da batalha
     */
    public void defeat(Entity myPokemon, Entity enemy) {
        SoundEffect.stopSound();
        System.out.println("======= " + myPokemon.getName() + " desmaiou! " + enemy.getName() + " venceu a batalha! =======");
        Printer.typingEffect("======= DERROTA =======\n", 30);
        System.exit(0);
    }
}
