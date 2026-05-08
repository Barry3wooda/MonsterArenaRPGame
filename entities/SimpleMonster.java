package game.entities;

public class SimpleMonster extends Monster {
    public SimpleMonster(String name, int health, int attackPower) {
        super(name, health, attackPower, 0, "Simple");
    }

    public SimpleMonster(String name, int health, int attackPower, int defense) {
        super(name, health, attackPower, defense, "Simple");
    }

    @Override
    public int attack(Entity target) {
        int damage = getAttackPower();
        System.out.println(getName() + " attacks " + target.getName() + "!");
        target.takeDamage(damage);
        return damage;
    }
}