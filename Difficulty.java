package game;


public class Difficulty {


    private final String  label;
    private final String  icon;
    private final double  monsterHpMultiplier;
    private final double  monsterAtkMultiplier;
    private final double  monsterDefMultiplier;
    private final double  xpMultiplier;
    private final boolean healBetweenLevels;
    private final int     startingPotions;
    private final double  berserkerRageThreshold;



    private Difficulty(String label, String icon,
                       double hp,  double atk, double def,
                       double xp,  boolean heal,
                       int potions, double rage) {
        this.label                  = label;
        this.icon                   = icon;
        this.monsterHpMultiplier    = hp;
        this.monsterAtkMultiplier   = atk;
        this.monsterDefMultiplier   = def;
        this.xpMultiplier           = xp;
        this.healBetweenLevels      = heal;
        this.startingPotions        = potions;
        this.berserkerRageThreshold = rage;
    }

    public static final Difficulty EASY = new Difficulty(
            "Easy",   "🟢",
            0.70,
            0.70,
            0.70,
            1.50,
            true,
            3,
            0.30
    );

    public static final Difficulty MEDIUM = new Difficulty(
            "Medium", "🟡",
            1.00,
            1.00,
            1.00,
            1.00,
            true,
            3,
            0.50
    );

    public static final Difficulty HARD = new Difficulty(
            "Hard",  "🔴",
            1.40,
            1.35,
            1.20,
            0.75,
            true,
            2,
            0.65
    );



    public String  getLabel()                   { return label;                  }
    public String  getIcon()                    { return icon;                   }
    public double  getMonsterHpMultiplier()     { return monsterHpMultiplier;    }
    public double  getMonsterAtkMultiplier()    { return monsterAtkMultiplier;   }
    public double  getMonsterDefMultiplier()    { return monsterDefMultiplier;   }
    public double  getXpMultiplier()            { return xpMultiplier;           }
    public boolean healsPlayerBetweenLevels()   { return healBetweenLevels;      }
    public int     getStartingPotions()         { return startingPotions;        }
    public double  getBerserkerRageThreshold()  { return berserkerRageThreshold; }


    public int scaleHp(int baseHp) {
        return Math.max(1, (int) Math.round(baseHp * monsterHpMultiplier));
    }

    public int scaleAtk(int baseAtk) {
        return Math.max(1, (int) Math.round(baseAtk * monsterAtkMultiplier));
    }

    public int scaleDef(int baseDef) {
        return Math.max(0, (int) Math.round(baseDef * monsterDefMultiplier));
    }

    public int scaleXp(int baseXp) {
        return Math.max(1, (int) Math.round(baseXp * xpMultiplier));
    }

    @Override
    public String toString() {
        return icon + "  " + label;
    }
}
