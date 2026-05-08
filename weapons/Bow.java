package game.weapons;
import game.entities.Monster;

public class Bow extends Weapon{
    private final double pierceChance;
    private int arrows;

    public Bow(){
        super("LongBow" , 40 , 12);
        this.pierceChance = 0.3; // 30% chance
        this.arrows = 30;
    }
    @Override
    public int calculateDamage(Monster target){
        if( arrows <= 0) {
            System.out.println(" Out of arrows!");
            return 0;
        }
        arrows --;
        int damage = getBaseDamage();

        if (Math.random() < pierceChance){
            System.out.println(" Arrow PIERCES through defenses!");
            damage += 5 ;
        }

        System.out.println(" Arrows remaining: " + arrows + "/30");

        return damage;
        }
    @Override
    public boolean isOutOfAmmo() {
        return getArrows() == 0;
    }
    @Override
    public void restock() {
        restockArrows(10);
    }
    public int getArrows(){
        return arrows;
    }
    public void restockArrows(int amount){
        if(arrows <= 40){
            arrows += amount;
        System.out.println(" Restocked " + amount + " arrows! Total: " + arrows);
        }
        System.out.println("The arrows are Full !!");
    }

    @Override
    public String toString(){
        return super.toString() + " [Arrows: " + arrows + "/30]";
    }
}
