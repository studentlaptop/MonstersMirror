package io.studentlaptop.monsters.monster.stats;

import io.studentlaptop.monsters.monster.Monster;

import java.util.EnumMap;

import static io.studentlaptop.monsters.monster.stats.StatParameter.*;
import static io.studentlaptop.monsters.monster.stats.StatParameter.DEFENSE;
import static io.studentlaptop.monsters.monster.stats.StatParameter.SPECIAL_ATTACK;
import static io.studentlaptop.monsters.monster.stats.StatParameter.SPECIAL_DEFENSE;
import static io.studentlaptop.monsters.monster.stats.StatParameter.SPEED;

public class Stats {
    private final BattleStats battleStats;
    private final EffortValues EVs;
    private final IndividualValues IVs;

    public Stats(Monster monster) {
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
