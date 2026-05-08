package game.items;
import game.entities.Entity;

public class Shield extends Item{
    private final int defenseBonus;
    private int durability;
    private final int maxDurability;
    private boolean active;

    public Shield(){
        super("Wooden Shield" , "Blocks 5 damage per hit" , false);
        this.defenseBonus = 5;
        this.durability = 10;
        this.maxDurability = 10;
        this.active = false;
    }
    public Shield(String name , int defenseBonus , int durability){
        super(name , "Blocks " + defenseBonus + " damage per hit", false);
        this.defenseBonus = defenseBonus;
        this.durability = durability;
        this.maxDurability = durability;
        this.active = false;
    }

    @Override

    public void applyEffect(Entity target){
        active = true;
        System.out.println(" " + target.getName() + " equips the shield!");
        System.out.println("   Shield will block " + defenseBonus + " damage per hit");
        System.out.println("   Shield durability: " + durability + "/" + maxDurability);

    }

    public int absorbDamage(int incomingDamage){
        if(!active || durability <= 0){
            System.out.println(" Shield is broken!");
            return incomingDamage;  // No protection
        }

        int blocked = Math.min(defenseBonus , incomingDamage);
        int remainingDamage = incomingDamage - blocked;

        durability --;

        System.out.println("🛡️ Shield blocks " + blocked + " damage!");
        System.out.println("   Shield durability: " + durability + "/" + maxDurability);

        if (durability <= 0) {
            System.out.println(" Shield broke!");
            active = false;
        }
        return remainingDamage;
    }

    public boolean isActive() {
        return active && durability > 0;
    }

    public boolean isBroken(){
        return durability <= 0;
    }

    public int getDefenseBonus(){
        return defenseBonus;
    }

    public int getDurability(){
        return durability;
    }
    @Override

    public boolean canUseInCombat(){
        return true;
    }

    @Override

    public boolean canUseOutOfCombat(){
        return false; // Only useful in combat
    }

    @Override
    public String toString(){
        String status;
        if (durability <= 0) {
            status = " (BROKEN)";
        } else {
            status = " (Not equipped)";
        }
        return super.toString() + status;
    }
}
