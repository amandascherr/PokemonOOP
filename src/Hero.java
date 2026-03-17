// package src;

import java.util.ArrayList;

public class Hero extends Entity {
    
    public DamageCard damageCard;
    public ShieldCard shieldCard;

    ArrayList<Card> deck = new ArrayList<Card>();
    ArrayList<Card> curCards = new ArrayList<Card>();
    ArrayList<Card> discard = new ArrayList<Card>();

    public Hero(){
        damageCard = new DamageCard(5, 6);
        shieldCard = new ShieldCard(4, 3);
        deck.add(damageCard);
        deck.add(shieldCard);
        deck.add(damageCard);
        deck.add(shieldCard);
    }

    public void useCard(int indexCardPosition, Entity enemy){
        curCards.get(indexCardPosition).effect(this, enemy);
        discard.add(curCards.get(indexCardPosition));
        curCards.remove(indexCardPosition);
    }

    public void buyCurCard(int indexCardPosition){
        curCards.add(deck.get(indexCardPosition));
        deck.remove(indexCardPosition);
    }

    public void printDeck(){
        if(deck.size() <= 2){
            discardToDeck();
        }
        for(int i = 0; i < deck.size(); i++){
        }
    }

    public void printCurCards(){
        for(int i = 0; i < curCards.size(); i++){
            System.out.println("[" + (i + 1) + "] - " + curCards.get(i).getName());
        }
    }

    public void discardToDeck(){
        for(int i =0; i < discard.size(); i++){
            deck.add(discard.get(i));
        }
        discard.clear();
    }

    public Boolean isCurFull(){
       return curCards.size() == 4;
    }

}
