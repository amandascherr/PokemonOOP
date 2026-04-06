package cards;

import effects.Paralyze;
import entities.Entity;
import observer.Publisher;

/**
 * Classe filha de Card para implementar a paralisia
 * 
 * @author Matheus Oliveira
 * @version 1.0
 */
public class ParalyzeCard extends Card {
  Paralyze paralyzeEffect;
  private Publisher publisher;

  /**
   * Construtor da carta de paralisia
   * 
   * @param name Nome da carta
   * @param cost Custo da carta
   * @param publisher Publicador de mensagens
   */   
  public ParalyzeCard(String name, int cost, Publisher publisher) {
      super(name, cost);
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
    paralyzeEffect = new Paralyze("Paralyze", "Foi paralizado e não pode atacar.", enemy, 1);
    boolean stacked = enemy.applyEffect(paralyzeEffect);
    if(stacked == false){
      publisher.subscribe(paralyzeEffect);
    }
    super.use(myPokemon, enemy);
  }  
  
  /**
   * Imprime a mensagem do efeito
   * 
   * @param myPokemon Pokémon do herói
   * @param target Inimigo alvo
   */   
  @Override
  protected void printCardEffect(Entity myPokemon, Entity target) {
    System.out.println(myPokemon.getName() + " Paralizou o " + target.getName());
  }

    
}
