package handlers;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import cards.Card;
import entities.Enemy;
import entities.Entity;
import entities.Hero;
import map.GameMap;
import map.NodeLevel;
import persistence.Save;
import persistence.SaveManager;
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
     * @param map Mapa atual
     */     
    public void announceBattle(Entity myPokemon, ArrayList<Enemy> enemiesList, GameMap map) {
        Printer.clearTerminal();
        NodeLevel thisNode = map.getCurrentNode();
        SoundEffect.stopSound();
        SoundEffect.playSound("sounds/battle_trainer.wav");
        System.out.println("\n========= Batalha encontrada! =========");
        Printer.typingEffect("\n========= Cuidado! Você está no " + thisNode.getName() + " =========\n", 30);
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

    /**
     * Gera uma associação entre o nome de uma entidade e sua arte ASCII
     * 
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

        for (int i = 0; i < 17; i++) {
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
    }

    /**
     * Roda a cena de derrota do jogo em caso de batalha
     * 
     * @param myPokemon Pokémon do jogador
     * @param enemy Inimigo principal da batalha
     */
    public void defeat(Entity myPokemon, Entity enemy) {
        SoundEffect.stopSound();
        System.out.println("======= " + myPokemon.getName() + " desmaiou! " + enemy.getName() + " venceu a batalha! =======");
        Printer.typingEffect("======= DERROTA =======\n", 30);
    }

     /**
     * Roda a cena de derrota do jogo em caso de não estar em batalha
     * 
     * @param myPokemon Pokémon do jogador
     * 
     */
    public void defeat(Entity myPokemon) {
        SoundEffect.stopSound();
        System.out.println("======= " + myPokemon.getName() + " desmaiou! ");
        Printer.typingEffect("======= DERROTA =======\n", 30);
    }

    /**
     * Pergunta se o jogador deseja salvar o estado atual do jogo
     * 
     * @param scanner Capaz de ler a entrada
     * @param myPokemon Pokémon do jogador
     * @param map Mapa atual
     */
    public void wantToSave(Scanner scanner, Hero myPokemon, GameMap map) {
        int input;
        System.out.println("Deseja salvar o estado atual? Atenção: Isso irá sobrescrever o salvamento atual.\n 1. Sim\n 2. Não");
        input = scanner.nextInt();
        scanner.nextLine();
        if (input == 1) {
            Printer.typingEffect("Salvando...", 50);
            Save state = new Save();
            state.life = myPokemon.getLife();
            state.gold = myPokemon.getGold();
            state.deck = myPokemon.getCardHandler().getDeck();
            state.path = map.getPath();
            SaveManager.save(state);
        } else {
            Printer.typingEffect("Progresso não salvo\n", 50);
        }
        Printer.clearTerminal();
    }

    /**
     * Pergunta se o jogador deseja carregar o último estado de jogo salvo
     * 
     * @param scanner Capaz de ler a entrada
     * @param myPokemon Pokémon do jogador
     * @param map Mapa atual
     * @param everyCard Todas as cartas existentes
     * @return True se o jogo foi carregado, False se não
     */
    public boolean wantToLoad(Scanner scanner, Hero myPokemon, GameMap map, ArrayList<Card> everyCard) {
        int input;
        System.out.println("\n 1. Iniciar novo jogo\n 2. Carregar o último salvamento");
        input = scanner.nextInt();
        scanner.nextLine();
        if (input == 2) {
            Save data = SaveManager.load();
            if (data != null) {
                myPokemon.setLife(data.life);
                myPokemon.setGold(data.gold);
                myPokemon.getCardHandler().setDeck(data.deck, everyCard);
                map.setPath(data.path);
                Printer.typingEffect("Progresso carregado", 50);
                Printer.clearTerminal();
                return true;
            } else {
                Printer.typingEffect("Não há arquivo salvo ou ele foi corrompido. Iniciando novo jogo...", 50);
            }
        } else {
            Printer.typingEffect("Iniciando novo jogo...", 50);
        }
        Printer.clearTerminal();
        return false;
    }
}
