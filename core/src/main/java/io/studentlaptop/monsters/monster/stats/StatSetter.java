package io.studentlaptop.monsters.monster.stats;

import static io.studentlaptop.monsters.monster.stats.BattleStats.MaxHealth.MAX_HEALTH;
import static io.studentlaptop.monsters.monster.stats.Stat.*;

public class StatSetter {
    private final StatData statData;
    private AbstractStats stats;

    StatSetter(StatData statData) {
        this.statData = statData;
    }

    public StatSetter battleStats() {
        stats = statData.battleStats();
        return this;
    }

    public StatSetter EVs() {
        stats = statData.EVs();
        return this;
    }

    public StatSetter IVs() {
        stats = statData.IVs();
        return this;
    }

    public StatSetter battleStats(int value) {
        stats = statData.battleStats();
        setAll(value);
        return this;
    }

    public StatSetter EVs(int value) {
        stats = statData.EVs();
        setAll(value);
        return this;
    }

    public StatSetter IVs(int value) {
        stats = statData.IVs();
        setAll(value);
        return this;
    }

    private void setAll(int value) {
        health(value);
        attack(value);
        defense(value);
        specialAttack(value);
        specialDefense(value);
        speed(value);
    }

    public StatSetter health(int health) {
        if (stats instanceof BattleStats battleStats) {
            battleStats.set(MAX_HEALTH, health);
        }
        stats.set(HEALTH, health);
        return this;
    }

    public StatSetter attack(int attack) {
        stats.set(ATTACK, attack);
        return this;
    }

    public StatSetter defense(int defense) {
        stats.set(DEFENSE, defense);
        return this;
    }

    public StatSetter specialAttack(int specialAttack) {
        stats.set(SPECIAL_ATTACK, specialAttack);
        return this;
    }

    public StatSetter specialDefense(int specialDefense) {
        stats.set(SPECIAL_DEFENSE, specialDefense);
        return this;
    }

    public StatSetter speed(int speed) {
        stats.set(SPEED, speed);
        return this;
    }
}
