// package src;

import java.util.ArrayList;

public class Hero extends Entity {
    
    public DamageCard damageCard;
    public ShieldCard shieldCard;

    ArrayList<Card> deck = new ArrayList<Card>();
    ArrayList<Card> curCards = new ArrayList<Card>();

    public Hero(){
        damageCard = new DamageCard(5, 6);
        shieldCard = new ShieldCard(4, 3);
        deck.add(damageCard);
        deck.add(shieldCard);

    }

    public void useCard(int indexCardPosition, Entity enemy){
        curCards.get(indexCardPosition).effect(this, enemy);
        curCards.remove(indexCardPosition);
    }

    public void buyCurCard(int indexCardPosition){
        curCards.add(deck.get(indexCardPosition));
    }

    public void printDeck(){
        for(int i = 0; i < deck.size(); i++){
            System.out.println("{" + (i + 1) + "} - " + deck.get(i).getName());
        }
    }

    public void printCurCards(){
        for(int i = 0; i < curCards.size(); i++){
            System.out.println("{" + (i + 1) + "} - " + curCards.get(i).getName());
        }
    }




}
