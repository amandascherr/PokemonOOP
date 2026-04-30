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

  /**
   * Construtor da carta de confusão
   * 
   * @param name Nome da carta de confusão
   * @param cost Custo da carta de confusão
   * @param id Identificador da carta
   */   
  public ConfusionCard(String name, int cost, int id) {
      super(name, cost, id);
      description = "Confunde tudo!";
    }

  /**
   * Aplica o efeito de confusão no adversário
   * 
   * @param myPokemon Pokémon do herói
   * @param enemy Inimigo alvo
   * @param publisher Responsável por publicar mensagens
   */   
  @Override
  public void use(Entity myPokemon, Entity enemy, Publisher publisher){
  
    confusionEffect = new Confusion("Confuso", "Está confuso!", enemy, 1);
    boolean stacked = enemy.applyEffect(confusionEffect);
    if(stacked == false){
      publisher.subscribe(confusionEffect);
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
    System.out.println(myPokemon.getName() + " confundiu " + target.getName() + "!");
  }
}
