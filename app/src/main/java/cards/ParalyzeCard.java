package cards;

import effects.Paralyze;
import entities.Entity;
import observer.Publisher;

/**
 * Classe filha de Card para implementar o efeito de paralisia
 * 
 * @author Matheus Oliveira
 * @version 1.0
 */
public class ParalyzeCard extends Card {

  /** Efeito de paralisia */
  Paralyze paralyzeEffect;

  /**
   * Construtor da carta de paralisia
   * 
   * @param name Nome da carta de paralisia
   * @param cost Custo da carta de paralisia
   * @param id Identificador da carta
   */   
  public ParalyzeCard(String name, int cost, int id) {
      super(name, cost, id);
      description = "Causa paralisia";
    }

  /**
   * Aplica o efeito de paralisia no adversário
   * 
   * @param myPokemon Pokémon do herói
   * @param enemy Inimigo alvo
   */   
  @Override
  public void use(Entity myPokemon, Entity enemy, Publisher publisher){
    paralyzeEffect = new Paralyze("Paralisado", "Foi paralizado e não poderá atacar.", enemy, 1);
    boolean stacked = enemy.applyEffect(paralyzeEffect);
    if(stacked == false){
      publisher.subscribe(paralyzeEffect);
    }
    super.use(myPokemon, enemy, publisher);
  }  
  
  /**
   * Imprime o efeito da carta
   * 
   * @param myPokemon Pokémon do herói
   * @param target Inimigo alvo
   */   
  @Override
  protected void printCardEffect(Entity myPokemon, Entity target) {
    System.out.println(myPokemon.getName() + " Paralizou o " + target.getName());
  }
}
