package io.studentlaptop.monsters.monster;

import io.studentlaptop.monsters.monster.stats.Stat;

public class MonsterUtils {
    private static int healthEquation(Monster monster) {
        int base = monster.getSpecies().getBaseHealth();
        int level = monster.getLevel();
        int EV = monster.getStats().EVs().getHealth();
        int IV = monster.getStats().IVs().getHealth();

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
        int base;
        int level = monster.getLevel();
        int EV;
        int IV;
        int nature = 1; // TODO: implement natures
        switch (stat) {
            case HEALTH -> {
                return healthEquation(monster);
            }
            case ATTACK -> {
                base = monster.getSpecies().getBaseAttack();
                EV = monster.getStats().EVs().getAttack();
                IV = monster.getStats().IVs().getAttack();
                return statEquation(base, level, EV, IV, nature);
            }
            case DEFENSE -> {
                base = monster.getSpecies().getBaseDefense();
                EV = monster.getStats().EVs().getDefense();
                IV = monster.getStats().IVs().getDefense();
                return statEquation(base, level, EV, IV, nature);
            }
            case SPECIAL_ATTACK -> {
                base = monster.getSpecies().getBaseSpecialAttack();
                EV = monster.getStats().EVs().getSpecialAttack();
                IV = monster.getStats().IVs().getSpecialAttack();
                return statEquation(base, level, EV, IV, nature);
            }
            case SPECIAL_DEFENSE -> {
                base = monster.getSpecies().getBaseSpecialDefense();
                EV = monster.getStats().EVs().getSpecialDefense();
                IV = monster.getStats().IVs().getSpecialDefense();
                return statEquation(base, level, EV, IV, nature);
            }
            case SPEED -> {
                base = monster.getSpecies().getBaseSpeed();
                EV = monster.getStats().EVs().getSpeed();
                IV = monster.getStats().IVs().getSpeed();
                return statEquation(base, level, EV, IV, nature);
            }
            default -> {
                throw new IllegalArgumentException("Unknown stat equation");
            }
        }
    }

    static void setCalculatedStats(Monster monster) {
        monster.getStats().setter().battleStats()
            .health(statCalculator(monster, Stat.HEALTH))
            .attack(statCalculator(monster, Stat.ATTACK))
            .defense(statCalculator(monster, Stat.DEFENSE))
            .specialAttack(statCalculator(monster, Stat.SPECIAL_ATTACK))
            .specialDefense(statCalculator(monster, Stat.SPECIAL_DEFENSE))
            .speed(statCalculator(monster, Stat.SPEED));
    }
}
