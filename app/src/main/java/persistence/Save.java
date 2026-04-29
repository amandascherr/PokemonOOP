package persistence;

import java.util.ArrayList;

/**
 * Classe que serve de modelo para o json de estado do jogo
 * 
 * 
 * @author Amanda Scherr
 * @version 1.0
 */
public class Save {

    /** Pontos de vida atuais do herói */
    public int life;
    /** Quantidade de ouro atual do herói */
    public int gold;
    /** Nós percorridos pelo herói */
    public ArrayList<Integer> path;
    /** Deck de cartas do herói */
    public ArrayList<Integer> deck;
    
    /**
     * Construtor padrão da Classe Save
     */
    public Save() {
    }
}
