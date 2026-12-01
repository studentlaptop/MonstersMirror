package io.studentlaptop.monsters.monster.stats;

import static io.studentlaptop.monsters.monster.stats.Stat.*;

public class IndividualValues extends AbstractStats {
    private static final int IV_MAX = 31;

    IndividualValues() {
        super(StatUtils.createRandomIVs());
    }

    @Override
    public void setHealth(int health) {
        stats.put(HEALTH, Math.min(health, IV_MAX));
    }

    @Override
    public void setAttack(int attack) {
        stats.put(ATTACK, Math.min(attack, IV_MAX));
    }

    @Override
    public void setDefense(int defense) {
        stats.put(DEFENSE, Math.min(defense, IV_MAX));
    }

    @Override
    public void setSpecialAttack(int specialAttack) {
        stats.put(SPECIAL_ATTACK, Math.min(specialAttack, IV_MAX));
    }

    @Override
    public void setSpecialDefense(int specialDefense) {
        stats.put(SPECIAL_DEFENSE, Math.min(specialDefense, IV_MAX));
    }

    @Override
    public void setSpeed(int speed) {
        stats.put(SPEED, Math.min(speed, IV_MAX));
    }
}
