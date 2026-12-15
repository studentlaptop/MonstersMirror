package io.studentlaptop.monsters.item;

import io.studentlaptop.monsters.monster.Monster;
import io.studentlaptop.monsters.monster.stats.BattleStats;
import io.studentlaptop.monsters.monster.stats.Stat;

public class ItemInfoUtils {
    static boolean healCondition(Monster monster) {
        BattleStats stats = monster.getStats().battleStats();
        int currentHealth = stats.get(Stat.HEALTH);
        int maxHealth = stats.get(BattleStats.MaxHealth.MAX_HEALTH);

        if (currentHealth < maxHealth) {
            return true;
        } else {
            IO.println(monster.getName() + " is at full health.");
            return false;
        }
    }

    static void healEffect(Monster monster, int amount) {
        BattleStats stats = monster.getStats().battleStats();
        int currentHealth = stats.get(Stat.HEALTH);
        int maxHealth = stats.get(BattleStats.MaxHealth.MAX_HEALTH);

        stats.set(Stat.HEALTH, currentHealth + amount);

        if (currentHealth <= (maxHealth - amount)) {
            IO.println(monster.getName() + " healed for " + amount + " HP!");
        } else {
            IO.println(monster.getName() + " healed for " + (maxHealth - currentHealth) + " HP!");
        }
    }

    //TODO: write once statuses are enums
    static boolean statusCondition(Monster monster) {
        return false;
    }

    static boolean evolutionCondition(Monster monster, ItemInfo item) {
        if (monster.getSpecies().getEvolution(monster, item) != null) {
            return true;
        } else {
            IO.println(monster.getName() + " can't use this.");
            return false;
        }
    }
}
