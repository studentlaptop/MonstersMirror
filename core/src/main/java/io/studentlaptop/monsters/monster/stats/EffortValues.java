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
        stats.put(stat, Math.clamp(value, 0, EV_MAX));
    }
}
