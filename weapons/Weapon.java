package game.weapons;
import game.entities.Monster;

public abstract class Weapon {
    private final String name;
    private int durability;
    private final int baseDamage;
    private final int maxDurability;

    public Weapon(String name, int durability, int baseDamage) {
        this.name = name;
        this.baseDamage = baseDamage;
        this.durability = durability;
        this.maxDurability = durability;
    }
    public String getName() {
        return name;
    }
    public int getDurability() {
        return durability;
    }
    public int getBaseDamage() {
        return baseDamage;
    }
    public int getMaxDurability() {
        return maxDurability;
    }
    public boolean isBroken(){
        return durability <= 0;
    }
    public void decreaseDurability(){
        durability -= 1;
        if(durability < 0) {
            durability = 0;
        }
    }

    public abstract int calculateDamage(Monster target);


    public final int attack(Monster target){
        if(isBroken()){
            System.out.println("❌ " + name + " is broken and cannot be used!");
            return 0;
        }
        System.out.println("⚔️  Attacking with " + name + "...");
        int damage = calculateDamage(target);

        decreaseDurability();

        if (isBroken()){
            System.out.println("💔 " + name + " broke after this attack!");
        }
        return damage;
    }
    public void restock() {}
    public boolean isOutOfAmmo() { return false;}
    public void resetCombo() {}


    @Override
    public String toString(){
        String status = isBroken() ? "BROKEN" : durability + "/" + maxDurability;
        return name + " (Damage: "+ baseDamage + " ,Durability: "+ status + ")";
    }
}

