package io.studentlaptop.monsters.monster;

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
        monster.evolve();
        assertSame(SpeciesInfo.IVYSAUR, monster.getSpecies());
    }

    @Test
    public void givenBulbasaur_WhenLevelIs16AndEvolveCalled_ThenHealthIsHigher() {
        monster.setLevel(16);
        int bulbasaurHealth = monster.getStats().battleStats().get(Stat.HEALTH);

        monster.evolve();
        int ivysaurHealth = monster.getStats().battleStats().get(Stat.HEALTH);

        assertNotSame(bulbasaurHealth, ivysaurHealth);
    }
}
