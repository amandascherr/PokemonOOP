package events;

import entities.Hero;
import tools.Printer;

public class Campfire extends Event {

  Hero myPokemon;

  public Campfire(Hero myPokemon){
    this.myPokemon = myPokemon;
  }

  @Override
  public void start() {
    Printer.clearTerminal();
    Printer.typingEffect("Voce está na fogueira...\n", 30);
    Printer.typingEffect("Descansando enquanto recupera vida...\n", 30);
    System.out.println("1 de vida...");
    Printer.sleep(400);
    System.out.println("3 de vida...");
    Printer.sleep(400);
    System.out.println("7 de vida...");

    Printer.typingEffect("Voce recuperou 11 de vida!! \n", 30);
    myPokemon.setLife(myPokemon.getLife() + 11);


  }
  
}
