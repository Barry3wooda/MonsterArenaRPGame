package game.entities;

import game.exceptions.InvalidAttackException;


public class DragonBoss extends Monster {

    private boolean flying;
    private final int fireBreathDamage;

    public DragonBoss(int hp, int atk) {
        super("Ancient Dragon", hp, atk, 5, "Boss");
        this.flying           = false;
        this.fireBreathDamage = (int) Math.round(atk * 2.0); // fire breath = 2x normal atk
    }

    @Override
    public int attack(Entity target) {

        if (flying) {
            flying = false;
            System.out.println("\n " + getName() + " dives with FIRE BREATH! \n");
            target.takeDamage(fireBreathDamage);
            return fireBreathDamage;
        }
        int damage = getAttackPower();
        System.out.println(getName() + " attacks with its claws!");
        target.takeDamage(damage);
        return damage;
    }


    @Override
    public void takeDamage(int damage) {
        if (flying) {
            throw new InvalidAttackException(
                    InvalidAttackException.Reason.TARGET_FLYING, "Player", getName());
        }
        super.takeDamage(damage);
    }

    public void updateTurn(int roundNumber) {
        if (roundNumber % 3 == 0) {
            flying = true;
            System.out.println("\n════════════════════════════════════════════════");
            System.out.println("   " + getName() + " soars into the sky!");
            System.out.println("   Your attacks will MISS this turn!");
            System.out.println("═══════════════════════════════════════════════════\n");
        } else if (flying) {
            flying = false;
        }
    }
    @Override
    public void onTurnUpdate(int turn) {
        updateTurn(turn);
    }

    @Override
    public void displayStatus() {
        System.out.println("╔═══ " + getName() + " [" + getType() + "] ═══");
        System.out.println("║ HP: " + getHealth() + "/" + getMaxHealth());
        System.out.println("║ ATK: " + getAttackPower() + " | DEF: " + getDefense());
        if (flying) {
            System.out.println("║  STATUS: FLYING — immune to attacks!");
        } else {
            System.out.println("║ STATUS: " + (isAlive() ? "GROUNDED" : "DEFEATED"));
        }
        System.out.println("╚" + "═".repeat(40));
    }
}
