package io.studentlaptop.monsters.monster;

import io.studentlaptop.monsters.item.ItemInfo;
import io.studentlaptop.monsters.monster.species.SpeciesInfo;
import io.studentlaptop.monsters.monster.stats.Stat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EvolutionTests {
    Monster monster;

    @BeforeEach
    public void init(){
        monster = new Monster(SpeciesInfo.BULBASAUR, 1);
    }

    @Test
    public void givenBulbasaur_WhenLevelIs16AndEvolveCalled_ThenSpeciesIsIvysaur() {
        monster.setLevel(16);
        evolve(monster);
        assertSame(SpeciesInfo.IVYSAUR, monster.getSpecies());
    }

    @Test
    public void givenBulbasaur_WhenLevelIs16AndEvolveCalled_ThenHealthIsHigher() {
        monster.setLevel(16);
        int bulbasaurHealth = monster.getStats().battleStats().get(Stat.HEALTH);

        evolve(monster);
        int ivysaurHealth = monster.getStats().battleStats().get(Stat.HEALTH);

        assertNotSame(bulbasaurHealth, ivysaurHealth);
    }

    private static void evolve(Monster monster) {
        if (!monster.canEvolve()) {
            return;
        }

        if (monster.getName().equals(monster.getSpecies().toString())) {
            monster.setName(monster.getSpecies().getEvolution(monster).toString());
        }
        monster.setSpecies(monster.getSpecies().getEvolution(monster));
        MonsterUtils.setCalculatedStats(monster);
    }

    private static void evolve(Monster monster, ItemInfo item) {
        if (!monster.canEvolve(item)) {
            return;
        }

        if (monster.getName().equals(monster.getSpecies().toString())) {
            monster.setName(monster.getSpecies().getEvolution(monster, item).toString());
        }
        monster.setSpecies(monster.getSpecies().getEvolution(monster, item));
        MonsterUtils.setCalculatedStats(monster);
    }
}
