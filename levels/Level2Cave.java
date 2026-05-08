package game.levels;

import game.Difficulty;
import game.entities.*;
import game.items.*;

public class Level2Cave extends Level {

    private static final int ORC_HP   = 60, ORC_ATK   = 12;
    private static final int GOLEM_HP = 80, GOLEM_ATK =  8, GOLEM_DEF = 8;
    private static final int WOLF_HP  = 50, WOLF_ATK  = 10;

    @Override
    public String getTitle()      { return "Level 2: Abandoned Cave"; }

    @Override
    public String getLevelEmoji() { return "🏔️"; }

    @Override
    public String getIntro() {
        String extra = "";
        if (difficulty != null) {
            if      (difficulty == Difficulty.EASY) extra = "\n TIP: Shields will help a lot here!";
            else if (difficulty == Difficulty.HARD) extra = "\n  WARNING: The Golem has massive defense — use your best weapon!";
        }
        return """
                You descend into a cold, dark cave.
                Strange echoes bounce off the walls.
                Three pairs of eyes glow in the darkness...

                  WARNING: Tougher enemies ahead!
                  Objective: Defeat 3 monsters
                  Reward: Better items + Level up!""" + extra;
    }

    @Override
    public Monster[] getMonsters() {
        double rage = difficulty != null ? difficulty.getBerserkerRageThreshold() : 0.50;

        int oHp  = scale(ORC_HP,  true);
        int oAtk = scale(ORC_ATK, false);
        int gHp  = scale(GOLEM_HP, true);
        int gAtk = scale(GOLEM_ATK, false);
        int gDef = difficulty != null ? difficulty.scaleDef(GOLEM_DEF) : GOLEM_DEF;
        int wHp  = scale(WOLF_HP, true);
        int wAtk = scale(WOLF_ATK, false);

        return new Monster[]{
            new AggressiveMonster("Orc Brute",  oHp, oAtk),
            new DefensiveMonster("Stone Golem", gHp, gAtk),
            new BerserkerMonster("Cave Wolf",   wHp, wAtk, rage)
        };
    }

    @Override
    public Item[] getRewards() {
        if (difficulty == Difficulty.EASY) {            return new Item[]{
                new HealthPotion("Greater Potion", 50),
                new Shield("Iron Shield", 10, 15),
                new DamageBooster(),
                new HealthPotion()
            };
        } else if (difficulty == Difficulty.HARD) {
            return new Item[]{ new HealthPotion("Greater Potion", 50) };
        } else {
            return new Item[]{
                new HealthPotion("Greater Potion", 50),
                new Shield("Iron Shield", 10, 15),
                new DamageBooster()
            };
        }
    }

    @Override
    public int getBaseXpPerMonster() { return 50; }

    private int scale(int base, boolean isHp) {
        if (difficulty == null) return base;
        return isHp ? difficulty.scaleHp(base) : difficulty.scaleAtk(base);
    }
}
