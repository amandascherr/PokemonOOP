package entities;
import handlers.CardHandler;

public class Hero extends Entity {
    

    private CardHandler cardHandler;

    public Hero(String name, int life, int maxEnergy, String color) {
        super(name, life, maxEnergy, color);
        cardHandler = new CardHandler();
    }

    public void use(int indexCardPosition, Entity enemy){
        cardHandler.useCard(this, indexCardPosition, enemy);
    }


    // Reinicia o turno 
    @Override
    public void resetShift(){
        super.resetShift();
        cardHandler.discardCurCards();
    }

    public CardHandler getCardHandler()
    {
        return cardHandler;
    }

}
