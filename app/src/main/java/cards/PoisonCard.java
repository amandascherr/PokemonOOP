package cards;

import effects.Poison;
import entities.Entity;
import observer.Publisher;

public class PoisonCard extends Card {

  Poison poisonEffect;
  private Publisher publisher;

  public PoisonCard(String name, int cost, Publisher publisher) {
      super(name, cost);
      description = "Envenena o oponente";
      this.publisher = publisher;
    }

    /*
    
      Aplica o efeito de veneno no adversário.
    */
  @Override
  public void use(Entity myPokemon, Entity enemy){
    
    poisonEffect = new Poison("Poison", "Veneno causou 4 de dano", enemy, 3, 4);
    boolean stacked = enemy.applyEffect(poisonEffect);
    if(stacked == false){
      publisher.subscribe(poisonEffect);
    }
    super.use(myPokemon, enemy);


  }  
  
    @Override
  protected void printCardEffect(Entity myPokemon, Entity target) {
    System.out.println(myPokemon.getName() + " utilizou Poison e envenenou " + target.getName() + "!");
  }
    
}
