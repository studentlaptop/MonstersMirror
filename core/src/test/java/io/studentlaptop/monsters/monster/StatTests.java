package io.studentlaptop.monsters.monster;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StatTests {
    private static final int STAT_MAX = 999;
    private static final int EV_MAX = 252;
    private static final int IV_MAX = 31;
    private Monster monster;

    @BeforeEach
    public void init() {
        monster = new Monster(SpeciesInfo.BULBASAUR);
    }

    @Test
    public void givenMonsterStats_WhenSetterCalled_ThenBattleStatsHealthIsEqualToMaxHealth() {
        monster.getStats().setter()
            .battleStats().health(STAT_MAX);

        assertAll(() ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getHealth()), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getMaxHealth())
            );
    }

    @Test
    public void givenMonsterStats_WhenSetterCalled_ThenBattleStatsAreSetToSTAT_MAX() {
        monster.getStats().setter()
            .battleStats()
            .health(STAT_MAX)
            .attack(STAT_MAX)
            .defense(STAT_MAX)
            .specialAttack(STAT_MAX)
            .specialDefense(STAT_MAX)
            .speed(STAT_MAX);

        assertAll(() ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getHealth()), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getMaxHealth()), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getAttack()), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getDefense()), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getSpecialAttack()), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getSpecialDefense()), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getSpeed())
        );
    }

    @Test
    public void givenMonsterStats_WhenSetterCalled_ThenEVsAreSetToEV_MAX() {
        monster.getStats().setter()
            .EVs()
            .health(STAT_MAX)
            .attack(STAT_MAX)
            .defense(STAT_MAX)
            .specialAttack(STAT_MAX)
            .specialDefense(STAT_MAX)
            .speed(STAT_MAX);

        assertAll(() ->
            assertEquals(EV_MAX, monster.getStats().EVs().getHealth()), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().getAttack()), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().getDefense()), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().getSpecialAttack()), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().getSpecialDefense()), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().getSpeed())
        );
    }

    @Test
    public void givenMonsterStats_WhenSetterCalled_ThenIVsAreSetToIV_MAX() {
        monster.getStats().setter()
            .IVs()
            .health(STAT_MAX)
            .attack(STAT_MAX)
            .defense(STAT_MAX)
            .specialAttack(STAT_MAX)
            .specialDefense(STAT_MAX)
            .speed(STAT_MAX);

        assertAll(() ->
            assertEquals(IV_MAX, monster.getStats().IVs().getHealth()), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().getAttack()), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().getDefense()), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().getSpecialAttack()), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().getSpecialDefense()), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().getSpeed())
        );
    }

    @Test
    public void givenMonsterStats_WhenSetterCalled_ThenAllStatsAreSetToTheirMax() {
        monster.getStats().setter()
            .battleStats()
            .health(STAT_MAX)
            .attack(STAT_MAX)
            .defense(STAT_MAX)
            .specialAttack(STAT_MAX)
            .specialDefense(STAT_MAX)
            .speed(STAT_MAX)

            .EVs()
            .health(STAT_MAX)
            .attack(STAT_MAX)
            .defense(STAT_MAX)
            .specialAttack(STAT_MAX)
            .specialDefense(STAT_MAX)
            .speed(STAT_MAX)

            .IVs()
            .health(STAT_MAX)
            .attack(STAT_MAX)
            .defense(STAT_MAX)
            .specialAttack(STAT_MAX)
            .specialDefense(STAT_MAX)
            .speed(STAT_MAX)
        ;

        assertAll(() ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getHealth()), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getMaxHealth())
        );

        assertAll(() ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getHealth()), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getMaxHealth()), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getAttack()), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getDefense()), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getSpecialAttack()), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getSpecialDefense()), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getSpeed())
        );

        assertAll(() ->
            assertEquals(EV_MAX, monster.getStats().EVs().getHealth()), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().getAttack()), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().getDefense()), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().getSpecialAttack()), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().getSpecialDefense()), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().getSpeed())
        );

        assertAll(() ->
            assertEquals(IV_MAX, monster.getStats().IVs().getHealth()), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().getAttack()), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().getDefense()), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().getSpecialAttack()), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().getSpecialDefense()), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().getSpeed())
        );
    }
}
