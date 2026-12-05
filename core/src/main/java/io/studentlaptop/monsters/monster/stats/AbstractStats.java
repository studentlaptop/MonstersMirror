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

    public int get(Stat stat) {
        return stats.get(stat);
    }

    protected void clone(AbstractStats abstractStats) {
        stats.putAll(abstractStats.stats);
    }

    public abstract void set(Stat stat, int value);
}
