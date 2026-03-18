// package src;

import java.util.ArrayList;
import java.util.Collections;

public class Hero extends Entity {
    
    private DamageCard thunderbolt;
    private DamageCard electroBall;
    private DamageCard quickAttack;
    private ShieldCard protect;


    ArrayList<Card> deck = new ArrayList<Card>();
    ArrayList<Card> curCards = new ArrayList<Card>();
    ArrayList<Card> discard = new ArrayList<Card>();

    ArrayList<Card> aux;

    public Hero() {
        thunderbolt = new DamageCard("Choque do Trovão", 3, 10, 2);
        electroBall = new DamageCard("Esfera Elétrica", 2, 7, 3);
        quickAttack = new DamageCard("Ataque Rápido", 1, 3, 2);
        protect = new ShieldCard("Proteger", 2, 6, 3);

        for (int i = 0; i < thunderbolt.getAmount(); i++)
            deck.add(thunderbolt);
        for (int i = 0; i < electroBall.getAmount(); i++)
            deck.add(electroBall);
        for (int i = 0; i < quickAttack.getAmount(); i++)
            deck.add(quickAttack);
        for (int i = 0; i < protect.getAmount(); i++)
            deck.add(protect);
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
            String model = "[%d] %-16s | %-55s | %d de energia\n";
            System.out.printf(model, i, deck.get(i).getName(), deck.get(i).getDescription(), deck.get(i).getCost());
        }
    }
    // Mostra a mão do jogador.
    public void printCurCards(){
        for(int i = 0; i < curCards.size(); i++){
            String model = "[%d] %-16s | %d de energia\n";
            System.out.printf(model, i+1, curCards.get(i).getName(), curCards.get(i).getCost());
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

    public void shuffleDeck() {
        Collections.shuffle(deck);
        for (int i = 0; i < 4; i++) {
            curCards.add(deck.get(i));
            deck.remove(i);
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
