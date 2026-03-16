public abstract class Entity {

    protected String name;
    protected int life;
    protected int shield;
    protected  int energy;
    protected int maxEnergy;
    private Printer printer;

    public Entity() {
        printer = new Printer();
    }

    // Processa o dano recebido
    public  void takeDamage(int damage) {
        if (damage > shield){
            shield = 0;
            damage -= shield;
            life -= damage;
        } else {
            shield -= damage;
        }
    }

    // Atualiza os status para um novo turno
    public void resetShift(){
        shield = 0;
        energy = maxEnergy;
    }

    // Dá um escudo à entidade
    public void addShield(int shieldBonus, int cost) {
        shield += shieldBonus;
        energy -= cost;
        printer.typingEffect("\n---> " + name + " ativou Proteger e ganhou " + shield + " pontos de escudo!\n");
    }

    // Verifica se o pokemon está vivo
    public boolean isAlive(Enemy enemy) {
        if (life > 0) 
        {
            return true;
        }
        return false;
    }

    
    // Getters
    public String getName() {
        return name;
    }

    public int getLife(){
        return life;
    }

    public int getShield(){
        return shield;
    }

    public int getMaxEnergy(){
        return maxEnergy;
    }

    public int getEnergy(){
        return energy;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setLife(int life){
        this.life = life;
    }

    public void setMaxEnergy(int maxEnergy){
        this.maxEnergy = maxEnergy;
    }

    public void setEnergy(int energy){
        this.energy = energy;
    }
}
