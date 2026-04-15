package cards;

import effects.Poison;
import entities.Entity;
import observer.Publisher;

/**
 * Classe filha de Card para implementar o efeito de veneno
 * 
 * @author Matheus Oliveira
 * @version 1.0
 */
public class PoisonCard extends Card {

  /** Efeito de veneno */
  Poison poisonEffect;
  /** Publicador de mensagens */
  private Publisher publisher;

  /**
   * Construtor da carta de veneno
   * 
   * @param name Nome da carta de veneno
   * @param cost Custo da carta de veneno
   * @param id Identificador da carta
   * @param publisher Publicador de mensagens
   */   
  public PoisonCard(String name, int cost, int id, Publisher publisher) {
      super(name, cost, id);
      description = "Envenena o oponente";
      this.publisher = publisher;
    }

  /**
   * Usa a carta, envenenando o adversário
   * 
   * @param myPokemon Pokémon do herói
   * @param enemy Inimigo alvo
   */   
  @Override
  public void use(Entity myPokemon, Entity enemy){
    
    poisonEffect = new Poison("Envenenado", "Veneno causou 4 de dano", enemy, 3, 4);
    boolean stacked = enemy.applyEffect(poisonEffect);
    if(stacked == false){
      publisher.subscribe(poisonEffect);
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
    System.out.println(myPokemon.getName() + " utilizou Poison e envenenou " + target.getName() + "!");
  }   
}
