package io.studentlaptop.monsters.monster;

import io.studentlaptop.monsters.monster.stats.Stat;

import static io.studentlaptop.monsters.monster.stats.Stat.*;

public class MonsterUtils {
    private static int healthEquation(Monster monster) {
        int base = monster.getSpecies().getBaseStat(HEALTH);
        int level = monster.getLevel();
        int EV = monster.getStats().EVs().get(HEALTH);
        int IV = monster.getStats().IVs().get(HEALTH);

        int baseHealthFactor = base * 2;
        int evFactor = EV / 4;
        int numerator = (baseHealthFactor + IV + evFactor) * level;
        int fraction = numerator / 100;

        return fraction + level + 10;
    }

    private static int statEquation(int base, int level, int EV, int IV, int nature) {
        int baseStatFactor = base * 2;
        int evFactor = EV / 4;
        int numerator = (baseStatFactor + IV + evFactor) * level;
        int fraction = numerator / 100;

        return (fraction + 5) * nature;
    }

    private static int statCalculator(Monster monster, Stat stat) {
        if (stat == HEALTH) {
            return healthEquation(monster);
        }

        int base = monster.getSpecies().getBaseStat(stat);
        int level = monster.getLevel();
        int EV = monster.getStats().EVs().get(stat);
        int IV = monster.getStats().IVs().get(stat);
        int nature = 1; // TODO: implement natures

        return statEquation(base, level, EV, IV, nature);
    }

    static void setCalculatedStats(Monster monster) {
        monster.getStats().setter().battleStats()
            .health(statCalculator(monster, HEALTH))
            .attack(statCalculator(monster, ATTACK))
            .defense(statCalculator(monster, DEFENSE))
            .specialAttack(statCalculator(monster, SPECIAL_ATTACK))
            .specialDefense(statCalculator(monster, SPECIAL_DEFENSE))
            .speed(statCalculator(monster, SPEED));
    }
}
