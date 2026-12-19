package io.studentlaptop.monsters.monster;

import io.studentlaptop.monsters.item.ItemInfo;

public class Evolution {
    /* TODO: maybe implement a battle specific tryEvolve() that doesn't
     check if the monster can evolve.
     The plan right now is, upon level up, if the monster can evolve,
     (whether by level,friendship, or something new),
     put the monster in a queue.
     Monsters in the queue shall try to evolve and then be dequeued.
    */
    public static void tryEvolve(Monster monster) {
        if (!monster.canEvolve()) {
            return;
        }

        // TODO: implement evolution scene and trigger it
        // May interfere with testing if scenes are called during unit test runs
        // Below if-statement may be in the scene's code
        // if (cancel input is true) {
        //     IO.println(monster.getName() + " did not evolve!");
        //     destruct the scene
        //     return;
        // }

        setEvolution(monster);
    }

    public static void tryEvolve(Monster monster, ItemInfo item) {
        if (!monster.canEvolve(item)) {
            return;
        }

        // TODO: implement evolution scene and trigger it
        // Below if-statement may be in the scene's code
        // if (cancel input is true) {
        //     IO.println(monster.getName() + " did not evolve!");
        //     destruct the scene
        //     return;
        // }

        setEvolution(monster, item);
    }

    private static void setEvolution(Monster monster) {
        if (monster.getName().equals(monster.getSpecies().toString())) {
            monster.setName(monster.getSpecies().getEvolution(monster).toString());
        }
        monster.setSpecies(monster.getSpecies().getEvolution(monster));
        MonsterUtils.setCalculatedStats(monster);
    }

    private static void setEvolution(Monster monster, ItemInfo item) {
        if (monster.getName().equals(monster.getSpecies().toString())) {
            monster.setName(monster.getSpecies().getEvolution(monster, item).toString());
        }
        monster.setSpecies(monster.getSpecies().getEvolution(monster, item));
        MonsterUtils.setCalculatedStats(monster);
    }
}
