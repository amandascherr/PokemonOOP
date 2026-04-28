package cards;
import java.util.Random;

import entities.Entity;
import observer.Publisher;
import tools.Printer;

/**
 * Classe filha de Card para implementar o dano
 * 
 * @author Amanda Scherr
 * @version 1.0
 */
public class DamageCard extends Card {

    /** Dano base da carta */
    private final int baseDamage;
    /** Variável capaz de receber um valor aleatório */
    Random random;
    /** Dano final, após as devidas especificações do cenário */
    private int finalDamage;

    /**
     * Construtor da carta de dano
     * 
     * @param name Nome da carta
     * @param cost Custo da carta
     * @param id Identificador da carta
     * @param baseDamage Dano base da carta
     */   
    public DamageCard(String name, int cost, int id, int baseDamage){
        super(name, cost, id);
        this.baseDamage = baseDamage;
        this.description = "Inflige Dano";
        random = new Random();
    }


    /**
     * Usa a carta, causando dano ao adversário
     * 
     * @param myPokemon Pokémon do herói
     * @param enemy Inimigo alvo
     */   
    @Override
    public void use(Entity myPokemon, Entity enemy, Publisher publisher) {
        double multiplier = 1 + random.nextDouble(0.6);
        finalDamage = (int) Math.round(baseDamage * multiplier);
        enemy.takeDamage(finalDamage);
        super.use(myPokemon, enemy, publisher);

        if (multiplier == 1.5) {
            Printer.typingEffect("---> Dano crítico!\n", 30);
        }

        finalDamage = 0;
    }

    
    /**
     * Imprime o efeito da carta
     * 
     * @param myPokemon Pokémon do herói
     * @param target Inimigo alvo
     */   
    @Override
    protected void printCardEffect(Entity myPokemon, Entity target) {
        Printer.typingEffect("\n---> " + myPokemon.getName() + " usou " + name + " e deu " + finalDamage + " de dano em " + target.getName() + "!\n", 30);
    }
}
