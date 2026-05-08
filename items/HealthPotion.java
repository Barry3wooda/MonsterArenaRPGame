package game.items;

import game.entities.Entity;

public class HealthPotion extends Item {
    private final int healAmount;

    public HealthPotion(){
        super("Health Potion" , "Restores 30 HP" , true);
        this.healAmount = 30;
    }

    public HealthPotion(String name , int healAmount){
        super(name , "Restores " + healAmount + " HP" , true);
        this.healAmount = healAmount;
    }

    public void applyEffect(Entity target){
        int currentHealth = target.getHealth();
        int maxHealth = target.getMaxHealth();
        int newHealth = Math.min(currentHealth + healAmount , maxHealth);

        target.setHealth(newHealth);
        int actualHealing = newHealth - currentHealth;
        System.out.println(" " + target.getName() + " restored " + actualHealing + " HP!");
        System.out.println("    HP: " + currentHealth + " -> "+ newHealth);
    }

    @Override
    public boolean canUseInCombat(){
        return true;   // Can use during battle
    }

    @Override
    public boolean canUseOutOfCombat(){
        return true;    // Can use anytime
    }

}
