package io.studentlaptop.monsters.monster.stats;

import java.util.EnumMap;

import static io.studentlaptop.monsters.monster.stats.StatParameter.*;
import static io.studentlaptop.monsters.monster.stats.StatParameter.SPECIAL_ATTACK;
import static io.studentlaptop.monsters.monster.stats.StatParameter.SPECIAL_DEFENSE;
import static io.studentlaptop.monsters.monster.stats.StatParameter.SPEED;

public class EffortValues implements Stat {
    public static final int EV_MAX = 252;
    private final EnumMap<StatParameter, Integer> EVs;

    EffortValues() {
        EVs = new EnumMap<>(StatParameter.class);

        for (StatParameter ev : StatParameter.values) {
            EVs.put(ev, 0);
        }
    }

    @Override
    public int getHealth() {
        return EVs.get(HEALTH);
    }

    @Override
    public void setHealth(int health) {
        EVs.put(HEALTH, Math.min(health, EV_MAX));
    }

    @Override
    public int getAttack() {
        return EVs.get(ATTACK);
    }

    @Override
    public void setAttack(int attack) {
        EVs.put(ATTACK, Math.min(attack, EV_MAX));
    }

    @Override
    public int getDefense() {
        return EVs.get(DEFENSE);
    }

    @Override
    public void setDefense(int defense) {
        EVs.put(DEFENSE, Math.min(defense, EV_MAX));
    }

    @Override
    public int getSpecialAttack() {
        return EVs.get(SPECIAL_ATTACK);
    }

    @Override
    public void setSpecialAttack(int specialAttack) {
        EVs.put(SPECIAL_ATTACK, Math.min(specialAttack, EV_MAX));
    }

    @Override
    public int getSpecialDefense() {
        return EVs.get(SPECIAL_DEFENSE);
    }

    @Override
    public void setSpecialDefense(int specialDefense) {
        EVs.put(SPECIAL_DEFENSE, Math.min(specialDefense, EV_MAX));
    }

    @Override
    public int getSpeed() {
        return EVs.get(SPEED);
    }

    @Override
    public void setSpeed(int speed) {
        EVs.put(SPEED, Math.min(speed, EV_MAX));
    }
}
