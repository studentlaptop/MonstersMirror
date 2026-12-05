package io.studentlaptop.monsters.monster.stats;

import io.studentlaptop.monsters.monster.Monster;

import static io.studentlaptop.monsters.monster.stats.BattleStats.MaxHealth.MAX_HEALTH;
import static io.studentlaptop.monsters.monster.stats.Stat.*;

public class BattleStats extends AbstractStats {
    private static final int STAT_MAX = 999;
    private final MaxHealth maxHealth;

    public enum MaxHealth {
        MAX_HEALTH(0);

        int statValue;
        MaxHealth(int statValue) {
            this.statValue = statValue;
        }
    }

    BattleStats(Monster monster) {
        super();
        stats.put(HEALTH, monster.getSpecies().getBaseStat(HEALTH));
        stats.put(ATTACK, monster.getSpecies().getBaseStat(ATTACK));
        stats.put(DEFENSE, monster.getSpecies().getBaseStat(DEFENSE));
        stats.put(SPEED, monster.getSpecies().getBaseStat(SPEED));
        stats.put(SPECIAL_ATTACK, monster.getSpecies().getBaseStat(SPECIAL_ATTACK));
        stats.put(SPECIAL_DEFENSE, monster.getSpecies().getBaseStat(SPECIAL_DEFENSE));

        maxHealth = MAX_HEALTH;
        maxHealth.statValue = this.get(HEALTH);
    }

    @Override
    public void set(Stat stat, int value) {
        if (value < 0) {
            stats.put(stat, 0);
            return;
        }

        if (stat == HEALTH) {
            stats.put(stat, Math.min(value, maxHealth.statValue));
        } else {
            stats.put(stat, Math.min(value, STAT_MAX));
        }
    }

    public int get(MaxHealth maxHealth) {
        return maxHealth.statValue;
    }

    public void set(MaxHealth maxHealth, int value) {
        if (value < 0) {
            maxHealth.statValue = 0;
        } else {
            maxHealth.statValue = Math.min(value, STAT_MAX);
        }
    }
}
