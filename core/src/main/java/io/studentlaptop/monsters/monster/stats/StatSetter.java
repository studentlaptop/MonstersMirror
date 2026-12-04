package io.studentlaptop.monsters.monster.stats;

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
            battleStats.setMaxHealth(health);
        }
        stats.setHealth(health);
        return this;
    }

    public StatSetter attack(int attack) {
        stats.setAttack(attack);
        return this;
    }

    public StatSetter defense(int defense) {
        stats.setDefense(defense);
        return this;
    }

    public StatSetter specialAttack(int specialAttack) {
        stats.setSpecialAttack(specialAttack);
        return this;
    }

    public StatSetter specialDefense(int specialDefense) {
        stats.setSpecialDefense(specialDefense);
        return this;
    }

    public StatSetter speed(int speed) {
        stats.setSpeed(speed);
        return this;
    }
}
