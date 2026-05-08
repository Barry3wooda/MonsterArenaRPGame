package game.weapons;
import game.entities.Monster;


public class MagicWand extends Weapon{
    private int mana;
    private final int maxMana;
    private static final int spellCost = 5;

    public MagicWand() {
        super("Mystic Wand" , 60 , 10);
        this.maxMana = 50;
        this.mana = maxMana;
    }
    @Override
    public int calculateDamage(Monster target){
        int damage;
        if(mana >= spellCost){
            damage = castSpell();
            mana -= spellCost;
        }else{
            System.out.println("  Not enough mana! Basic attack only.");
            damage = getBaseDamage();
        }
        restoreMana();

        return damage;
    }
    private int castSpell(){
        double roll = Math.random();
        int damage;

        if(roll < 0.33){
            damage = getBaseDamage() + 10;
            System.out.println(" FIREBALL! ");
        }else if(roll < 0.66){
            damage = getBaseDamage() + 5;
            System.out.println("️  ICE LANCE - Target slowed! ");
        }else{
            damage = getBaseDamage() + 15;
            System.out.println("⚡ LIGHTNING BOLT! ⚡");
        }
        return damage;
    }
    private void restoreMana(){
        mana = Math.min(mana + 3, maxMana);
    }
    public int getMana(){
        return mana;
    }
    @Override
    public String toString(){
        return super.toString() + " [Mana: "+ mana + "/" + maxMana + "]";
    }
}
