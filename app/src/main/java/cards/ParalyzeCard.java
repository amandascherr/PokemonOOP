package cards;

import effects.Paralyze;
import entities.Entity;
import observer.Publisher;

public class ParalyzeCard extends Card {
  Paralyze paralyzeEffect;
  private Publisher publisher;

  public ParalyzeCard(String name, int cost, Publisher publisher) {
      super(name, cost);
      description = "Causa paralisia";
      this.publisher = publisher;
    }

  /*
    Aplica o efeito paralizante no adversário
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
  
    @Override
  protected void printCardEffect(Entity myPokemon, Entity target) {
    System.out.println(myPokemon.getName() + " Paralizou o " + target.getName());
  }

    
}
