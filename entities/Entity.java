package game.entities;


public abstract class Entity {

    private final String name;
    private int health;
    private int maxHealth;

    public Entity(String name, int maxHealth) {
        this.name      = name;
        this.maxHealth = maxHealth;
        this.health    = maxHealth;
    }

    public String getName()    { return name; }
    public int getHealth()     { return health; }
    public int getMaxHealth()  { return maxHealth; }

    public void setHealth(int health) {
        if      (health < 0)          this.health = 0;
        else this.health = Math.min(health, maxHealth);
    }

    public void setMaxHealth(int newMax) {
        int delta  = newMax - this.maxHealth;
        this.maxHealth = newMax;
        setHealth(getHealth() + delta);   // raise current HP too
    }

    public boolean isAlive() { return health > 0; }

    public abstract void takeDamage(int damage);
    public abstract void displayStatus();
}
