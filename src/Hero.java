package src;

public class Hero {

    public String name;
    public int life;
    public int shield;

    public static void takeDamage(String[] args) {
        
    }

    public static void getShield(String[] args) {

    }

    public boolean isAlive(String[] args) {
        if (life > 0) 
        {
            return true;
        }
        return false;
    }
}
