package handlers;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;

import cards.Card;
import entities.Entity;
import entities.Hero;
import tools.Printer;

/**
 * Classe responsável por gerenciar o deck de cartas
 * 
 * <p>É necessário instanciar a classe.</p>
 * 
 * @author Matheus Oliveira
 * @version 1.0
 */
public class CardHandler {

    /** Deck do jogador */
    ArrayList<Card> playerDeck = new ArrayList<Card>();
    /** Pilha de descarte */
    ArrayList<Card> discard = new ArrayList<Card>();
    /** Cartas atuais do jogador */
    ArrayList<Card> curCards = new ArrayList<Card>();
    /** Tamanho máximo, em cartas, do deck */
    private final int DECKMAXSIZE = 9;
    /** Tamanho máximo, em cartas, da mão do jogador */
    private final int HANDSMAXSIZE  = 4;

    /**
     * Construtor padrão da classe CardHandler
     */
    public CardHandler() {
    }

    /**
     * Compra uma carta do deck
     * 
     * @param indexCardPosition Índice da carta no baralho
     */   
    public void buyCurCard(int indexCardPosition){
        curCards.add(playerDeck.get(indexCardPosition));
        playerDeck.remove(indexCardPosition);

        if(playerDeck.isEmpty())
            discardToDeck();
    }

    /**
     * Descarta a mão atual do jogador para a pilha de descarte
     */   
    public void discardCurCards(){
        for (int i = curCards.size() - 1; i >= 0; i--){
            discard.add(curCards.get(i));
            curCards.remove(i);
        }
    }

    /**
     * Usa uma carta, adicionando-a à pilha de descarte
     * 
     * @param hero Pokémon do jogador
     * @param indexCardPosition Índice da carta no baralho
     * @param enemy Alvo da carta
     */   
    public void useCard(Hero hero, int indexCardPosition, Entity enemy){
        if (hero.getEnergy() >= curCards.get(indexCardPosition).getCost()){
        curCards.get(indexCardPosition).use(hero, enemy);
        discard.add(curCards.get(indexCardPosition));
        curCards.remove(indexCardPosition);
        } else {
            Printer.typingEffect("\n---> Não há energia o suficiente para utilizar este golpe! Perdeu a vez\n", 30);
            hero.setEnergy(0);
        }
    }

    /**
     * Imprime a lista de cartas disponíveis para a compra
     * 
     * @param cardsLeft Quantidade de cartas ainda disponíveis para a compra
     */       
    public void printBuyList(int cardsLeft){
        System.out.printf("Escolha uma carta para a compra (%d restantes)\n", cardsLeft);
        for(int i = 0; i < playerDeck.size(); i++){
            String model = "[%d] %-16s | %-55s | %d de energia\n";
            System.out.printf(model, i + 1, playerDeck.get(i).getName(), playerDeck.get(i).getDescription(), playerDeck.get(i).getCost());
        }
    }

    /**
     * Embaralha e adiciona a pilha de descarte ao deck
     */       
    private void discardToDeck(){
        Collections.shuffle(discard);
        for(int i = discard.size() - 1; playerDeck.size() < DECKMAXSIZE && i >=0 ; i--){
            addCard(discard.get(i));
            discard.remove(i);
        }
    }

    /**
     * Verifica se a mão atual está cheia
     * 
     * @return [False] se não; [True] se sim
     */    
    public Boolean isCurFull(){
        return curCards.size() == 4;
     }

    /**
     * Embaralha o deck para obter uma mão inicial aleatória
     */    
    public void shuffleDeck() {
        Collections.shuffle(playerDeck);
        for (int i = 0; i < HANDSMAXSIZE; i++) {
            curCards.add(playerDeck.get(i));
            playerDeck.remove(i);
        }
    }

    /**
     * Imprime no terminal a mão do jogador
     */   
    public void printCurCards(){
        try {
            String template = Files.readString(Paths.get("../text/ui.txt"));
            String[][] boxes = new String[curCards.size()][];

            for (int i = 0; i < curCards.size(); i++) {
                String name = "[" + (i + 1) + "] " + curCards.get(i).getName();
                String energy = curCards.get(i).getCost() + " ⚡";
                String description = curCards.get(i).getDescription();

                String box = String.format(template, name, energy, description);
                boxes[i] = box.split("\n");
            }

            for (int i = 0; i < boxes[0].length; i++) {
                for (int j = 0; j < boxes.length; j++) {
                    System.out.print(boxes[j][i] + "                  ");
                }
                System.out.println();
            }

        } catch (Exception ex) {
            System.out.println("Não foi possível carregar a interface visual");
        }
    }

    /**
     * Adiciona uma carta ao deck
     * 
     * @param card Carta em questão
     */   
    public void addCard(Card card){
        playerDeck.add(card);
    }
}
