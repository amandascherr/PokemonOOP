package handlers;
import java.util.ArrayList;
import java.util.Collections;

import cards.Card;
import entities.Entity;
import entities.Hero;

public class CardHandler {

      ArrayList<Card> playerDeck = new ArrayList<Card>();
      ArrayList<Card> discard = new ArrayList<Card>();
      ArrayList<Card> curCards = new ArrayList<Card>();
      private final int DECKMAXSIZE = 9;
      private final int HANDSMAXSIZE  = 4;

    public void buyCurCard(int indexCardPosition){
        curCards.add(playerDeck.get(indexCardPosition));
        playerDeck.remove(indexCardPosition);

        if(playerDeck.isEmpty())
            discardToDeck();
    }

    public void discardCurCards(){
        for (int i = curCards.size() - 1; i >= 0; i--){
            discard.add(curCards.get(i));
            curCards.remove(i);
        }
    }

    public void useCard(Hero hero, int indexCardPosition, Entity enemy){
        curCards.get(indexCardPosition).use(hero, enemy);
        discard.add(curCards.get(indexCardPosition));
        curCards.remove(indexCardPosition);
    }

    // Mostra as cartas disponíveis para a compra
    public void printBuyList(int cardsLeft){
        System.out.printf("Escolha uma carta para a compra (%d restantes)\n", cardsLeft);
        for(int i = 0; i < playerDeck.size(); i++){
            String model = "[%d] %-16s | %-55s | %d de energia\n";
            System.out.printf(model, i + 1, playerDeck.get(i).getName(), playerDeck.get(i).getDescription(), playerDeck.get(i).getCost());
        }
    }

    private void discardToDeck(){
        Collections.shuffle(discard);
        for(int i = discard.size() - 1; playerDeck.size() < DECKMAXSIZE && i >=0 ; i--){
            addCard(discard.get(i));
            discard.remove(i);
        }
    }

      // Verifica se a mão atual está cheia
      public Boolean isCurFull(){
        return curCards.size() == 4;
     }

    // Embaralha o deck, para obter a mão inicial
    public void shuffleDeck() {
        Collections.shuffle(playerDeck);
        for (int i = 0; i < HANDSMAXSIZE; i++) {
            curCards.add(playerDeck.get(i));
            playerDeck.remove(i);
        }
    }

     // Mostra a mão do jogador.
     public void printCurCards(){
        for(int i = 0; i < curCards.size(); i++){
            String model = "[%d] %-16s | %d de energia\n";
            System.out.printf(model, i+1, curCards.get(i).getName(), curCards.get(i).getCost());
        }
    }

    public void addCard(Card card){
        playerDeck.add(card);
    }

  
}
