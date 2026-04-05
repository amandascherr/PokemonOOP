package cards;

import effects.Confusion;
import entities.Entity;
import observer.Publisher;

public class ConfusionCard extends Card {

  public ConfusionCard(String name, int cost) {
      super(name, cost);
    }

  Confusion confusionEffect;
  private Publisher publisher;

  public ConfusionCard(String name, int cost, Publisher publisher) {
      super(name, cost);
      description = "Faz o alvo atacar a si mesmo ou algum aliado.";
      this.publisher = publisher;
    }

  /*
    Aplica o efeito paralizante no adversário
  */
  @Override
  public void use(Entity myPokemon, Entity enemy){
  
    confusionEffect = new Confusion("Confusion", "Está confuso!", enemy, 1);
    boolean stacked = enemy.applyEffect(confusionEffect);
    if(stacked == false){
      publisher.subscribe(confusionEffect);
    }
    super.use(myPokemon, enemy);

  }  
  
  /*
    Mostra no terminal o efeito da carta usada.
  */
    @Override
  protected void printCardEffect(Entity myPokemon, Entity target) {
    System.out.println(myPokemon.getName() + "  deixou confuso o " + target.getName());
  }
  
}
