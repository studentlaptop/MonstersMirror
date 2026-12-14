package io.studentlaptop.monsters.monster.stats;

import static io.studentlaptop.monsters.monster.stats.Stat.*;

public class IndividualValues extends AbstractStats {
    static final int IV_MAX = 31;

    IndividualValues() {
        super(StatUtils.createRandomIVs());
    }

    @Override
    public void set(Stat stat, int value) {
        stats.put(stat, Math.clamp(value, 0, IV_MAX));
    }
}
