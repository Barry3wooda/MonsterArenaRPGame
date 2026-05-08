package game.entities;

public class DefensiveMonster extends Monster {
    private final int regenerationAmount;

    public DefensiveMonster(String name , int maxHealth , int attackPower){
        super(name , maxHealth , attackPower , 8 , "Defensive");
        this.regenerationAmount = 5;
    }

    @Override
    public int attack( Entity target){
        System.out.println(getName() + " carefully attacks " + target.getName());

        int damage = getAttackPower();
        target.takeDamage(damage);

        if ( getHealth() < getMaxHealth() && isAlive()){
            int oldHealth = getHealth();
            int newHealth = Math.min(getHealth() + regenerationAmount , getMaxHealth());
            setHealth(newHealth);
            int healed = newHealth - oldHealth;
            if(healed > 0 ){
                System.out.println(" " + getName() + " regenerates " + healed + " HP!");
            }
        }
        return damage;
    }
    @Override
    public void displayStatus() {
        super.displayStatus();
        if(getHealth() < getMaxHealth()){
            System.out.println("│  Regenerating: +" + regenerationAmount + " HP per turn");
            System.out.println("└" + "─".repeat(30));
        }
    }
}
