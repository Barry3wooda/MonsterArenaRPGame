package game.utils;

import game.exceptions.InvalidAttackException;
import game.interfaces.Damageable;
import game.interfaces.Healable;
import game.interfaces.Targetable;


public class CombatService {


    public static void healToFull(Healable target) {
        target.healToFull();
    }

    public static void applyDamage(Damageable target, int dmg, String attackerName) {
        if (!target.isAlive()) {
            String targetName = target.getName();
            throw new InvalidAttackException(
                    InvalidAttackException.Reason.TARGET_ALREADY_DEAD, attackerName, targetName);
        }
        target.takeDamage(dmg);
        target.displayDamageStatus();
    }

    public static void printHealthReport(Damageable target) {
        System.out.println("=== Health Report ===");
        target.displayDamageStatus();
        System.out.println("Status: " + (target.isAlive() ? "ALIVE" : "DEFEATED"));
    }
}
