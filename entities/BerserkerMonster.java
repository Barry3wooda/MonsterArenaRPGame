package game.entities;


public class BerserkerMonster extends Monster {

    private boolean rageMode;
    private final int rageThreshold;

    public BerserkerMonster(String name, int maxHealth, int attackPower,
                            double rageThresholdFraction) {
        super(name, maxHealth, attackPower, 3, "Berserker");
        this.rageMode      = false;
        this.rageThreshold = (int) Math.round(maxHealth * rageThresholdFraction);
    }

    @Override
    public void takeDamage(int damage) {
        super.takeDamage(damage);
        if (!rageMode && getHealth() <= rageThreshold && isAlive()) {
            enterRageMode();
        }
    }

    private void enterRageMode() {
        rageMode = true;
        System.out.println("\n-----------------------------------------------");
        System.out.println("    💀 " + getName() + " enters RAGE MODE! 💀");
        System.out.println("\n-----------------------------------------------");
        setAttackPower(getAttackPower() * 2);
    }

    @Override
    public int attack(Entity target) {
        int damage = getAttackPower();
        if (rageMode) {
            System.out.println(getName() + " attacks with FURY!");
            System.out.println("⚡⚡⚡ ENRAGED STRIKE! ⚡⚡⚡");
        } else {
            System.out.println(getName() + " attacks " + target.getName());
        }
        target.takeDamage(damage);
        return damage;
    }

    @Override
    public void displayStatus() {
        super.displayStatus();
        if (rageMode) {
            System.out.println("│    RAGE MODE ACTIVE!   ");
            System.out.println("└" + "─".repeat(30));
        }
    }
}
