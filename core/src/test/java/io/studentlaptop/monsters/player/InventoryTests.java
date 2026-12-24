package io.studentlaptop.monsters.player;

import io.studentlaptop.monsters.item.ItemInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static io.studentlaptop.monsters.item.ItemInfo.*;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryTests {
    Inventory inventory;

    @BeforeEach
    public void init(){
        inventory = new Inventory();
    }

    @Test
    public void givenNonEmptyInventory_WhenEntrySetCalledWithItemsEnumPassed_ThenIterateOnlyItems() {
        inventory.add(ANTIDOTE);
        inventory.add(AWAKENING);
        inventory.add(BERRY);

        Set<ItemInfo> iteratorTest = new HashSet<>();

        for (var entry : inventory.entrySet(Category.ITEMS)) {
            iteratorTest.add(entry.getKey());
        }

        assertTrue(iteratorTest.contains(ANTIDOTE));
        assertTrue(iteratorTest.contains(AWAKENING));
        assertFalse(iteratorTest.contains(BERRY));
    }

    @Test
    public void givenNonEmptyInventory_WhenEntrySetCalled_ThenIterateEntireInventory() {
        inventory.add(ANTIDOTE);
        inventory.add(AWAKENING);
        inventory.add(BERRY);

        Set<ItemInfo> iteratorTest = new HashSet<>();

        for (var entry : inventory.entrySet()) {
            iteratorTest.add(entry.getKey());
        }

        assertTrue(iteratorTest.contains(ANTIDOTE));
        assertTrue(iteratorTest.contains(AWAKENING));
        assertTrue(iteratorTest.contains(BERRY));
    }

    @Test
    public void givenInventoryWithThreePotions_WhenGetCalledWithPotionEnumPassed_ThenReturnThree() {
        inventory.add(ANTIDOTE);
        inventory.add(ANTIDOTE);
        inventory.add(ANTIDOTE);
        assertEquals(3, inventory.get(ANTIDOTE));

        inventory.clear();

        inventory.add(ANTIDOTE, 3);
        assertEquals(3, inventory.get(ANTIDOTE));
    }

    @Test
    public void givenNewInventory_WhenConstructedWithEnumMap_ThenCreateNewInventory() {
        EnumMap<ItemInfo, Integer> enumMap = new EnumMap<>(ItemInfo.class);
        enumMap.put(ANTIDOTE, 1);
        inventory = new Inventory(enumMap);

        assertTrue(inventory.containsKey(ANTIDOTE));
    }

    @Test
    public void givenNewInventory_WhenConstructedWithInventory_ThenCreateNewInventory() {
        Inventory inv = new Inventory();
        inv.put(ANTIDOTE, 1);
        inventory = new Inventory(inv);

        assertTrue(inventory.containsKey(ANTIDOTE));
    }

    @Test
    public void givenNewInventory_WhenConstructedWithHashMap_ThenCreateNewInventory() {
        Map<ItemInfo, Integer> map = new HashMap<>();
        map.put(ANTIDOTE, 1);
        inventory = new Inventory(map);

        assertTrue(inventory.containsKey(ANTIDOTE));
    }

    @Test
    public void givenNewInventory_WhenConstructedWithEmptyMap_ThenThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Inventory(new HashMap<>()));
    }
}
