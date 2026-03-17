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
        curCards.get(indexCardPosition).use(this, enemy);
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

    // Mostra as cartas disponíveis para a compra
    public void printBuyList(int cardsLeft){
        System.out.printf("Escolha uma carta para a compra (%d restantes)\n", cardsLeft);
        for(int i = 0; i < deck.size(); i++){
            String model = "[%d] %-16s | %-55s | Custo: %d de energia\n";
            System.out.printf(model, i+ 1, deck.get(i).getName(), deck.get(i).getDescription(), deck.get(i).getCost());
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
