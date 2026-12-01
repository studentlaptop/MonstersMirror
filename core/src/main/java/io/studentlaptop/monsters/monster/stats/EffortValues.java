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
        stats.put(HEALTH, Math.min(health, EV_MAX));
    }

    @Override
    public void setAttack(int attack) {
        stats.put(ATTACK, Math.min(attack, EV_MAX));
    }

    @Override
    public void setDefense(int defense) {
        stats.put(DEFENSE, Math.min(defense, EV_MAX));
    }

    @Override
    public void setSpecialAttack(int specialAttack) {
        stats.put(SPECIAL_ATTACK, Math.min(specialAttack, EV_MAX));
    }

    @Override
    public void setSpecialDefense(int specialDefense) {
        stats.put(SPECIAL_DEFENSE, Math.min(specialDefense, EV_MAX));
    }

    @Override
    public void setSpeed(int speed) {
        stats.put(SPEED, Math.min(speed, EV_MAX));
    }
}
