package io.studentlaptop.monsters.monster.stats;

import io.studentlaptop.monsters.monster.Monster;

import static io.studentlaptop.monsters.monster.stats.Stat.*;
import static io.studentlaptop.monsters.monster.stats.Stat.SPECIAL_ATTACK;
import static io.studentlaptop.monsters.monster.stats.Stat.SPECIAL_DEFENSE;
import static io.studentlaptop.monsters.monster.stats.Stat.SPEED;

public class BattleStats extends AbstractStats {
    private static final int STAT_MAX = 999;
    private int maxHealth;

    BattleStats(Monster monster) {
        super();
        stats.put(HEALTH, monster.getSpecies().getBaseStat(HEALTH));
        stats.put(ATTACK, monster.getSpecies().getBaseStat(ATTACK));
        stats.put(DEFENSE, monster.getSpecies().getBaseStat(DEFENSE));
        stats.put(SPEED, monster.getSpecies().getBaseStat(SPEED));
        stats.put(SPECIAL_ATTACK, monster.getSpecies().getBaseStat(SPECIAL_ATTACK));
        stats.put(SPECIAL_DEFENSE, monster.getSpecies().getBaseStat(SPECIAL_DEFENSE));

        maxHealth = this.get(HEALTH);
    }

    @Override
    public void set(Stat stat, int value) {
        if (value < 0) {
            stats.put(stat, 0);
        } else {
            stats.put(stat, Math.min(value, STAT_MAX));
        }
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void setMaxHealth(int maxHealth) {
        if (maxHealth < 0) {
            this.maxHealth = 0;
        } else {
            this.maxHealth = Math.min(maxHealth, STAT_MAX);
        }
    }
}
