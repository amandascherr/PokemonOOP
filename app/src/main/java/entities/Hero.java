package entities;
import handlers.CardHandler;
import observer.Publisher;

/**
 * Classe responsável por representar um herói, filha de Entidade
 * 
 * <p>É necessário instanciar a classe.</p>
 * 
 * @author Amanda Scherr
 * @version 1.0
 */
public class Hero extends Entity {
    
    /** Gerenciador de deck */
    private CardHandler cardHandler;
    /** Dinheiro do jogador */
    private int gold;

    /**
     * Construtor do herói
     * 
     * @param name Nome do herói
     * @param life Vida inicial do herói
     * @param maxEnergy Energia máxima do herói
     * @param color Cor no nome do herói
     */   
    public Hero(String name, int life, int maxEnergy, String color) {
        super(name, life, maxEnergy, color);
        cardHandler = new CardHandler();
    }

    /**
     * Permite que o jogador use uma carta
     * 
     * @param indexCardPosition Índice da carta selecionada
     * @param enemy Inimigo alvo
     * @param publisher Responsável por publicar mensagens
     */   
    public void use(int indexCardPosition, Entity enemy, Publisher publisher){
        cardHandler.useCard(this, indexCardPosition, enemy, publisher);
    }

    /**
     * Reinicia os status do herói antes de um turno
     */   
    @Override
    public void resetShift(){
        super.resetShift();
        cardHandler.discardCurCards();
    }

    /**
     * Obtém o gerenciador de cartas (Getter)
     * @return Gerenciador de cartas
     */   
    public CardHandler getCardHandler()
    {
        return cardHandler;
    }

    /**
     * Devolve a quantidade de ouro
     * @return Ouro do jogador
     */
    public int getGold(){
        return gold;
    }

    /**
     * Define a quantidade de ouro
     * @param gold ouro do jogador
     */
    public void setGold(int gold){
        this.gold = gold;
    }
    /**
     * Adiciona ouro ao jogador.
     * @param gold Ouro a ser adicionado
     */
    public void addGold(int gold){
        this.gold += gold;
        if (this.gold <= 0){
            this.gold = 0;
        }
    }

}
