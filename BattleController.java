package game;

import game.entities.*;
import game.exceptions.InvalidAttackException;
import game.exceptions.WeaponBrokenException;
import game.items.Item;
import game.utils.CombatService;

import java.util.List;
import java.util.Scanner;


public class BattleController {

    private final Player  player;
    private final Monster monster;
    private int turnCount;

    public BattleController(Player player, Monster monster, Scanner scanner) {
        this.player   = player;
        this.monster  = monster;
        this.turnCount = 0;
    }

    public boolean startBattle() {
        Main.clearScreen();
        System.out.println("═══════════════════════════════════════════════════════════════");
        System.out.println("                    ⚔️  BATTLE START!  ⚔️");
        System.out.println("═══════════════════════════════════════════════════════════════\n");

        displayBattleStatus();
        Main.pressEnterToContinue();

        while (player.canBeTargeted() && monster.canBeTargeted()) {
            turnCount++;
            Main.clearScreen();
            monster.onTurnUpdate(turnCount);
            System.out.println("═══════════════════════════════════════════════════════════════");
            System.out.println("                          Turn " + turnCount);
            System.out.println("═══════════════════════════════════════════════════════════════\n");

            displayQuickStatus();

            boolean continueFighting = playerTurn();
            if (!continueFighting) return false;

            if (!monster.isAlive()) { battleVictory(); return true; }

            monsterTurn();

            if (!player.isAlive()) { battleDefeat(); return false; }

            Main.pressEnterToContinue();
        }

        return player.isAlive();
    }

    private boolean playerTurn() {
        System.out.println("🎮 YOUR TURN\n");
        System.out.println("What will you do?");
        System.out.println("┌─────────────────────────────────────────────┐");
        System.out.println("│  1. ⚔️  Attack                              │");
        System.out.println("│  2. 🧪 Use Item                             │");
        System.out.println("│  3. 📊 View Status                          │");
        System.out.println("│  4. 🏃 Run Away                             │");
        System.out.println("└─────────────────────────────────────────────┘\n");
        System.out.print("Choose action (1-4): ");

        int choice = Main.getIntInput(1, 4);

        return switch (choice) {
            case 1 -> { handleAttack(); yield true; }
            case 2 -> { handleUseItem(); yield true; }
            case 3 -> {
                Main.clearScreen();
                displayBattleStatus();
                Main.pressEnterToContinue();
                yield playerTurn();
            }
            case 4 -> {
                System.out.println("\n" + player.getName() + " runs away from battle!");
                yield false;
            }
            default -> true;
        };
    }

    private void handleAttack() {
        System.out.println();
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        if (player.getCurrentWeapon().isBroken()) {
            throw new WeaponBrokenException(
                    player.getCurrentWeapon().getName(),
                    player.getCurrentWeapon().getDurability());
        }

        try {
            player.attack(monster);

        } catch (InvalidAttackException e) {
            System.out.println(" Attack failed! " + e.getMessage());
            System.out.println("   Reason: " + e.getReason());

        } catch (WeaponBrokenException e) {
            System.out.println(" " + e.getMessage());
            System.out.println("   Switching to Wooden Stick...");
        }

        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
    }

    private void handleUseItem() {
        List<Item> usableItems = player.getInventory().getUsableItems();

        if (usableItems.isEmpty()) {
            System.out.println("\n No items available!\n");
            Main.pressEnterToContinue();
            playerTurn();
            return;
        }

        System.out.println("\n INVENTORY:\n");
        for (int i = 0; i < usableItems.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + usableItems.get(i));
        }
        System.out.println("  0. Cancel\n");
        System.out.print("Choose item (0-" + usableItems.size() + "): ");

        int choice = Main.getIntInput(0, usableItems.size());
        if (choice == 0) { System.out.println("Cancelled."); playerTurn(); return; }

        Item selected = usableItems.get(choice - 1);

        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        player.useSpecificItem(selected);

        CombatService.printHealthReport(player);
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
        playerTurn();
    }

    private void monsterTurn() {
        System.out.println(" "+monster.getName() + " TURN ️\n");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        int damage = monster.getAttackPower();
        CombatService.applyDamage(player, damage, monster.getName());
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
    }


    private void displayBattleStatus() {
        player.displayStatus();
        System.out.println();
        monster.displayStatus();
    }

    private void displayQuickStatus() {
        System.out.println("📊 YOU: " + player.getHealth() + "/" + player.getMaxHealth() + " HP | " +
                "Weapon: " + player.getCurrentWeapon().getName() +
                " (" + player.getCurrentWeapon().getDurability() + " dur)");
        System.out.println(" " + monster.getName() + ": " +
                monster.getHealth() + "/" + monster.getMaxHealth() + " HP\n");
    }

    private void battleVictory() {
        System.out.println("\n");
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                          VICTORY!                        ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
        System.out.println("You have defeated " + monster.getName() + "!");
        System.out.println("Turns taken: " + turnCount + "\n");
    }

    private void battleDefeat() {
        System.out.println("\n");
        System.out.println("╔═════════════════════════════════════════════════════════╗");
        System.out.println("║                      DEFEATED  ️                        ║");
        System.out.println("╚═════════════════════════════════════════════════════════╝\n");
        System.out.println("You have been defeated by " + monster.getName() + "...\n");
    }
}
