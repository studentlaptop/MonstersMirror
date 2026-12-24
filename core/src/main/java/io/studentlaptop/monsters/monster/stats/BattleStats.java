package io.studentlaptop.monsters.monster.stats;

import io.studentlaptop.monsters.monster.Monster;

import static io.studentlaptop.monsters.monster.stats.BattleStats.MaxHealth.MAX_HEALTH;
import static io.studentlaptop.monsters.monster.stats.Stat.*;

public class BattleStats extends AbstractStats {
    private static final int STAT_MAX = 999;
    private int maxHealth;

    public enum MaxHealth {
        MAX_HEALTH
    }

    BattleStats(Monster monster) {
        super();

        for (Stat stat : Stat.values) {
            stats.put(stat, monster.getSpecies().getBaseStat(stat));
        }

        this.maxHealth = this.get(HEALTH);
    }

    @Override
    public void set(Stat stat, int value) {
        if (stat == HEALTH) {
            stats.put(stat, Math.clamp(value, 0, this.maxHealth));
        } else {
            stats.put(stat, Math.clamp(value, 0, STAT_MAX));
        }
    }

    public int get(MaxHealth maxHealthEnum) {
        return this.maxHealth;
    }

    public void set(MaxHealth maxHealthEnum, int value) {
        this.maxHealth = Math.clamp(value, 0, STAT_MAX);
    }
}
