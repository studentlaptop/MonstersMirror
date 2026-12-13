package io.studentlaptop.monsters.monster;

import io.studentlaptop.monsters.monster.stats.Stat;

import static io.studentlaptop.monsters.monster.stats.BattleStats.MaxHealth.MAX_HEALTH;
import static io.studentlaptop.monsters.monster.stats.Stat.HEALTH;

public class MonsterUtils {
    private static int statCalculator(Stat stat, Monster monster) {
        int baseStat = monster.getSpecies().getBaseStat(stat);
        int level = monster.getLevel();
        int EV = monster.getStats().EVs().get(stat);
        int IV = monster.getStats().IVs().get(stat);
        int nature = 1; // TODO: implement natures

        int baseStatFactor = baseStat * 2;
        int evFactor = EV / 4;
        int numerator = (baseStatFactor + IV + evFactor) * level;
        int fraction = numerator / 100;

        if (stat == HEALTH) {
            return fraction + level + 10;
        }

        return (fraction + 5) * nature;
    }

    static void setCalculatedStats(Monster monster) {
        for (Stat stat : Stat.values) {
            if (stat == HEALTH) {
                monster.getStats().battleStats().set(MAX_HEALTH, statCalculator(stat, monster));
            }
            monster.getStats().battleStats().set(stat, statCalculator(stat, monster));
        }
    }
}
