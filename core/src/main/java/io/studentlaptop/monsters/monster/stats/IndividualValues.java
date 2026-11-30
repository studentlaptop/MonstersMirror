package io.studentlaptop.monsters.monster.stats;

import java.util.EnumMap;

import static io.studentlaptop.monsters.monster.stats.StatParameter.*;

public class IndividualValues implements Stat {
    public static final int IV_MAX = 31;
    private final EnumMap<StatParameter, Integer> IVs;

    IndividualValues() {
        IVs = StatUtils.createIVs();
    }

    @Override
    public int getHealth() {
        return IVs.get(HEALTH);
    }

    @Override
    public void setHealth(int health) {
        IVs.put(HEALTH, Math.min(health, IV_MAX));
    }

    @Override
    public int getAttack() {
        return IVs.get(ATTACK);
    }

    @Override
    public void setAttack(int attack) {
        IVs.put(ATTACK, Math.min(attack, IV_MAX));
    }

    @Override
    public int getDefense() {
        return IVs.get(DEFENSE);
    }

    @Override
    public void setDefense(int defense) {
        IVs.put(DEFENSE, Math.min(defense, IV_MAX));
    }

    @Override
    public int getSpecialAttack() {
        return IVs.get(SPECIAL_ATTACK);
    }

    @Override
    public void setSpecialAttack(int specialAttack) {
        IVs.put(SPECIAL_ATTACK, Math.min(specialAttack, IV_MAX));
    }

    @Override
    public int getSpecialDefense() {
        return IVs.get(SPECIAL_DEFENSE);
    }

    @Override
    public void setSpecialDefense(int specialDefense) {
        IVs.put(SPECIAL_DEFENSE, Math.min(specialDefense, IV_MAX));
    }

    @Override
    public int getSpeed() {
        return IVs.get(SPEED);
    }

    @Override
    public void setSpeed(int speed) {
        IVs.put(SPEED, Math.min(speed, IV_MAX));
    }
}
