package game.levels;

import game.Difficulty;
import game.entities.Monster;
import game.items.Item;

public abstract class Level {

    public Difficulty difficulty;

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public abstract Monster[] getMonsters();
    public abstract String    getIntro();
    public abstract Item[]    getRewards();
    public abstract String    getTitle();

    public int getBaseXpPerMonster() { return 30; }

    public int getXpPerMonster() {
        return difficulty != null
                ? difficulty.scaleXp(getBaseXpPerMonster())
                : getBaseXpPerMonster();
    }

    public boolean healsPlayerOnCompletion() {
        return difficulty == null || difficulty.healsPlayerBetweenLevels();
    }


    public void displayIntro() {
        printBanner(getLevelEmoji(), getTitle());
        System.out.println(getIntro());
        System.out.println();
    }

    protected void printBanner(String emoji, String title) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.printf ("║  %s  %-54s║%n", emoji, title);
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    public String getLevelEmoji() { return "⚔️"; }
}
