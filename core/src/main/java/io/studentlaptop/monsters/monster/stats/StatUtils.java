package io.studentlaptop.monsters.monster.stats;

import java.util.EnumMap;
import java.util.random.RandomGenerator;

import static io.studentlaptop.monsters.monster.stats.IndividualValues.IV_MAX;
import static io.studentlaptop.monsters.monster.stats.Stat.*;

public class StatUtils {
    static EnumMap<Stat, Integer> createRandomIVs() {
        EnumMap<Stat, Integer> randomIVs = new EnumMap<>(Stat.class);
        RandomGenerator rng = RandomGenerator.of("L64X128MixRandom");

        for (Stat stat : values) {
            randomIVs.put(stat, rng.nextInt(0, IV_MAX));
        }

        return randomIVs;
    }
}
