package game.items;

import game.entities.Entity;
import game.entities.Player;

public class DamageBooster extends Item{
    private final int bonusDamage;

    public DamageBooster(){
        super("Damage Booster" , "Next attack deals +10 damage" , true);
        this.bonusDamage = 10;
    }
    public DamageBooster(String name , int bonusDamage){
        super(name , "Next attack deals +" + bonusDamage + " damage" , true);
        this.bonusDamage = bonusDamage;
    }

    @Override

    public void applyEffect(Entity target){
        if(target instanceof Player player){
            player.activateDamageBooster(bonusDamage);
            System.out.println(target.getName() + " feels a surge of power!");
            System.out.println("   Next attack will deal +" + bonusDamage + " bonus damage!");
        }
    }

    public int getBonusDamage(){
        return bonusDamage;
    }

    @Override

    public boolean canUseInCombat(){
        return true;
    }

    @Override

    public boolean canUseOutOfCombat(){
        return false;
    }



}
