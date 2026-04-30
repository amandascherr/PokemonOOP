package handlers;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

import cards.Card;
import entities.Entity;
import entities.Hero;
import observer.Publisher;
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

    /** Todas as cartas do jogo */
    public static ArrayList<Card> everyCard = new ArrayList<Card>();
    /** Deck do jogador */
    ArrayList<Card> playerDeck = new ArrayList<Card>();
    /** Pilha de descarte */
    ArrayList<Card> discard = new ArrayList<Card>();
    /** Cartas atuais do jogador */
    ArrayList<Card> curCards = new ArrayList<Card>();
    /** Tamanho máximo, em cartas, do deck */
    private final int DECKMAXSIZE = 11;
    /** Deck do jogador, em identificadores */
    ArrayList<Integer> deckIDs = new ArrayList<Integer>();

    /**
     * Construtor padrão da classe CardHandler
     */
    public CardHandler() {
    }

    /**
     * Compra uma carta do deck
     */   
    public void buyCurCard(){
        curCards.add(playerDeck.get(0));
        playerDeck.remove(0);

        if(playerDeck.isEmpty())
            discardToDeck();
    }

    /**
     * Remove uma carta do Deck aleatoriamente
     * 
     * @return A carta removida
     */
    public Card removeCard(){
        Random random = new Random();
        Card card = playerDeck.get(random.nextInt(playerDeck.size()));
        playerDeck.remove(card);
        return card;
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
     * @param publisher Responsável por publicar mensagens
     */   
    public void useCard(Hero hero, int indexCardPosition, Entity enemy, Publisher publisher){
        if (hero.getEnergy() >= curCards.get(indexCardPosition).getCost()){
        curCards.get(indexCardPosition).use(hero, enemy, publisher);
        discard.add(curCards.get(indexCardPosition));
        curCards.remove(indexCardPosition);
        } else {
            Printer.typingEffect("\n---> Não há energia o suficiente para utilizar este golpe! Perdeu a vez\n", 30);
            hero.setEnergy(0);
        }
    }

    /**
     * Devolve o tamanho do deck do jogador.
     * @return Tamanho do deck.
     */
    public int getDeckSize(){
        return playerDeck.size();
    }

    /**
     * Devolve o tamanho da lista de descarte.
     * @return Tamanho do descarte
     */
    public int getDiscardSize(){
        return discard.size();
    }

    /**
     * Embaralha e adiciona a pilha de descarte ao deck
     */       
    public void discardToDeck(){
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
     * Embaralha o deck para obter uma mão aleatória com as 4 primeiras cartas que saírem
     */    
    public void shuffleDeck() {
        Collections.shuffle(playerDeck);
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

    /**
     * Retorna o id de todas as cartas do deck (getter)
     * 
     * @return deckIDs, lista com o id de todas as cartas do deck
     */   
    public ArrayList<Integer> getDeck() {
        for (Card card : playerDeck) {
            deckIDs.add(card.getID());
        }
        return deckIDs;
    }

    /**
     * Encontra uma carta dentre todas as existentes a partir de seu id
     * 
     * @param id Identificador da carta buscada
     * @param everyCard Todas as cartas existentes
     */   
    private Card findCardByID(int id, ArrayList<Card> everyCard) {
        for (Card card : everyCard) {
            if (card.getID() == id) {
                return card;
            }
        }
        return null;
    }

    /**
     * Atribui cartas ao deck (setter)
     * 
     * @param deckIDs Identificadores de todas as cartas do deck
     * @param everyCard Todas as cartas existentes
     */   
    public void setDeck(ArrayList<Integer> deckIDs, ArrayList<Card> everyCard) {
        for (int id : deckIDs) {
            Card card = findCardByID(id, everyCard);
            if (card != null) {
                this.playerDeck.add(card);
            }
        }
    }

    /**
     * Getter para ter um deck do jogador
     * @return O deck do Jogador
     */
    public ArrayList<Card> getPlayerDeck(){
        return playerDeck;
    }

}

