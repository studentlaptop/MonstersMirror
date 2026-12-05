package io.studentlaptop.monsters.monster;

import io.studentlaptop.monsters.monster.stats.Stat;

import static io.studentlaptop.monsters.monster.stats.BattleStats.MaxHealth.MAX_HEALTH;
import static io.studentlaptop.monsters.monster.stats.Stat.HEALTH;

public class MonsterUtils {
    private static int healthEquation(Monster monster) {
        int baseHealth = monster.getSpecies().getBaseStat(HEALTH);
        int level = monster.getLevel();
        int EV = monster.getStats().EVs().get(HEALTH);
        int IV = monster.getStats().IVs().get(HEALTH);

        int baseHealthFactor = baseHealth * 2;
        int evFactor = EV / 4;
        int numerator = (baseHealthFactor + IV + evFactor) * level;
        int fraction = numerator / 100;

        return fraction + level + 10;
    }

    private static int statEquation(int baseStat, int level, int EV, int IV, int nature) {
        int baseStatFactor = baseStat * 2;
        int evFactor = EV / 4;
        int numerator = (baseStatFactor + IV + evFactor) * level;
        int fraction = numerator / 100;

        return (fraction + 5) * nature;
    }

    private static int statCalculator(Monster monster, Stat stat) {
        if (stat == HEALTH) {
            return healthEquation(monster);
        }

        int baseStat = monster.getSpecies().getBaseStat(stat);
        int level = monster.getLevel();
        int EV = monster.getStats().EVs().get(stat);
        int IV = monster.getStats().IVs().get(stat);
        int nature = 1; // TODO: implement natures

        return statEquation(baseStat, level, EV, IV, nature);
    }

    static void setCalculatedStats(Monster monster) {
        for (Stat stat : Stat.values) {
            if (stat == HEALTH) {
                monster.getStats().battleStats().set(MAX_HEALTH, healthEquation(monster));
            }
            monster.getStats().battleStats().set(stat, statCalculator(monster, stat));
        }
    }
}
