package io.studentlaptop.monsters.player.party;

import io.studentlaptop.monsters.monster.Monster;
import io.studentlaptop.monsters.monster.stats.*;

/**
 * A setter class for fields in {@link StatData}, similar to a Builder class.
 * Upon initialization, a {@linkplain Monster} and a {@linkplain StatType} must be provided for {@link monster(Monster)} and {@link statType(StatType)}.
 * Afterward, call the methods for different stats to set them in the provided StatType. Then, call {@link set()}.
 */
public class PartySetterPrototype {
    private AbstractStats stats;
    private Monster monster;

    public PartySetterPrototype() {}

    /**
     * @deprecated may be used for a PartyStatSetter class
     * Determines the monster whose {@link StatData} is being set.
     * @param monster Monster object
     * @return the Setter to enable more method calls
     */
    @Deprecated
    public PartySetterPrototype monster(Monster monster) {
        this.monster = monster;
        return this;
    }

    /**
     * Determines which {@link StatData} field is to be set.
     * @param statType StatType enum
     * @return the Setter to enable more method calls
     */
    public PartySetterPrototype statType(StatType statType) {
        switch (statType) {
            case MAX_BATTLE_STATS -> this.stats = monster.getStats().battleStats();
            case EV -> this.stats = monster.getStats().EVs();
            case IV -> this.stats = monster.getStats().IVs();
            default -> throw new IllegalArgumentException("Unknown stat type");
        }
        return this;
    }

    public PartySetterPrototype health(int health) {
        stats.setHealth(health);
        return this;
    }

    public PartySetterPrototype attack(int attack) {
        stats.setAttack(attack);
        return this;
    }

    public PartySetterPrototype defense(int defense) {
        stats.setDefense(defense);
        return this;
    }

    public PartySetterPrototype specialAttack(int specialAttack) {
        stats.setSpecialAttack(specialAttack);
        return this;
    }

    public PartySetterPrototype specialDefense(int specialDefense) {
        stats.setSpecialDefense(specialDefense);
        return this;
    }

    public PartySetterPrototype speed(int speed) {
        stats.setSpeed(speed);
        return this;
    }

    /**
     * Sets a StatData field of a monster.
     * Several StatTypes can be set, enabled by calling this method followed by {@link statType(StatType)} again for a different StatType.
     * Similarly, several Monsters can have their stats changed by calling this method followed by {@link monster(Monster)} again for a different Monster.
     * @return the Setter to enable more method calls, if desired
     */
    public PartySetterPrototype set() {
        switch (stats) {
            case BattleStats bStats -> {
                //monster.getBattleStats().clone(bStats);
                //monster.getBattleStats().clone(bStats);
            }
            //case EffortValues EVs -> monster.getEVs().clone(EVs);
            //case IndividualValues IVs -> monster.getIVs().clone(IVs);
            default -> throw new IllegalArgumentException("Unknown stat type");
        }
        return this;
    }
}
