package io.studentlaptop.monsters.item;

import io.studentlaptop.monsters.interfaces.LevelUp;
import io.studentlaptop.monsters.monster.Evolution;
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
        if (monster.canEvolve(item)) {
            return true;
        } else {
            IO.println(monster.getName() + " can't use this.");
            return false;
        }
    }

    static void levelUp(Monster monster) {
        ItemInfoUtils.LEVEL_UP.levelUp(monster);
    }

    private static final LevelUp LEVEL_UP = (Monster monster) -> {
        monster.setLevel(monster.getLevel() + 1);
        IO.println(monster.getName() + " leveled up to " + monster.getLevel() + '!');
        // TODO: display stat gains
        Evolution.tryEvolve(monster);
    };
}
