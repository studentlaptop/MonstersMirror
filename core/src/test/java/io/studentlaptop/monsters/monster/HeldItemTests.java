package io.studentlaptop.monsters.monster;

import io.studentlaptop.monsters.item.ItemInfo;
import io.studentlaptop.monsters.monster.move.Move;
import io.studentlaptop.monsters.monster.move.MoveInfo;
import io.studentlaptop.monsters.monster.stats.BattleStats;
import io.studentlaptop.monsters.monster.stats.Stat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HeldItemTests {
    Monster monster;
    ItemInfo item;

    @BeforeEach
    public void init() {
        monster = new Monster(SpeciesInfo.BULBASAUR, 1);
        item = null;
    }

    @Test
    public void givenMonsterHoldingBerryWhoseHealthIsAtHalf_WhenUseItemIsCalled_ThenRestoreHealthAndConsumeBerry(){
        item = ItemInfo.BERRY;
        monster.setItem(item);
        int health = monster.getStats().battleStats().get(Stat.HEALTH);
        int maxHealth = monster.getStats().battleStats().get(BattleStats.MaxHealth.MAX_HEALTH);

        monster.getStats().battleStats().set(Stat.HEALTH, health / 2);
        monster.useItem();
        int healthAfterItemUse = monster.getStats().battleStats().get(Stat.HEALTH);

        assertTrue(healthAfterItemUse > maxHealth / 2);
        assertNull(monster.getItem());
    }

    @Test
    public void givenMonsterHoldingBerryWhoseHealthIsBelowHalf_WhenUseItemIsCalled_ThenRestoreHealthAndConsumeBerry() {
        item = ItemInfo.BERRY;
        monster.setItem(item);

        monster.getStats().battleStats().set(Stat.HEALTH, 1);
        monster.useItem();
        int healthAfterItemUse = monster.getStats().battleStats().get(Stat.HEALTH);

        assertTrue(healthAfterItemUse > 1);
        assertNull(monster.getItem());
    }

    @Test
    public void givenMonsterHoldingBerryWhoseHealthIsAboveHalf_WhenUseItemIsCalled_ThenBerryIsNotConsumed() {
        item = ItemInfo.BERRY;

        monster.setItem(item);
        monster.useItem();

        assertSame(monster.getItem(), item);
    }

    @Test
    public void givenMonsterHoldingMysteryBerryWithAMoveAtZeroPP_WhenUseItemIsCalled_ThenRestorePPAndConsumeMysteryBerry() {
        item = ItemInfo.MYSTERY_BERRY;
        monster.setItem(item);
        monster.getMoveset().set(0, MoveInfo.ABSORB.create());
        Move move = monster.getMoveset().getFirst();

        move.setPowerPoints(0);
        monster.useItem();

        assertTrue(move.getPowerPoints() > 0);
        assertNull(monster.getItem());
    }
}
