package io.studentlaptop.monsters.monster.stats;

import static io.studentlaptop.monsters.monster.stats.Stat.*;

public class EffortValues extends AbstractStats {
    private static final int EV_MAX = 252;

    EffortValues() {
        super();

        for (Stat stat : Stat.values) {
            stats.put(stat, 0);
        }
    }

    @Override
    public void setHealth(int health) {
        if (health < 0) {
            stats.put(HEALTH, 0);
        } else {
            stats.put(HEALTH, Math.min(health, EV_MAX));
        }
    }

    @Override
    public void setAttack(int attack) {
        if (attack < 0) {
            stats.put(ATTACK, 0);
        } else {
            stats.put(ATTACK, Math.min(attack, EV_MAX));
        }
    }

    @Override
    public void setDefense(int defense) {
        if (defense < 0) {
            stats.put(DEFENSE, 0);
        } else {
            stats.put(DEFENSE, Math.min(defense, EV_MAX));
        }
    }

    @Override
    public void setSpecialAttack(int specialAttack) {
        if (specialAttack < 0) {
            stats.put(SPECIAL_ATTACK, 0);
        } else {
            stats.put(SPECIAL_ATTACK, Math.min(specialAttack, EV_MAX));
        }
    }

    @Override
    public void setSpecialDefense(int specialDefense) {
        if (specialDefense < 0) {
            stats.put(SPECIAL_DEFENSE, 0);
        } else {
            stats.put(SPECIAL_DEFENSE, Math.min(specialDefense, EV_MAX));
        }
    }

    @Override
    public void setSpeed(int speed) {
        if (speed < 0) {
            stats.put(SPEED, 0);
        } else {
            stats.put(SPEED, Math.min(speed, EV_MAX));
        }
    }
}
