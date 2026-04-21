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
  /** Publicador de mensagens */
  private Publisher publisher;

  /**
   * Construtor da carta de paralisia
   * 
   * @param name Nome da carta de paralisia
   * @param cost Custo da carta de paralisia
   * @param id Identificador da carta
   * @param publisher Publicador de mensagens
   */   
  public ParalyzeCard(String name, int cost, int id, Publisher publisher) {
      super(name, cost, id);
      description = "Causa paralisia";
      this.publisher = publisher;
    }

  /**
   * Aplica o efeito de paralisia no adversário
   * 
   * @param myPokemon Pokémon do herói
   * @param enemy Inimigo alvo
   */   
  @Override
  public void use(Entity myPokemon, Entity enemy){
    paralyzeEffect = new Paralyze("Paralisado", "Foi paralizado e não poderá atacar.", enemy, 1);
    boolean stacked = enemy.applyEffect(paralyzeEffect);
    if(stacked == false){
      publisher.subscribe(paralyzeEffect);
    }
    super.use(myPokemon, enemy);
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
