package game;

import java.util.Scanner;

public class Main {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        displayTitle();
        mainMenu();
    }

    public static void displayTitle() {
        clearScreen();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                            ║");
        System.out.println("║                    MONSTER ARENA RPG                       ║");
        System.out.println("║                                                            ║");
        System.out.println("║                 Battle Your Way to Glory!                  ║");
        System.out.println("║                                                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    public static void mainMenu() {
        while (true) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. New Game");
            System.out.println("2. Instructions");
            System.out.println("3. Exit");
            System.out.println();
            System.out.print("Enter your choice: \n\n");

            int choice = getIntInput(1, 3);
            switch (choice) {
                case 1 -> startNewGame();
                case 2 -> showInstructions();
                case 3 -> exitGame();
            }
        }
    }

    public static void startNewGame() {
        boolean playAgain = true;
        while (playAgain) {
            clearScreen();

            System.out.println("=== CHARACTER CREATION ===\n");
            System.out.print("Enter your hero name: \n\n");
            String name = scanner.nextLine();
            if (name.trim().isEmpty()) name = "Warrior";
            System.out.println("\nWelcome " + name + "!\n");
            Difficulty difficulty = chooseDifficulty();

            pressEnterToContinue();

            GameController game = new GameController(name, difficulty, scanner);
            playAgain = game.start();
        }
    }


    private static Difficulty chooseDifficulty() {
        clearScreen();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                  SELECT DIFFICULTY                         ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        System.out.println("│ 1. 🟢  EASY                                             │");
        System.out.println("│    Monster HP/ATK/DEF: ×0.70                            │");
        System.out.println("│    Starting potions: 3 | Full heal between levels       │");
        System.out.println("│    XP bonus: ×1.50 | Berserker rages at 30% HP          │");
        System.out.println("│                                                         │");
        System.out.println("│ 2. 🟡  MEDIUM  (recommended)                            │");
        System.out.println("│    Monster HP/ATK/DEF: ×1.00 (base stats)              │");
        System.out.println("│    Starting potions: 2 | Full heal between levels       │");
        System.out.println("│    XP: ×1.00 | Berserker rages at 50% HP                │");
        System.out.println("│                                                         │");
        System.out.println("│ 3. 🔴  HARD                                             │");
        System.out.println("│    Monster HP: ×1.40 | ATK: ×1.35 | DEF: ×1.20        │");
        System.out.println("│    Starting potions: 1 | NO healing between levels      │");
        System.out.println("│    XP penalty: ×0.75 | Berserker rages at 65% HP        │");
        System.out.println("└─────────────────────────────────────────────────────────┘");
        System.out.println();
        System.out.print("Choose difficulty (1-3): \n\n");

        int choice = getIntInput(1, 3);
        Difficulty d;
        if      (choice == 1) d = Difficulty.EASY;
        else if (choice == 3) d = Difficulty.HARD;
        else                  d = Difficulty.MEDIUM;

        System.out.println("\n" + d + " selected!");
        return d;
    }


    private static void showInstructions() {
        clearScreen();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                     INSTRUCTIONS                           ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println(" OBJECTIVE:");
        System.out.println("   Battle through 3 levels and defeat all monsters!\n");
        System.out.println("  DIFFICULTY:");
        System.out.println("   Easy  — weaker monsters, more items, bonus XP");
        System.out.println("   Medium — balanced (recommended for first run)");
        System.out.println("   Hard  — stronger monsters, fewer items, no healing!\n");
        System.out.println("  COMBAT:");
        System.out.println("   Turn-based. Attack, Use Items, or Run.");
        System.out.println("   Watch your weapon durability!\n");
        System.out.println(" ITEMS:");
        System.out.println("   Health Potions, Shields, Damage Boosters\n");
        System.out.println(" MONSTERS:");
        System.out.println("   Aggressive: crits + combo bonus");
        System.out.println("   Defensive: regenerates HP each turn");
        System.out.println("   Berserker: rages at low HP (threshold varies by difficulty!)");
        System.out.println("   Dragon Boss: flies every 3rd turn — attacks miss!\n");
        pressEnterToContinue();
    }


    private static void exitGame() {
        clearScreen();
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              Thanks for playing!                           ║");
        System.out.println("║              May glory follow you!                         ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        scanner.close();
        System.exit(0);
    }

    public static int getIntInput(int min, int max) {
        while (true) {
            try {
                String input  = scanner.nextLine();
                int    choice = Integer.parseInt(input);
                if (choice >= min && choice <= max) return choice;
                System.out.print("Invalid. Enter " + min + "-" + max + ": \n\n");
            } catch (NumberFormatException e) {
                System.out.print("Please enter a number (" + min + "-" + max + "): ");
            }
        }
    }

    public static void clearScreen() {
        for (int i = 0; i < 50; i++) System.out.println();
    }

    public static void pressEnterToContinue() {
        System.out.println("\nPress ENTER to continue...");
        scanner.nextLine();
    }
}
