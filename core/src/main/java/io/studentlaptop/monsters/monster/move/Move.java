package io.studentlaptop.monsters.monster.move;

import io.studentlaptop.monsters.monster.Type;

public class Move {
    private static final int PP_MAX = 3;
    private final MoveInfo info;
    private int powerPoints;
    private int maxPowerPoints;
    private int ppUpCounter;

    public Move(MoveInfo info) {
        this.info = info;
        powerPoints = info.getPowerPoints();
        maxPowerPoints = powerPoints;
        ppUpCounter = 0;
    }

    public String getName() {
        return info.toString();
    }

    public Type getType() {
        return info.type;
    }

    public int getAccuracy() {
        return info.getAccuracy();
    }

    public MoveInfo getInfo() {
        return info;
    }

    public int getPowerPoints() {
        return powerPoints;
    }

    public void setPowerPoints(int powerPoints) {
        this.powerPoints = Math.clamp(powerPoints, 0, maxPowerPoints);
    }

    public int getMaxPowerPoints() {
        return maxPowerPoints;
    }

    public int getPpUpCounter() {
        return ppUpCounter;
    }

    public boolean incrementPpUpCounter() {
        if (ppUpCounter < PP_MAX) {
            ppUpCounter++;
            maxPowerPoints += info.getPowerPoints() / 5;
            return true;
        }
        return false;
    }

    public boolean setPpToMax() {
        if (ppUpCounter != PP_MAX) {
            ppUpCounter = PP_MAX;
            maxPowerPoints = info.getPowerPoints() * 8/5;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return info.toString();
    }
}
