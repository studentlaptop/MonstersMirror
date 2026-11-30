package io.studentlaptop.monsters.monster.stats;

import io.studentlaptop.monsters.monster.Monster;

import java.util.EnumMap;

import static io.studentlaptop.monsters.monster.stats.StatParameter.*;
import static io.studentlaptop.monsters.monster.stats.StatParameter.SPECIAL_ATTACK;
import static io.studentlaptop.monsters.monster.stats.StatParameter.SPECIAL_DEFENSE;
import static io.studentlaptop.monsters.monster.stats.StatParameter.SPEED;

public class BattleStats implements Stat {
    public static final int STAT_MAX = 999;
    private final EnumMap<StatParameter, Integer> stats = new EnumMap<>(StatParameter.class);
    private final BattleStats maxStats;

    BattleStats(Monster monster) {
        stats.put(HEALTH, monster.getSpecies().getBaseHealth());
        stats.put(ATTACK, monster.getSpecies().getBaseAttack());
        stats.put(DEFENSE, monster.getSpecies().getBaseDefense());
        stats.put(SPEED, monster.getSpecies().getBaseSpeed());
        stats.put(SPECIAL_ATTACK, monster.getSpecies().getBaseSpecialAttack());
        stats.put(SPECIAL_DEFENSE, monster.getSpecies().getBaseSpecialDefense());

        maxStats = this;
    }

    public Stat getMaxStats() {
        return maxStats;
    }

    @Override
    public int getHealth() {
        return stats.get(HEALTH);
    }

    @Override
    public void setHealth(int health) {
        if (health < 0) {
            stats.put(HEALTH, 0);
        } else {
            stats.put(HEALTH, Math.min(health, maxStats.getHealth()));
        }
    }

    @Override
    public int getAttack() {
        return stats.get(ATTACK);
    }

    @Override
    public void setAttack(int attack) {
        stats.put(ATTACK, Math.min(attack, STAT_MAX));
    }

    @Override
    public int getDefense() {
        return stats.get(DEFENSE);
    }

    @Override
    public void setDefense(int defense) {
        stats.put(DEFENSE, Math.min(defense, STAT_MAX));
    }

    @Override
    public int getSpecialAttack() {
        return stats.get(SPECIAL_ATTACK);
    }

    @Override
    public void setSpecialAttack(int specialAttack) {
        stats.put(SPECIAL_ATTACK, Math.min(specialAttack, STAT_MAX));
    }

    @Override
    public int getSpecialDefense() {
        return stats.get(SPECIAL_DEFENSE);
    }

    @Override
    public void setSpecialDefense(int specialDefense) {
        stats.put(SPECIAL_DEFENSE, Math.min(specialDefense, STAT_MAX));
    }

    @Override
    public int getSpeed() {
        return stats.get(SPEED);
    }

    @Override
    public void setSpeed(int speed) {
        stats.put(SPEED, Math.min(speed, STAT_MAX));
    }
}
