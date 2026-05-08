package game.entities;
import game.interfaces.Damageable;
import game.interfaces.Targetable;

public abstract class Monster extends Entity implements Damageable , Targetable {
    private int attackPower;
    private int defense;
    private final String type;

    public Monster(String name , int health , int attackPower , int defense , String type){
        super(name, health);
        this.attackPower = attackPower;
        this.defense = defense;
        this.type = type;
    }

    public int getAttackPower(){
        return attackPower;
    }

    public int getDefense(){
        return defense;
    }

    public String getType(){
        return type;
    }

    public void setAttackPower(int attackPower){
        this.attackPower = attackPower;
    }
    public void onTurnUpdate(int turn) {}

    public void setDefense(int defense){
        this.defense = defense;
    }

    @Override
    public void takeDamage(int damage) {
        int actualDamage = Math.max(0 , damage - defense);

        if(defense > 0 && actualDamage < damage){
            System.out.println(getName() + " defends! Blocked " + defense + " damage");
        }

        if(actualDamage > 0){
            setHealth(getHealth() - actualDamage);
            System.out.println(getName() + " takes " + actualDamage + " damage! HP: " + getHealth() + "/" + getMaxHealth());

        } else {
            System.out.println(getName() + " blocks all damage!");
        }

        if(!isAlive()){
            System.out.println(getName() + " has been defeated!");
        }
    }

    @Override
    public int getCurrentHealth(){
        return getHealth();
    }

    @Override
    public void displayStatus(){
        System.out.println("┌─── " + getName() + " ───");
        System.out.println("│ HP: "+getHealth() + "/"+getMaxHealth());
        System.out.println("│ Attack: " + attackPower + " | DEF: " + defense);
        System.out.println("│ Status: " + (isAlive()?"ALIVE" : "DEFEATED"));
        System.out.println("└" + "─".repeat(30));
    }

    public abstract int attack(Entity target);

}
