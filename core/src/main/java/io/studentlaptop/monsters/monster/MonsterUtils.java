package io.studentlaptop.monsters.monster;

import io.studentlaptop.monsters.monster.stats.Stat;

import static io.studentlaptop.monsters.monster.stats.BattleStats.MaxHealth.MAX_HEALTH;
import static io.studentlaptop.monsters.monster.stats.Stat.HEALTH;

public class MonsterUtils {
    private static int statCalculator(Stat stat, int baseStat, int level, int EV, int IV, int nature) {
        int baseStatFactor = baseStat * 2;
        int evFactor = EV / 4;
        int numerator = (baseStatFactor + IV + evFactor) * level;
        int fraction = numerator / 100;

        if (stat == HEALTH) {
            return fraction + level + 10;
        }

        return (fraction + 5) * nature;
    }

    private static int calculatedStat(Monster monster, Stat stat) {
        int baseStat = monster.getSpecies().getBaseStat(stat);
        int level = monster.getLevel();
        int EV = monster.getStats().EVs().get(stat);
        int IV = monster.getStats().IVs().get(stat);

        int nature = 1; // TODO: implement natures

        return statCalculator(stat, baseStat, level, EV, IV, nature);
    }

    static void setCalculatedStats(Monster monster) {
        for (Stat stat : Stat.values) {
            if (stat == HEALTH) {
                monster.getStats().battleStats().set(MAX_HEALTH, calculatedStat(monster, stat));
            }
            monster.getStats().battleStats().set(stat, calculatedStat(monster, stat));
        }
    }
}
