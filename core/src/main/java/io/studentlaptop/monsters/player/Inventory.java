package io.studentlaptop.monsters.player;

import io.studentlaptop.monsters.item.ItemInfo;
import org.jspecify.annotations.NonNull;

import java.util.*;

public class Inventory extends AbstractMap<ItemInfo, Integer> {
    private static final int MAX_QUANTITY = 99;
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

    public Inventory(Map<ItemInfo, Integer> m) {
        if (m.isEmpty()) {
            throw new IllegalArgumentException("Specified Map is empty");
        }
        items = new EnumMap<>(ItemInfo.class);
        keyItems = new EnumMap<>(ItemInfo.class);
        pokeBalls = new EnumMap<>(ItemInfo.class);
        tmAndHm = new EnumMap<>(ItemInfo.class);
        berries = new EnumMap<>(ItemInfo.class);
        this.putAll(m);
    }

    @Override
    @NonNull
    public Set<Entry<ItemInfo, Integer>> entrySet() {
        Set<Entry<ItemInfo, Integer>> inventoryEntries = new HashSet<>();

        for (ItemInfo.Category category : ItemInfo.Category.values()) {
            inventoryEntries.addAll(entrySet(category));
        }
        return inventoryEntries;
    }

    public Set<Entry<ItemInfo, Integer>> entrySet(ItemInfo.Category category) {
        return Set.copyOf(
            switch(category) {
                case ITEMS -> items.entrySet();
                case KEY_ITEMS -> keyItems.entrySet();
                case POKE_BALLS -> pokeBalls.entrySet();
                case TM_AND_HM -> tmAndHm.entrySet();
                case BERRIES -> berries.entrySet();
            }
        );
    }

    @Override
    public Integer put(ItemInfo item, Integer amount) {
        var slot = inventorySlotForItem(item);
        return slot.put(item, amount);
    }

    @Override
    public void putAll(Map<? extends ItemInfo, ? extends Integer> m) {
        for (var entry : m.entrySet()) {
            this.put(entry.getKey(), entry.getValue());
        }
    }

    @Override
    public void clear() {
        items.clear();
        keyItems.clear();
        pokeBalls.clear();
        tmAndHm.clear();
        berries.clear();
    }

    public boolean add(ItemInfo item) {
        var slot = inventorySlotForItem(item);

        if (!containsKey(item)) {
            slot.put(item, 1);
            return true;
        }
        if (slot.get(item) < MAX_QUANTITY) {
            slot.put(item, slot.get(item) + 1);
            return true;
        }
        return false;
    }

    public boolean add(ItemInfo item, int amount) {
        var slot = inventorySlotForItem(item);

        if (!containsKey(item) && amount <= MAX_QUANTITY) {
            slot.put(item, amount);
            return true;
        }
        if (slot.get(item) + amount <= MAX_QUANTITY) {
            slot.put(item, slot.get(item) + amount);
            return true;
        }
        return false;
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
