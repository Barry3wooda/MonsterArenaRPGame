package game.weapons;
import game.entities.Monster;

public class WoodenStick extends Weapon{
    public WoodenStick(){
        super("Wooden Stick" , Integer.MAX_VALUE , 5 );
    }

    @Override
    public int calculateDamage(Monster target){
        int damage = getBaseDamage();
        System.out.println("🦯Clicky!");
        return damage;
    }
    @Override
    public boolean isBroken(){
        return false;
    }
}

