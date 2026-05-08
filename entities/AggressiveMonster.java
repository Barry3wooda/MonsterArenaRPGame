package game.entities;

public class AggressiveMonster extends Monster{
    private final double criticalChance;
    private int consecutiveHits;

    public AggressiveMonster(String name , int maxHealth , int attackPower){
        super(name , maxHealth , attackPower , 2 , "Aggressive");
        this.criticalChance = 0.25;
        this.consecutiveHits = 0;
    }
    @Override
    public int attack ( Entity target){
        System.out.println(getName() + " aggressively attacks " + target.getName() + "!");
        int damage = getAttackPower();
        consecutiveHits++;

        if(Math.random() < criticalChance){
            damage *= 2;
            System.out.println("   CRITICAL HIT!  ");
        }

        if(consecutiveHits >= 3){
            int bonusDamage = 5;
            damage += bonusDamage;
            System.out.println("  Relentless attack! +" + bonusDamage + " bonus damage!");
        }

        target.takeDamage(damage);
        return damage;
    }

    @Override
    public void takeDamage( int damage){
        super.takeDamage(damage);
        consecutiveHits -=1;
    }

}
