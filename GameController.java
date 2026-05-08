package game;

import game.entities.*;
import game.exceptions.InventoryFullException;
import game.exceptions.InvalidInputException;
import game.items.HealthPotion;
import game.items.Item;
import game.levels.*;
import game.utils.CombatService;
import game.weapons.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class GameController {

    private final Player   player;
    private final Scanner  scanner;
    private final Difficulty difficulty;


    private final List<Level> levels = new ArrayList<>();

    public GameController(String playerName, Difficulty difficulty, Scanner scanner) {
        this.player     = new Player(playerName);
        this.difficulty = difficulty;
        this.scanner    = scanner;

        levels.add(new Level1Forest());
        levels.add(new Level2Cave());
        levels.add(new Level3Dragon());

        for (Level level : levels) {
            level.setDifficulty(difficulty);
        }
    }


    public boolean start() {
        Main.clearScreen();
        displayGameIntro();
        chooseStartingWeapon();
        giveStartingItems();

        boolean completed = false;

        for (Level level : levels) {
            if (!player.isAlive()) break;
            completed = playLevel(level);
            if (!completed) break;
            if (player.isAlive() && !isLastLevel(level)) {
                levelComplete(level);
            }
        }
        if (player.isAlive() && completed) {
            displayVictory();
        } else {
            displayGameOver();
        }
        return showPostGameMenu();
    }


    private boolean playLevel(Level level) {
        Main.clearScreen();
        level.displayIntro();
        Main.pressEnterToContinue();

        Monster[] monsters = level.getMonsters();

        for (Monster monster : monsters) {
            if (!player.isAlive()) break;

            BattleController battle = new BattleController(player, monster, scanner);
            boolean victory = battle.startBattle();

            if (!victory) return false;

            player.resetWeaponCombo();
            player.restockArrows();
            player.gainExperience(level.getXpPerMonster());
            CombatService.printHealthReport(player);   // player typed as Damageable

            if (monsters.length > 1) {
                System.out.println("\n Monsters remaining: " +
                        countAliveMonsters(monsters, monster));
                Main.pressEnterToContinue();
            }
        }
        return player.isAlive();
    }

    private void levelComplete(Level level) {
        Main.clearScreen();

        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                     LEVEL COMPLETE!                        ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        giveRewards(level);

        if (level.healsPlayerOnCompletion()) {
            CombatService.healToFull(player);      // player typed as Healable
            System.out.println(" You rest and recover. HP fully restored!");
        } else {
            System.out.println("  " + difficulty.getLabel() +
                    " mode: no healing between levels!");
        }

        player.displayStatus();
        Main.pressEnterToContinue();
    }

    private void giveRewards(Level level) {
        Item[] rewards = level.getRewards();
        if (rewards.length == 0) return;

        System.out.println(" REWARDS:");
        for (Item item : rewards) {
            try {
                player.getInventory().addItem(item);
                System.out.println("  + " + item.getName());
            } catch (InventoryFullException e) {
                System.out.println("  Inventory full — " + item.getName() + " was lost.");
            }
        }
        System.out.println();
    }



    private void chooseStartingWeapon() {
        Main.clearScreen();
        System.out.println("=== CHOOSE YOUR WEAPON ===\n");
        System.out.println("┌─────────────────────────────────────────────┐");
        System.out.println("│ 1. IRON SWORD   – Damage: 15 | Dur: 50      │");
        System.out.println("│     Combo system (damage builds up!)        │");
        System.out.println("│                                             │");
        System.out.println("│ 2. LONGBOW      – Damage: 12 | Dur: 40      │");
        System.out.println("│     30% pierce chance + 30 arrows           │");
        System.out.println("│                                             │");
        System.out.println("│ 3. MYSTIC WAND  – Damage: 10 | Dur: 60      │");
        System.out.println("│     Random spells (Fire/Ice/Lightning)      │");
        System.out.println("└─────────────────────────────────────────────┘");
        System.out.println();

        int choice;
        try {
            choice = readIntInRange();
        } catch (InvalidInputException e) {
            System.out.println("  " + e.getMessage() + " Defaulting to Sword.");
            choice = 1;
        }

        Weapon weapon;
        if      (choice == 2) weapon = new Bow();
        else if (choice == 3) weapon = new MagicWand();
        else                  weapon = new Sword();
        player.equipWeapon(weapon);
        System.out.println("\n⚔️  You have chosen: " + weapon.getName());
        Main.pressEnterToContinue();
    }


    private boolean showPostGameMenu() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    WHAT'S NEXT?                            ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  1.  Play Again  (new character, same difficulty)          ║");
        System.out.println("║  2.  Exit Game                                             ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.print("Choose (1-2): \n\n");

        int choice = Main.getIntInput(1, 2);

        return switch (choice) {
            case 1 -> true;
            case 2 -> {
                System.out.println("\nThanks for playing! May glory follow you!\n");
                Main.scanner.close();
                System.exit(0);
                yield false;
            }
            default -> false;
        };
    }
    private void giveStartingItems() {
        int potions = difficulty.getStartingPotions();
        System.out.println(" Starting items (" + difficulty.getLabel() + " mode):");
        for (int i = 0; i < potions; i++) {
            try {
                player.getInventory().addItem(new HealthPotion());
                System.out.println("  + Health Potion");
            } catch (InventoryFullException e) {
                break;
            }
        }
        System.out.println();
        Main.pressEnterToContinue();
    }


    private int readIntInRange() throws InvalidInputException {
        System.out.print("Choose your weapon (1-3): ");
        String raw = scanner.nextLine().trim();
        try {
            int value = Integer.parseInt(raw);
            if (value < 1 || value > 3)
                throw new InvalidInputException(raw, 1, 3);
            return value;
        } catch (NumberFormatException e) {
            throw new InvalidInputException(raw, 1, 3);
        }
    }


    private boolean isLastLevel(Level level) {
        return levels.indexOf(level) == levels.size() - 1;
    }

    private int countAliveMonsters(Monster[] monsters, Monster justDefeated) {
        int count = 0;
        for (Monster m : monsters) {
            if (m != justDefeated && m.isAlive()) count++;
        }
        return count;
    }


    private void displayGameIntro() {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    YOUR JOURNEY BEGINS                     ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("Difficulty: " + difficulty);
        System.out.println();
        System.out.println("Three deadly challenges await:");
        for (Level l : levels) {
            System.out.println("  " + l.getLevelEmoji() + "  " + l.getTitle());
        }
        System.out.println();
        Main.pressEnterToContinue();
    }

    private void displayVictory() {
        Main.clearScreen();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                   CONGRATULATIONS!                       ║");
        System.out.println("║           You have conquered the Monster Arena!          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("Difficulty: " + difficulty);
        player.displayStatus();
        System.out.println("You are now a LEGENDARY WARRIOR!");
        System.out.println();
    }

    private void displayGameOver() {
        Main.clearScreen();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                      GAME OVER                           ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("Difficulty: " + difficulty);
        System.out.println("Character Level: " + player.getLevel());
        System.out.println();
    }
}
