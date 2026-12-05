package io.studentlaptop.monsters.monster.stats;

import static io.studentlaptop.monsters.monster.stats.Stat.*;

public class EffortValues extends AbstractStats {
    private static final int EV_MAX = 252;

    EffortValues() {
        super();

        for (Stat stat : Stat.values) {
            stats.put(stat, 0);
        }
    }

    @Override
    public void set(Stat stat, int value) {
        if (value < 0) {
            stats.put(stat, 0);
        } else {
            stats.put(stat, Math.min(value, EV_MAX));
        }
    }
}
