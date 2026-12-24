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
        //setter = new StatSetter(this); // TODO: fix stackOverflow from initializing StatSetter
        setter = null;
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

    /**
     * Returns the StatSetter to allow its methods to be chained.
     * The given StatType corresponds to StatData fields.
     * @param statType Stats to be set
     * @return StatSetter to chain setter methods
     */
    public StatSetter setter(StatType statType) {
        setter.statsToSet(statType);
        return setter;
    }

    /**
     * Sets all values of a StatData field to {@code value}.
     * The given StatType corresponds to StatData fields.
     * @param statType Stats to be set
     * @param value The value of each {@linkplain Stat} in a StatData field.
     */
    public void setter(StatType statType, int value) {
        setter.statsToSet(statType, value);
    }
}
