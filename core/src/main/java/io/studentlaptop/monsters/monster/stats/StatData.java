package io.studentlaptop.monsters.monster.stats;

import io.studentlaptop.monsters.monster.Monster;

public class StatData {
    private final BattleStats battleStats;
    private final EffortValues EVs;
    private final IndividualValues IVs;

    public StatData(Monster monster) {
        battleStats = new BattleStats(monster);
        EVs = new EffortValues();
        IVs = new IndividualValues();
    }

    public BattleStats getBattleStats() {
        return battleStats;
    }

    public EffortValues getEVs() {
        return EVs;
    }

    public IndividualValues getIVs() {
        return IVs;
    }
}
