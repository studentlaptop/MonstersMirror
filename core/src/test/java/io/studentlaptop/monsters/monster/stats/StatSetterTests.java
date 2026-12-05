package io.studentlaptop.monsters.monster.stats;

import io.studentlaptop.monsters.monster.Monster;
import io.studentlaptop.monsters.monster.SpeciesInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StatSetterTests {
    private static final int STAT_MAX = 999;
    private static final int EV_MAX = 252;
    private static final int IV_MAX = 31;
    private Monster monster;

    @BeforeEach
    public void init() {
        monster = new Monster(SpeciesInfo.BULBASAUR, 1);
    }

    @Test
    public void givenMonsterStatsSetterBattleStats_WhenHealthCalledWithSTAT_MAX_ThenBattleStatsHealthAndMaxHealthAreSetToSTAT_MAX() {
        monster.getStats().setter()
            .battleStats().health(STAT_MAX);

        assertAll(() ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getHealth()), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().getMaxHealth())
        );
    }

    @Test
    public void givenMonsterStatsSetterBattleStats_WhenHealthCalledWithNegativeInteger_ThenBattleStatsHealthAndMaxHealthAreSetToZero() {
        monster.getStats().setter()
            .battleStats().health(-1);

        assertAll(() ->
            assertEquals(0, monster.getStats().battleStats().getHealth()), () ->
            assertEquals(0, monster.getStats().battleStats().getMaxHealth())
        );
    }

    @Test
    public void givenMonsterStatsSetterBattleStats_WhenSettersCalledWithSTAT_MAX_ThenBattleStatsAreSetToSTAT_MAX() {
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
    public void givenMonsterStatsSetterBattleStats_WhenSettersCalledWithNegativeInteger_ThenBattleStatsAreSetToZero() {
        monster.getStats().setter()
            .battleStats()
            .health(-1)
            .attack(-1)
            .defense(-1)
            .specialAttack(-1)
            .specialDefense(-1)
            .speed(-1);

        assertAll(() ->
            assertEquals(0, monster.getStats().battleStats().getHealth()), () ->
            assertEquals(0, monster.getStats().battleStats().getMaxHealth()), () ->
            assertEquals(0, monster.getStats().battleStats().getAttack()), () ->
            assertEquals(0, monster.getStats().battleStats().getDefense()), () ->
            assertEquals(0, monster.getStats().battleStats().getSpecialAttack()), () ->
            assertEquals(0, monster.getStats().battleStats().getSpecialDefense()), () ->
            assertEquals(0, monster.getStats().battleStats().getSpeed())
        );
    }

    @Test
    public void givenMonsterStatsSetter_WhenBattleStatsCalledWithSTAT_MAX_ThenBattleStatsAreSetToSTAT_MAX() {
        monster.getStats().setter()
            .battleStats(STAT_MAX);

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
    public void givenMonsterStatsSetter_WhenBattleStatsCalledWithNegativeInteger_ThenBattleStatsAreSetToZero() {
        monster.getStats().setter()
            .battleStats(-1);

        assertAll(() ->
            assertEquals(0, monster.getStats().battleStats().getHealth()), () ->
            assertEquals(0, monster.getStats().battleStats().getMaxHealth()), () ->
            assertEquals(0, monster.getStats().battleStats().getAttack()), () ->
            assertEquals(0, monster.getStats().battleStats().getDefense()), () ->
            assertEquals(0, monster.getStats().battleStats().getSpecialAttack()), () ->
            assertEquals(0, monster.getStats().battleStats().getSpecialDefense()), () ->
            assertEquals(0, monster.getStats().battleStats().getSpeed())
        );
    }

    @Test
    public void givenMonsterStatsSetterEVs_WhenSettersCalledWithSTAT_MAX_ThenEVsAreSetToEV_MAX() {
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
    public void givenMonsterStatsSetterEVs_WhenSettersCalledWithNegativeInteger_ThenEVsAreSetToZero() {
        monster.getStats().setter()
            .EVs()
            .health(-1)
            .attack(-1)
            .defense(-1)
            .specialAttack(-1)
            .specialDefense(-1)
            .speed(-1);

        assertAll(() ->
            assertEquals(0, monster.getStats().EVs().getHealth()), () ->
            assertEquals(0, monster.getStats().EVs().getAttack()), () ->
            assertEquals(0, monster.getStats().EVs().getDefense()), () ->
            assertEquals(0, monster.getStats().EVs().getSpecialAttack()), () ->
            assertEquals(0, monster.getStats().EVs().getSpecialDefense()), () ->
            assertEquals(0, monster.getStats().EVs().getSpeed())
        );
    }

    @Test
    public void givenMonsterStatsSetter_WhenEVsCalledWithSTAT_MAX_ThenEVsAreSetToEV_MAX() {
        monster.getStats().setter()
            .EVs(STAT_MAX);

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
    public void givenMonsterStatsSetter_WhenEVsCalledWithNegativeInteger_ThenEVsAreSetToZero() {
        monster.getStats().setter()
            .EVs(-1);

        assertAll(() ->
            assertEquals(0, monster.getStats().EVs().getHealth()), () ->
            assertEquals(0, monster.getStats().EVs().getAttack()), () ->
            assertEquals(0, monster.getStats().EVs().getDefense()), () ->
            assertEquals(0, monster.getStats().EVs().getSpecialAttack()), () ->
            assertEquals(0, monster.getStats().EVs().getSpecialDefense()), () ->
            assertEquals(0, monster.getStats().EVs().getSpeed())
        );
    }

    @Test
    public void givenMonsterStatsSetterIVs_WhenSettersCalledWithSTAT_MAX_ThenIVsAreSetToIV_MAX() {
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
    public void givenMonsterStatsIVs_WhenSettersCalledWithNegativeInteger_ThenIVsAreSetToZero() {
        monster.getStats().setter()
            .IVs()
            .health(-1)
            .attack(-1)
            .defense(-1)
            .specialAttack(-1)
            .specialDefense(-1)
            .speed(-1);

        assertAll(() ->
            assertEquals(0, monster.getStats().IVs().getHealth()), () ->
            assertEquals(0, monster.getStats().IVs().getAttack()), () ->
            assertEquals(0, monster.getStats().IVs().getDefense()), () ->
            assertEquals(0, monster.getStats().IVs().getSpecialAttack()), () ->
            assertEquals(0, monster.getStats().IVs().getSpecialDefense()), () ->
            assertEquals(0, monster.getStats().IVs().getSpeed())
        );
    }

    @Test
    public void givenMonsterStatsSetter_WhenIVsCalledWithSTAT_MAX_ThenIVsAreSetToIV_MAX() {
        monster.getStats().setter()
            .IVs(STAT_MAX);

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
    public void givenMonsterStatsSetter_WhenIVsCalledWithNegativeInteger_ThenIVsAreSetToZero() {
        monster.getStats().setter()
            .IVs(-1);

        assertAll(() ->
            assertEquals(0, monster.getStats().IVs().getHealth()), () ->
            assertEquals(0, monster.getStats().IVs().getAttack()), () ->
            assertEquals(0, monster.getStats().IVs().getDefense()), () ->
            assertEquals(0, monster.getStats().IVs().getSpecialAttack()), () ->
            assertEquals(0, monster.getStats().IVs().getSpecialDefense()), () ->
            assertEquals(0, monster.getStats().IVs().getSpeed())
        );
    }

    @Test
    public void givenMonsterStatsSetter_WhenStatsAndSettersCalledWithSTAT_MAX_ThenAllStatsAreSetToTheirMax() {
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

    @Test
    public void givenMonsterStatsSetter_WhenStatsAndSettersCalledWithNegativeInteger_ThenAllStatsAreSetToZero() {
        monster.getStats().setter()
            .battleStats()
            .health(-1)
            .attack(-1)
            .defense(-1)
            .specialAttack(-1)
            .specialDefense(-1)
            .speed(-1)

            .EVs()
            .health(-1)
            .attack(-1)
            .defense(-1)
            .specialAttack(-1)
            .specialDefense(-1)
            .speed(-1)

            .IVs()
            .health(-1)
            .attack(-1)
            .defense(-1)
            .specialAttack(-1)
            .specialDefense(-1)
            .speed(-1)
        ;

        assertAll(() ->
            assertEquals(0, monster.getStats().battleStats().getHealth()), () ->
            assertEquals(0, monster.getStats().battleStats().getMaxHealth())
        );

        assertAll(() ->
            assertEquals(0, monster.getStats().battleStats().getHealth()), () ->
            assertEquals(0, monster.getStats().battleStats().getMaxHealth()), () ->
            assertEquals(0, monster.getStats().battleStats().getAttack()), () ->
            assertEquals(0, monster.getStats().battleStats().getDefense()), () ->
            assertEquals(0, monster.getStats().battleStats().getSpecialAttack()), () ->
            assertEquals(0, monster.getStats().battleStats().getSpecialDefense()), () ->
            assertEquals(0, monster.getStats().battleStats().getSpeed())
        );

        assertAll(() ->
            assertEquals(0, monster.getStats().EVs().getHealth()), () ->
            assertEquals(0, monster.getStats().EVs().getAttack()), () ->
            assertEquals(0, monster.getStats().EVs().getDefense()), () ->
            assertEquals(0, monster.getStats().EVs().getSpecialAttack()), () ->
            assertEquals(0, monster.getStats().EVs().getSpecialDefense()), () ->
            assertEquals(0, monster.getStats().EVs().getSpeed())
        );

        assertAll(() ->
            assertEquals(0, monster.getStats().IVs().getHealth()), () ->
            assertEquals(0, monster.getStats().IVs().getAttack()), () ->
            assertEquals(0, monster.getStats().IVs().getDefense()), () ->
            assertEquals(0, monster.getStats().IVs().getSpecialAttack()), () ->
            assertEquals(0, monster.getStats().IVs().getSpecialDefense()), () ->
            assertEquals(0, monster.getStats().IVs().getSpeed())
        );
    }

    @Test
    public void givenMonsterStatsSetter_WhenBattleStatsAndEVsAndIVsAreCalledWithSTAT_MAX_ThenAllStatsAreSetToTheirMax() {
        monster.getStats().setter()
            .battleStats(STAT_MAX)
            .EVs(STAT_MAX)
            .IVs(STAT_MAX);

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

    @Test
    public void givenMonsterStatsSetter_WhenBattleStatsAndEVsAndIVsAreCalledWithNegativeInteger_ThenAllStatsAreSetToZero() {
        monster.getStats().setter()
            .battleStats(-1)
            .EVs(-1)
            .IVs(-1);

        assertAll(() ->
            assertEquals(0, monster.getStats().battleStats().getHealth()), () ->
            assertEquals(0, monster.getStats().battleStats().getMaxHealth())
        );

        assertAll(() ->
            assertEquals(0, monster.getStats().battleStats().getHealth()), () ->
            assertEquals(0, monster.getStats().battleStats().getMaxHealth()), () ->
            assertEquals(0, monster.getStats().battleStats().getAttack()), () ->
            assertEquals(0, monster.getStats().battleStats().getDefense()), () ->
            assertEquals(0, monster.getStats().battleStats().getSpecialAttack()), () ->
            assertEquals(0, monster.getStats().battleStats().getSpecialDefense()), () ->
            assertEquals(0, monster.getStats().battleStats().getSpeed())
        );

        assertAll(() ->
            assertEquals(0, monster.getStats().EVs().getHealth()), () ->
            assertEquals(0, monster.getStats().EVs().getAttack()), () ->
            assertEquals(0, monster.getStats().EVs().getDefense()), () ->
            assertEquals(0, monster.getStats().EVs().getSpecialAttack()), () ->
            assertEquals(0, monster.getStats().EVs().getSpecialDefense()), () ->
            assertEquals(0, monster.getStats().EVs().getSpeed())
        );

        assertAll(() ->
            assertEquals(0, monster.getStats().IVs().getHealth()), () ->
            assertEquals(0, monster.getStats().IVs().getAttack()), () ->
            assertEquals(0, monster.getStats().IVs().getDefense()), () ->
            assertEquals(0, monster.getStats().IVs().getSpecialAttack()), () ->
            assertEquals(0, monster.getStats().IVs().getSpecialDefense()), () ->
            assertEquals(0, monster.getStats().IVs().getSpeed())
        );
    }
}
