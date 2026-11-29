package io.studentlaptop.monsters.monster.stats;

import io.studentlaptop.monsters.monster.Monster;

import java.util.EnumMap;

import static io.studentlaptop.monsters.monster.stats.BattleStats.*;
import static io.studentlaptop.monsters.monster.stats.BattleStats.DEFENSE;
import static io.studentlaptop.monsters.monster.stats.BattleStats.SPECIAL_ATTACK;
import static io.studentlaptop.monsters.monster.stats.BattleStats.SPECIAL_DEFENSE;
import static io.studentlaptop.monsters.monster.stats.BattleStats.SPEED;

public class Stats {
    private final EnumMap<BattleStats, Integer> stats = new EnumMap<>(BattleStats.class);
    private final Stats maxStats;
    /*private final Stats statEVs;
    private final Stats statsIVs;*/

    public Stats(Monster monster) {
        stats.put(HEALTH, monster.getSpecies().getBaseHealth());
        stats.put(ATTACK, monster.getSpecies().getBaseAttack());
        stats.put(DEFENSE, monster.getSpecies().getBaseDefense());
        stats.put(SPEED, monster.getSpecies().getBaseSpeed());
        stats.put(SPECIAL_ATTACK, monster.getSpecies().getBaseSpecialAttack());
        stats.put(SPECIAL_DEFENSE, monster.getSpecies().getBaseSpecialDefense());

        maxStats = this;
    }

    public Stats getMaxStats() {
        return maxStats;
    }

    /*public Stats getStatEVs() {
        return statEVs;
    }

    public Stats getStatsIVs() {
        return statsIVs;
    }*/

    public int getHealth() {
        return stats.get(HEALTH);
    }

    public void setHealth(int health) {
        if (health < 0) {
            stats.put(HEALTH, 0);
            return;
        }

        if (health > stats.get(HEALTH)) { // TODO: change 'this.health' to the monster's max health
        }

        stats.put(HEALTH, health);
    }

    public int getAttack() {
        return stats.get(ATTACK);
    }

    public void setAttack(int attack) {
        stats.put(ATTACK, attack);
    }

    public int getDefense() {
        return stats.get(DEFENSE);
    }

    public void setDefense(int defense) {
        stats.put(DEFENSE, defense);
    }

    public int getSpecialAttack() {
        return stats.get(SPECIAL_ATTACK);
    }

    public void setSpecialAttack(int specialAttack) {
        stats.put(SPECIAL_ATTACK, specialAttack);
    }

    public int getSpecialDefense() {
        return stats.get(SPECIAL_DEFENSE);
    }

    public void setSpecialDefense(int specialDefense) {
        stats.put(SPECIAL_DEFENSE, specialDefense);
    }

    public int getSpeed() {
        return stats.get(SPEED);
    }

    public void setSpeed(int speed) {
        stats.put(SPEED, speed);
    }
}
