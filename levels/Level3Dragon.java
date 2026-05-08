package game.levels;

import game.Difficulty;
import game.entities.DragonBoss;
import game.entities.Monster;
import game.items.Item;

public class Level3Dragon extends Level {

    @Override
    public String getTitle()      { return "Level 3: Dragon's Lair"; }

    @Override
    public String getLevelEmoji() { return "🐉"; }

    @Override
    public String getIntro() {
        String warning = "";
        if (difficulty != null) {
            if      (difficulty == Difficulty.EASY) warning = "\n TIP: The Dragon still flies — wait for it to land!";
            else if (difficulty == Difficulty.HARD) warning = "\n HARD MODE: The Dragon has extra HP and attacks harder. Good luck.";
        }
        return """
                You enter a massive cavern filled with treasure.
                In the center, sleeping on a pile of gold...
                The ANCIENT DRAGON opens its eyes and ROARS!

                  FINAL BOSS: Ancient Dragon
                  This is it. Victory or death!""" + warning;
    }

    @Override
    public Monster[] getMonsters() {
        int baseHp  = 150;
        int baseAtk = 20;
        int hp  = difficulty != null ? difficulty.scaleHp(baseHp)   : baseHp;
        int atk = difficulty != null ? difficulty.scaleAtk(baseAtk) : baseAtk;

        return new Monster[]{ new DragonBoss(hp, atk) };
    }

    @Override
    public Item[] getRewards() {
        return new Item[0];
    }

    @Override
    public boolean healsPlayerOnCompletion() {
        return false;
    }

    @Override
    public int getBaseXpPerMonster() { return 100; }
}
