package io.studentlaptop.monsters.item;

import io.studentlaptop.monsters.monster.Monster;
import io.studentlaptop.monsters.monster.species.SpeciesInfo;
import io.studentlaptop.monsters.monster.move.Move;
import io.studentlaptop.monsters.monster.move.MoveInfo;
import io.studentlaptop.monsters.monster.stats.Stat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HeldItemConditionTests {
    Monster monster;
    ItemInfo item;

    @BeforeEach
    public void init() {
        monster = new Monster(SpeciesInfo.BULBASAUR, 1);
        item = null;
    }

    @Test
    public void givenMonsterHoldingBerryWhoseHealthIsAtOrBelowHalf_WhenBattleHeldEffectConditionIsCalled_ThenReturnsTrue(){
        item = ItemInfo.BERRY;
        monster.setItem(item);
        int healthBeforeItemUse = monster.getStats().battleStats().get(Stat.HEALTH);

        monster.getStats().battleStats().set(Stat.HEALTH, healthBeforeItemUse / 2);

        assertTrue(item.battleHeldCondition(monster));
    }

    @Test
    public void givenMonsterHoldingBerryWhoseHealthIsAboveHalf_WhenBattleHeldEffectConditionIsCalled_ThenReturnsFalse() {
        item = ItemInfo.BERRY;
        monster.setItem(item);

        assertFalse(item.battleHeldCondition(monster));
    }

    @Test
    public void givenMonsterHoldingMysteryBerryWithAMoveAtZeroPP_WhenBattleHeldEffectConditionIsCalled_ThenReturnTrue() {
        item = ItemInfo.MYSTERY_BERRY;
        monster.setItem(item);
        monster.getMoveset().add(MoveInfo.ABSORB.create());
        Move move = monster.getMoveset().getFirst();

        move.setPowerPoints(0);

        assertTrue(item.battleHeldCondition(monster));
    }
}
