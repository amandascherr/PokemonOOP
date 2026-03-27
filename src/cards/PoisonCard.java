package cards;

import effects.Poison;
import entities.Entity;
import observer.Publisher;

public class PoisonCard extends Card {

  Poison poisonEffect;
  private Publisher publisher;

  public PoisonCard(String name, Publisher publisher) {
      super(name);
      this.publisher = publisher;
    }


  @Override
  public void use(Entity myPokemon, Entity enemy){
    
    poisonEffect = new Poison("Poison", "Veneno causou 4 de dano", enemy, 1, 4);
    enemy.applyEffect(poisonEffect);
    super.use(myPokemon, enemy);

  }  
  
    @Override
  protected void printCardEffect(Entity myPokemon) {
    throw new UnsupportedOperationException("Unimplemented method 'printCardEffect'");
  }
    
}
