package io.studentlaptop.monsters.player;

import io.studentlaptop.monsters.item.ItemInfo;

import java.util.AbstractMap;
import java.util.EnumMap;
import java.util.Set;

public class Inventory {
    private static final int ITEM_MAX = 99;
    private final EnumMap<ItemInfo, Integer> items;
    private final EnumMap<ItemInfo, Integer> keyItems;
    private final EnumMap<ItemInfo, Integer> pokeBalls;
    private final EnumMap<ItemInfo, Integer> tmAndHm;
    private final EnumMap<ItemInfo, Integer> berries;

    public Inventory() {
        items = new EnumMap<>(ItemInfo.class);
        keyItems = new EnumMap<>(ItemInfo.class);
        pokeBalls = new EnumMap<>(ItemInfo.class);
        tmAndHm = new EnumMap<>(ItemInfo.class);
        berries = new EnumMap<>(ItemInfo.class);
    }

    public boolean put(ItemInfo item) {
        EnumMap<ItemInfo, Integer> slot = inventorySlotForItem(item);
        if (!containsItem(item)) {
            slot.put(item, 1);
            return true;
        }
        if (slot.get(item) < ITEM_MAX) {
            slot.put(item, 1);
            return true;
        }
        return false;
    }

    public boolean put(ItemInfo item, int amount) {
        EnumMap<ItemInfo, Integer> slot = inventorySlotForItem(item);
        if (!containsItem(item) && amount <= ITEM_MAX) {
            slot.put(item, amount);
            return true;
        }
        if (slot.get(item) + amount <= ITEM_MAX) {
            slot.put(item, amount);
            return true;
        }
        return false;
    }

    public boolean containsItem(ItemInfo item) {
        EnumMap<ItemInfo, Integer> slot = inventorySlotForItem(item);
        return slot.containsKey(item);
    }

    private EnumMap<ItemInfo, Integer> inventorySlotForItem(ItemInfo item) {
        return switch (item.getCategory()) {
            case ITEMS -> items;
            case KEY_ITEMS -> keyItems;
            case POKE_BALLS -> pokeBalls;
            case TM_AND_HM -> tmAndHm;
            case BERRIES -> berries;
        };
    }
}
