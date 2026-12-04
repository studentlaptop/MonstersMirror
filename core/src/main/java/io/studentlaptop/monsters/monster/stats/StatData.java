package io.studentlaptop.monsters.monster.stats;

import io.studentlaptop.monsters.monster.Monster;

public class StatData {
    private final BattleStats battleStats;
    private final EffortValues EVs;
    private final IndividualValues IVs;
    private final StatSetter setter;

    public StatData(Monster monster) {
        battleStats = new BattleStats(monster);
        EVs = new EffortValues();
        IVs = new IndividualValues();
        setter = new StatSetter(this);
    }

    public BattleStats battleStats() {
        return battleStats;
    }

    public EffortValues EVs() {
        return EVs;
    }

    public IndividualValues IVs() {
        return IVs;
    }

    public StatSetter setter() {
        return setter;
    }
}
