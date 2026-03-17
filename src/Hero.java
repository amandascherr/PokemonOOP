// package src;

import java.util.ArrayList;

public class Hero extends Entity {
    
    private DamageCard thunderbolt;
    private ShieldCard protect;
    private DamageCard thunder;


    ArrayList<Card> deck = new ArrayList<Card>();
    ArrayList<Card> curCards = new ArrayList<Card>();
    ArrayList<Card> discard = new ArrayList<Card>();

    public Hero(){
        thunderbolt = new DamageCard("Choque do Trovão", 5, 6);
        protect = new ShieldCard("Proteger", 4, 3);
        thunder = new DamageCard("Trovoada!", 6, 7);
        deck.add(thunderbolt);
        deck.add(protect);
        deck.add(thunderbolt);
        deck.add(protect);
        deck.add(thunder);
    }

    // Uso da carta com base no input do index.
    public void useCard(int indexCardPosition, Entity enemy){
        curCards.get(indexCardPosition).effect(this, enemy);
        discard.add(curCards.get(indexCardPosition));
        curCards.remove(indexCardPosition);
    }

    // Compra carta para mão do jogador.
    public void buyCurCard(int indexCardPosition){
        curCards.add(deck.get(indexCardPosition));
        deck.remove(indexCardPosition);

        if(deck.isEmpty())
            discardToDeck();
    }

    // Mostra o Deck como está do jogador.
    public void printDeck(){
        System.out.println("Compre sua carta: ");
        for(int i = 0; i < deck.size(); i++){
            Printer.typingEffect(" " + (i+1) + " - " + deck.get(i).getName() + "\n", 15);
        }
    }
    // Mostra a mão do jogador.
    public void printCurCards(){
        for(int i = 0; i < curCards.size(); i++){
            System.out.println("[" + (i + 1) + "] - " + curCards.get(i).getName());
        }
    }

    public void discardToDeck(){
        for(int i = discard.size() - 1; deck.size() < 5 && i >=0 ; i--){
            deck.add(discard.get(i));
            discard.remove(i);
        }
    }
    // Descarta cartas da mão do herói no final do turno
    private void discardCurCards(){
        for(int i = curCards.size() - 1; i >= 0; i--){
            discard.add(curCards.get(i));
            curCards.remove(i);
        }

    }

    @Override
    public void resetShift(){
        super.resetShift();
        discardCurCards();
    }

    public Boolean isCurFull(){
       return curCards.size() == 4;
    }

}
