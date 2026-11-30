package io.studentlaptop.monsters.monster.stats;

import java.util.EnumMap;
import java.util.random.RandomGenerator;

import static io.studentlaptop.monsters.monster.stats.StatParameter.*;

public class StatUtils {
    static EnumMap<StatParameter, Integer> createIVs() {
        EnumMap<StatParameter, Integer> randomIVs = new EnumMap<>(StatParameter.class);
        RandomGenerator rng = RandomGenerator.of("L64X128MixRandom");

        for (StatParameter iv : values) {
            randomIVs.put(iv, rng.nextInt(0, IndividualValues.IV_MAX));
        }

        return randomIVs;
    }
}
