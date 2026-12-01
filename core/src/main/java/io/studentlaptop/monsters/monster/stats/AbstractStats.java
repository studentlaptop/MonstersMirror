package io.studentlaptop.monsters.monster.stats;

import java.util.EnumMap;

import static io.studentlaptop.monsters.monster.stats.Stat.*;

public abstract class AbstractStats {
    protected final EnumMap<Stat, Integer> stats;

    protected AbstractStats() {
        this.stats = new EnumMap<>(Stat.class);
    }

    protected AbstractStats(EnumMap<Stat, Integer> stats) {
        this.stats = stats;
    }

    public int getHealth() {
        return stats.get(HEALTH);
    }

    public int getAttack() {
        return stats.get(ATTACK);
    }

    public int getDefense() {
        return stats.get(DEFENSE);
    }

    public int getSpecialAttack() {
        return stats.get(SPECIAL_ATTACK);
    }

    public int getSpecialDefense() {
        return stats.get(SPECIAL_DEFENSE);
    }

    public int getSpeed() {
        return stats.get(SPEED);
    }

    protected void clone(AbstractStats abstractStats) {
        stats.putAll(abstractStats.stats);
    }

    public abstract void setHealth(int health);

    public abstract void setAttack(int attack);

    public abstract void setDefense(int defense);

    public abstract void setSpecialAttack(int specialAttack);

    public abstract void setSpecialDefense(int specialDefense);

    public abstract void setSpeed(int speed);
}
