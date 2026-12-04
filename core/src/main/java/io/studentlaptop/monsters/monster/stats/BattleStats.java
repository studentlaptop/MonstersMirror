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
        stats.put(HEALTH, monster.getSpecies().getBaseHealth());
        stats.put(ATTACK, monster.getSpecies().getBaseAttack());
        stats.put(DEFENSE, monster.getSpecies().getBaseDefense());
        stats.put(SPEED, monster.getSpecies().getBaseSpeed());
        stats.put(SPECIAL_ATTACK, monster.getSpecies().getBaseSpecialAttack());
        stats.put(SPECIAL_DEFENSE, monster.getSpecies().getBaseSpecialDefense());

        maxHealth = this.getHealth();
    }

    @Override
    public void setHealth(int health) {
        if (health < 0) {
            stats.put(HEALTH, 0);
        } else {
            stats.put(HEALTH, Math.min(health, maxHealth));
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

    @Override
    public void setAttack(int attack) {
        if (attack < 0) {
            stats.put(ATTACK, 0);
        } else {
            stats.put(ATTACK, Math.min(attack, STAT_MAX));
        }
    }

    @Override
    public void setDefense(int defense) {
        if (defense < 0) {
            stats.put(DEFENSE, 0);
        } else {
            stats.put(DEFENSE, Math.min(defense, STAT_MAX));
        }
    }

    @Override
    public void setSpecialAttack(int specialAttack) {
        if (specialAttack < 0) {
            stats.put(SPECIAL_ATTACK, 0);
        } else {
            stats.put(SPECIAL_ATTACK, Math.min(specialAttack, STAT_MAX));
        }
    }

    @Override
    public void setSpecialDefense(int specialDefense) {
        if (specialDefense < 0) {
            stats.put(SPECIAL_DEFENSE, 0);
        } else {
            stats.put(SPECIAL_DEFENSE, Math.min(specialDefense, STAT_MAX));
        }
    }

    @Override
    public void setSpeed(int speed) {
        if (speed < 0) {
            stats.put(SPEED, 0);
        } else {
            stats.put(SPEED, Math.min(speed, STAT_MAX));
        }
    }
}
