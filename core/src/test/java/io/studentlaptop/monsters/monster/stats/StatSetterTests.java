package io.studentlaptop.monsters.monster.stats;

import io.studentlaptop.monsters.monster.Monster;
import io.studentlaptop.monsters.monster.SpeciesInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static io.studentlaptop.monsters.monster.stats.BattleStats.MaxHealth.MAX_HEALTH;
import static io.studentlaptop.monsters.monster.stats.Stat.*;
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
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(HEALTH)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(MAX_HEALTH))
        );
    }

    @Test
    public void givenMonsterStatsSetterBattleStats_WhenHealthCalledWithNegativeInteger_ThenBattleStatsHealthAndMaxHealthAreSetToZero() {
        monster.getStats().setter()
            .battleStats().health(-1);

        assertAll(() ->
            assertEquals(0, monster.getStats().battleStats().get(HEALTH)), () ->
            assertEquals(0, monster.getStats().battleStats().get(MAX_HEALTH))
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
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(HEALTH)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(MAX_HEALTH)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(ATTACK)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(DEFENSE)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(SPECIAL_ATTACK)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(SPECIAL_DEFENSE)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(SPEED))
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
            assertEquals(0, monster.getStats().battleStats().get(HEALTH)), () ->
            assertEquals(0, monster.getStats().battleStats().get(MAX_HEALTH)), () ->
            assertEquals(0, monster.getStats().battleStats().get(ATTACK)), () ->
            assertEquals(0, monster.getStats().battleStats().get(DEFENSE)), () ->
            assertEquals(0, monster.getStats().battleStats().get(SPECIAL_ATTACK)), () ->
            assertEquals(0, monster.getStats().battleStats().get(SPECIAL_DEFENSE)), () ->
            assertEquals(0, monster.getStats().battleStats().get(SPEED))
        );
    }

    @Test
    public void givenMonsterStatsSetter_WhenBattleStatsCalledWithSTAT_MAX_ThenBattleStatsAreSetToSTAT_MAX() {
        monster.getStats().setter()
            .battleStats(STAT_MAX);

        assertAll(() ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(HEALTH)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(MAX_HEALTH)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(ATTACK)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(DEFENSE)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(SPECIAL_ATTACK)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(SPECIAL_DEFENSE)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(SPEED))
        );
    }

    @Test
    public void givenMonsterStatsSetter_WhenBattleStatsCalledWithNegativeInteger_ThenBattleStatsAreSetToZero() {
        monster.getStats().setter()
            .battleStats(-1);

        assertAll(() ->
            assertEquals(0, monster.getStats().battleStats().get(HEALTH)), () ->
            assertEquals(0, monster.getStats().battleStats().get(MAX_HEALTH)), () ->
            assertEquals(0, monster.getStats().battleStats().get(ATTACK)), () ->
            assertEquals(0, monster.getStats().battleStats().get(DEFENSE)), () ->
            assertEquals(0, monster.getStats().battleStats().get(SPECIAL_ATTACK)), () ->
            assertEquals(0, monster.getStats().battleStats().get(SPECIAL_DEFENSE)), () ->
            assertEquals(0, monster.getStats().battleStats().get(SPEED))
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
            assertEquals(EV_MAX, monster.getStats().EVs().get(HEALTH)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(ATTACK)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(DEFENSE)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(SPEED))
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
            assertEquals(0, monster.getStats().EVs().get(HEALTH)), () ->
            assertEquals(0, monster.getStats().EVs().get(ATTACK)), () ->
            assertEquals(0, monster.getStats().EVs().get(DEFENSE)), () ->
            assertEquals(0, monster.getStats().EVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(0, monster.getStats().EVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(0, monster.getStats().EVs().get(SPEED))
        );
    }

    @Test
    public void givenMonsterStatsSetter_WhenEVsCalledWithSTAT_MAX_ThenEVsAreSetToEV_MAX() {
        monster.getStats().setter()
            .EVs(STAT_MAX);

        assertAll(() ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(HEALTH)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(ATTACK)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(DEFENSE)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(SPEED))
        );
    }

    @Test
    public void givenMonsterStatsSetter_WhenEVsCalledWithNegativeInteger_ThenEVsAreSetToZero() {
        monster.getStats().setter()
            .EVs(-1);

        assertAll(() ->
            assertEquals(0, monster.getStats().EVs().get(HEALTH)), () ->
            assertEquals(0, monster.getStats().EVs().get(ATTACK)), () ->
            assertEquals(0, monster.getStats().EVs().get(DEFENSE)), () ->
            assertEquals(0, monster.getStats().EVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(0, monster.getStats().EVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(0, monster.getStats().EVs().get(SPEED))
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
            assertEquals(IV_MAX, monster.getStats().IVs().get(HEALTH)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(ATTACK)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(DEFENSE)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(SPEED))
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
            assertEquals(0, monster.getStats().IVs().get(HEALTH)), () ->
            assertEquals(0, monster.getStats().IVs().get(ATTACK)), () ->
            assertEquals(0, monster.getStats().IVs().get(DEFENSE)), () ->
            assertEquals(0, monster.getStats().IVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(0, monster.getStats().IVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(0, monster.getStats().IVs().get(SPEED))
        );
    }

    @Test
    public void givenMonsterStatsSetter_WhenIVsCalledWithSTAT_MAX_ThenIVsAreSetToIV_MAX() {
        monster.getStats().setter()
            .IVs(STAT_MAX);

        assertAll(() ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(HEALTH)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(ATTACK)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(DEFENSE)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(SPEED))
        );
    }

    @Test
    public void givenMonsterStatsSetter_WhenIVsCalledWithNegativeInteger_ThenIVsAreSetToZero() {
        monster.getStats().setter()
            .IVs(-1);

        assertAll(() ->
            assertEquals(0, monster.getStats().IVs().get(HEALTH)), () ->
            assertEquals(0, monster.getStats().IVs().get(ATTACK)), () ->
            assertEquals(0, monster.getStats().IVs().get(DEFENSE)), () ->
            assertEquals(0, monster.getStats().IVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(0, monster.getStats().IVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(0, monster.getStats().IVs().get(SPEED))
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
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(HEALTH)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(MAX_HEALTH))
        );

        assertAll(() ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(HEALTH)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(MAX_HEALTH)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(ATTACK)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(DEFENSE)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(SPECIAL_ATTACK)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(SPECIAL_DEFENSE)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(SPEED))
        );

        assertAll(() ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(HEALTH)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(ATTACK)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(DEFENSE)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(SPEED))
        );

        assertAll(() ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(HEALTH)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(ATTACK)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(DEFENSE)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(SPEED))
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
            assertEquals(0, monster.getStats().battleStats().get(HEALTH)), () ->
            assertEquals(0, monster.getStats().battleStats().get(MAX_HEALTH))
        );

        assertAll(() ->
            assertEquals(0, monster.getStats().battleStats().get(HEALTH)), () ->
            assertEquals(0, monster.getStats().battleStats().get(MAX_HEALTH)), () ->
            assertEquals(0, monster.getStats().battleStats().get(ATTACK)), () ->
            assertEquals(0, monster.getStats().battleStats().get(DEFENSE)), () ->
            assertEquals(0, monster.getStats().battleStats().get(SPECIAL_ATTACK)), () ->
            assertEquals(0, monster.getStats().battleStats().get(SPECIAL_DEFENSE)), () ->
            assertEquals(0, monster.getStats().battleStats().get(SPEED))
        );

        assertAll(() ->
            assertEquals(0, monster.getStats().EVs().get(HEALTH)), () ->
            assertEquals(0, monster.getStats().EVs().get(ATTACK)), () ->
            assertEquals(0, monster.getStats().EVs().get(DEFENSE)), () ->
            assertEquals(0, monster.getStats().EVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(0, monster.getStats().EVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(0, monster.getStats().EVs().get(SPEED))
        );

        assertAll(() ->
            assertEquals(0, monster.getStats().IVs().get(HEALTH)), () ->
            assertEquals(0, monster.getStats().IVs().get(ATTACK)), () ->
            assertEquals(0, monster.getStats().IVs().get(DEFENSE)), () ->
            assertEquals(0, monster.getStats().IVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(0, monster.getStats().IVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(0, monster.getStats().IVs().get(SPEED))
        );
    }

    @Test
    public void givenMonsterStatsSetter_WhenBattleStatsAndEVsAndIVsAreCalledWithSTAT_MAX_ThenAllStatsAreSetToTheirMax() {
        monster.getStats().setter()
            .battleStats(STAT_MAX)
            .EVs(STAT_MAX)
            .IVs(STAT_MAX);

        assertAll(() ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(HEALTH)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(MAX_HEALTH))
        );

        assertAll(() ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(HEALTH)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(MAX_HEALTH)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(ATTACK)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(DEFENSE)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(SPECIAL_ATTACK)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(SPECIAL_DEFENSE)), () ->
            assertEquals(STAT_MAX, monster.getStats().battleStats().get(SPEED))
        );

        assertAll(() ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(HEALTH)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(ATTACK)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(DEFENSE)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(EV_MAX, monster.getStats().EVs().get(SPEED))
        );

        assertAll(() ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(HEALTH)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(ATTACK)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(DEFENSE)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(IV_MAX, monster.getStats().IVs().get(SPEED))
        );
    }

    @Test
    public void givenMonsterStatsSetter_WhenBattleStatsAndEVsAndIVsAreCalledWithNegativeInteger_ThenAllStatsAreSetToZero() {
        monster.getStats().setter()
            .battleStats(-1)
            .EVs(-1)
            .IVs(-1);

        assertAll(() ->
            assertEquals(0, monster.getStats().battleStats().get(HEALTH)), () ->
            assertEquals(0, monster.getStats().battleStats().get(MAX_HEALTH))
        );

        assertAll(() ->
            assertEquals(0, monster.getStats().battleStats().get(HEALTH)), () ->
            assertEquals(0, monster.getStats().battleStats().get(MAX_HEALTH)), () ->
            assertEquals(0, monster.getStats().battleStats().get(ATTACK)), () ->
            assertEquals(0, monster.getStats().battleStats().get(DEFENSE)), () ->
            assertEquals(0, monster.getStats().battleStats().get(SPECIAL_ATTACK)), () ->
            assertEquals(0, monster.getStats().battleStats().get(SPECIAL_DEFENSE)), () ->
            assertEquals(0, monster.getStats().battleStats().get(SPEED))
        );

        assertAll(() ->
            assertEquals(0, monster.getStats().EVs().get(HEALTH)), () ->
            assertEquals(0, monster.getStats().EVs().get(ATTACK)), () ->
            assertEquals(0, monster.getStats().EVs().get(DEFENSE)), () ->
            assertEquals(0, monster.getStats().EVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(0, monster.getStats().EVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(0, monster.getStats().EVs().get(SPEED))
        );

        assertAll(() ->
            assertEquals(0, monster.getStats().IVs().get(HEALTH)), () ->
            assertEquals(0, monster.getStats().IVs().get(ATTACK)), () ->
            assertEquals(0, monster.getStats().IVs().get(DEFENSE)), () ->
            assertEquals(0, monster.getStats().IVs().get(SPECIAL_ATTACK)), () ->
            assertEquals(0, monster.getStats().IVs().get(SPECIAL_DEFENSE)), () ->
            assertEquals(0, monster.getStats().IVs().get(SPEED))
        );
    }
}
