package cards;

import effects.Confusion;
import entities.Entity;
import observer.Publisher;

/**
 * Classe filha de Card para implementar o efeito de confusão
 * 
 * @author Matheus Oliveira
 * @version 1.0
 */
public class ConfusionCard extends Card {

  /** Efeito de confusão */
  Confusion confusionEffect;
  /** Publicador de mensagens */
  private Publisher publisher;

  /**
   * Construtor da carta de confusão
   * 
   * @param name Nome da carta de confusão
   * @param cost Custo da carta de confusão
   * @param id Identificador da carta
   * @param publisher Publicador de mensagens
   */   
  public ConfusionCard(String name, int cost, int id, Publisher publisher) {
      super(name, cost, id);
      description = "Confunde tudo!";
      this.publisher = publisher;
    }

  /**
   * Aplica o efeito de confusão no adversário
   * 
   * @param myPokemon Pokémon do herói
   * @param enemy Inimigo alvo
   */   
  @Override
  public void use(Entity myPokemon, Entity enemy){
  
    confusionEffect = new Confusion("Confuso", "Está confuso!", enemy, 1);
    boolean stacked = enemy.applyEffect(confusionEffect);
    if(stacked == false){
      publisher.subscribe(confusionEffect);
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
    System.out.println(myPokemon.getName() + " confundiu " + target.getName() + "!");
  }
}
