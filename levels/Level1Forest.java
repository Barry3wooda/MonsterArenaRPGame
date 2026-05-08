package game.levels;

import game.Difficulty;
import game.entities.BerserkerMonster;
import game.entities.Monster;
import game.entities.SimpleMonster;
import game.items.HealthPotion;
import game.items.Item;
import game.items.Shield;


public class Level1Forest extends Level {

    private static final int GOBLIN_HP  = 30, GOBLIN_ATK  = 8;
    private static final int WARRIOR_HP = 40, WARRIOR_ATK = 10;

    @Override
    public String getTitle()    { return "Level 1: Dark Forest"; }

    @Override
    public String getLevelEmoji() { return "🌲"; }

    @Override
    public String getIntro() {
        String extra = "";
        if (difficulty != null) {
            if      (difficulty == Difficulty.EASY) extra = "\n TIP: Easy mode — monsters are weaker. Good luck!";
            else if (difficulty == Difficulty.HARD) extra = "\n  WARNING: Hard mode — these goblins hit HARD!";
        }
        return """
                You enter a dark, twisted forest.
                The trees seem alive, watching your every move.
                Suddenly, you hear growling from the shadows...

                 Objective: Defeat all monsters
                 Reward: Items + Experience""" + extra;
    }

    @Override
    public Monster[] getMonsters() {
        double rage = difficulty != null ? difficulty.getBerserkerRageThreshold() : 0.50;
        int gHp  = difficulty != null ? difficulty.scaleHp(GOBLIN_HP)   : GOBLIN_HP;
        int gAtk = difficulty != null ? difficulty.scaleAtk(GOBLIN_ATK) : GOBLIN_ATK;
        int wHp  = difficulty != null ? difficulty.scaleHp(WARRIOR_HP)  : WARRIOR_HP;
        int wAtk = difficulty != null ? difficulty.scaleAtk(WARRIOR_ATK): WARRIOR_ATK;

        return new Monster[]{
            new SimpleMonster("Goblin Scout", gHp,gAtk),
            new BerserkerMonster("Goblin Warrior", wHp, wAtk, rage)
        };
    }

    @Override
    public Item[] getRewards() {
        if (difficulty == Difficulty.EASY) {
            return new Item[]{ new HealthPotion(), new HealthPotion(), new Shield() };
        } else if (difficulty == Difficulty.HARD) {
            return new Item[]{ new HealthPotion() };
        } else {
            return new Item[]{ new HealthPotion(), new Shield() };
        }
    }
}
