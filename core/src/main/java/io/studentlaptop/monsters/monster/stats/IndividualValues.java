package io.studentlaptop.monsters.monster.stats;

import static io.studentlaptop.monsters.monster.stats.Stat.*;

public class IndividualValues extends AbstractStats {
    static final int IV_MAX = 31;

    IndividualValues() {
        super(StatUtils.createRandomIVs());
    }

    @Override
    public void setHealth(int health) {
        if (health < 0) {
            stats.put(HEALTH, 0);
        } else {
            stats.put(HEALTH, Math.min(health, IV_MAX));
        }
    }

    @Override
    public void setAttack(int attack) {
        if (attack < 0) {
            stats.put(ATTACK, 0);
        } else {
            stats.put(ATTACK, Math.min(attack, IV_MAX));
        }
    }

    @Override
    public void setDefense(int defense) {
        if (defense < 0) {
            stats.put(DEFENSE, 0);
        } else {
            stats.put(DEFENSE, Math.min(defense, IV_MAX));
        }
    }

    @Override
    public void setSpecialAttack(int specialAttack) {
        if (specialAttack < 0) {
            stats.put(SPECIAL_ATTACK, 0);
        } else {
            stats.put(SPECIAL_ATTACK, Math.min(specialAttack, IV_MAX));
        }
    }

    @Override
    public void setSpecialDefense(int specialDefense) {
        if (specialDefense < 0) {
            stats.put(SPECIAL_DEFENSE, 0);
        } else {
            stats.put(SPECIAL_DEFENSE, Math.min(specialDefense, IV_MAX));
        }
    }

    @Override
    public void setSpeed(int speed) {
        if (speed < 0) {
            stats.put(SPEED, 0);
        } else {
            stats.put(SPEED, Math.min(speed, IV_MAX));
        }
    }
}
