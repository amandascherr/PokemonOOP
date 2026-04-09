package entities;
import java.util.Random;

import effects.Poison;
import observer.Publisher;
import tools.Printer;

/**
 * Classe responsável por representar um inimigo, filha de Entidade
 * 
 * <p>É necessário instanciar a classe.</p>
 * 
 * @author Amanda Scherr
 * @version 1.0
 */
public class Enemy extends Entity{
    
    /** Variável capaz de receber um valor aleatório */
    private Random random;
    /** Inteiro que representa uma decisão de movimento do inimigo */
    public int decision;
    /** Nome do ataque principal do inimigo */
    public String mainAttack;
    
    /**
     * Construtor do inimigo
     * 
     * @param name Nome do inimigo
     * @param life Vida inicial do inimigo
     * @param maxEnergy Energia máxima do inimigo
     * @param mainAttack Nome do ataque principal do inimigo
     * @param color Cor no nome do inimigo
     */   
    public Enemy(String name, int life, int maxEnergy, String mainAttack, String color) {
        super(name, life, maxEnergy, color);
        random = new Random();
        this.mainAttack = mainAttack;
    }

    /**
     * Dá dano a um oponente
     * 
     * @param opponent Alvo do ataque
     * @param move Nome do movimento utilizado
     * @param damage Dano a ser dado
     */   
    public void attack(Entity opponent, String move, int damage) {
        double multiplier = 1 + random.nextDouble(0.6);
        int finalDamage = (int) Math.round(damage * multiplier);
        opponent.takeDamage(finalDamage);
        Printer.typingEffect("\n---> " + name + " usou " + move + " e deu " + finalDamage + " de dano em " + opponent.name + "\n", 40);
        if (multiplier == 1.5) {
            Printer.typingEffect("---> Dano crítico!\n", 30);
        }
        System.out.println();
    }

    /**
     * Decide o próximo movimento do inimigo e salva a decisão em uma variável
     */   
    public void decideNextMove() {
        decision = random.nextInt(5);
        if (decision == 4) {
            Printer.typingEffect(name + " pretende usar Veneno e dar 3 de dano por partida pelas próximas 3 partidas\n", 30);
        } else if (decision == 3) {
            Printer.typingEffect(name + " pretende usar Proteger e ganhar 6 de escudo + Usar Ataque Rápido e causar 3 de dano + multiplicador de até 1.5x\n", 30);
        } else if (decision == 2){
            Printer.typingEffect(name + " pretende usar Poison e envenenar o Adversário!\n", 30);
        } else {
            Printer.typingEffect(name + " pretende usar " + mainAttack + " e causar 8 de dano + multiplicador de até 1.5x\n", 30);
        }
    }

    /**
     * Permite que o inimigo envenene o pokémon do jogador
     * 
     * @param myPokemon Pokémon do herói
     * @param publisher Publicador de mensagens
     */   
    public void enemyPoisonPlayer(Hero myPokemon, Publisher publisher){
        Poison poisonEffect = new Poison("Envenenado", "Veneno causou 4 de dano", myPokemon, 2, 4);
        boolean stacked = myPokemon.applyEffect(poisonEffect);
        if(stacked == false){
        publisher.subscribe(poisonEffect);
        }
    }   
}
