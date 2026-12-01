package io.studentlaptop.monsters.monster.stats;

import io.studentlaptop.monsters.monster.Monster;

public class StatData {
    private final BattleStats battleStats;
    private final EffortValues EVs;
    private final IndividualValues IVs;

    public StatData(Monster monster) {
        battleStats = new BattleStats(monster);
        EVs = new EffortValues();
        IVs = new IndividualValues();
    }

    public BattleStats getBattleStats() {
        return battleStats;
    }

    public EffortValues getEVs() {
        return EVs;
    }

    public IndividualValues getIVs() {
        return IVs;
    }

    /**
     * A setter class for fields in {@link StatData}, similar to a Builder class.
     * Upon initialization, a {@linkplain Monster} and a {@linkplain StatType} must be provided for {@link monster(Monster)} and {@link statType(StatType)}.
     * Afterward, call the methods for different stats to set them in the provided StatType. Then, call {@link set()}.
     */
    public static class Setter {
        private AbstractStats stats;
        private Monster monster;

        public Setter() {}

        /**
         * Determines the monster whose {@link StatData} is being set.
         * @param monster Monster object
         * @return the Setter to enable more method calls
         */
        public Setter monster(Monster monster) {
            this.monster = monster;
            return this;
        }

        /**
         * Determines which {@link StatData} field is to be set.
         * @param statType StatType enum
         * @return the Setter to enable more method calls
         */
        public Setter statType(StatType statType) {
            switch (statType) {
                case MAX_BATTLE_STATS -> this.stats = new BattleStats(monster);
                case EV -> this.stats = new EffortValues();
                case IV -> this.stats = new IndividualValues();
                default -> throw new IllegalArgumentException("Unknown stat type");
            }
            return this;
        }

        public Setter health(int health) {
            stats.setHealth(health);
            return this;
        }

        public Setter attack(int attack) {
            stats.setAttack(attack);
            return this;
        }

        public Setter defense(int defense) {
            stats.setDefense(defense);
            return this;
        }

        public Setter specialAttack(int specialAttack) {
            stats.setSpecialAttack(specialAttack);
            return this;
        }

        public Setter specialDefense(int specialDefense) {
            stats.setSpecialDefense(specialDefense);
            return this;
        }

        public Setter speed(int speed) {
            stats.setSpeed(speed);
            return this;
        }

        /**
         * Sets a StatData field of a monster.
         * Several StatTypes can be set, enabled by calling this method followed by {@link statType(StatType)} again for a different StatType.
         * Similarly, several Monsters can have their stats changed by calling this method followed by {@link monster(Monster)} again for a different Monster.
         * @return the Setter to enable more method calls, if desired
         */
        public Setter set() {
            switch (stats) {
                case BattleStats bStats -> {
                    monster.getBattleStats().getMaxStats().clone(bStats);
                    monster.getBattleStats().clone(bStats);
                }
                case EffortValues EVs -> monster.getEVs().clone(EVs);
                case IndividualValues IVs -> monster.getIVs().clone(IVs);
                default -> throw new IllegalArgumentException("Unknown stat type");
            }
            return this;
        }
    }
}
