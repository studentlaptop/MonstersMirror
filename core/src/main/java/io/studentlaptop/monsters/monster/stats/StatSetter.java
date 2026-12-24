package io.studentlaptop.monsters.monster.stats;

import static io.studentlaptop.monsters.monster.stats.BattleStats.MaxHealth.MAX_HEALTH;
import static io.studentlaptop.monsters.monster.stats.Stat.*;

public class StatSetter {
    private AbstractStats stats;
    private final BattleStats battleStats;
    private final EffortValues EVs;
    private final IndividualValues IVs;

    StatSetter(StatData statData) {
        battleStats = statData.battleStats();
        EVs = statData.EVs();
        IVs = statData.IVs();
    }

    void statsToSet(StatType statType) {
        switch (statType) {
            case BATTLE_STATS -> stats = battleStats;
            case EV -> stats = EVs;
            case IV -> stats = IVs;
            default -> throw new IllegalArgumentException("Unknown StatType " + statType);
        }
    }

    void statsToSet(StatType statType, int value) {
        statsToSet(statType);
        setAll(value);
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
        if (stats instanceof BattleStats bStats) {
            bStats.set(MAX_HEALTH, health);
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
