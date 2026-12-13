package io.studentlaptop.monsters.monster;

import io.studentlaptop.monsters.item.ItemInfo;
import io.studentlaptop.monsters.monster.moveset.Moveset;
import io.studentlaptop.monsters.monster.stats.*;
import io.studentlaptop.monsters.monster.status.Status;

public class Monster {
    private static final int MAX_LEVEL = 100;
    private String name;
    private final Moveset moveset;
    private int level;
    private Status status;
    private final Typing typing;
    private final int dexNum;
    private SpeciesInfo species;
    private int friendship;
    private ItemInfo item;

    private final StatData statData;

    public Monster(SpeciesInfo species, int level) {
        this.species = species;
        this.statData = new StatData(this);
        this.level = level;
        MonsterUtils.setCalculatedStats(this);
        this.name = species.toString();
        this.typing = species.getTyping();
        this.moveset = new Moveset(/*species, level*/); // TODO: instantiate with first learnable move via MoveSet.Builder
        this.dexNum = species.getDexNum();
        status = null;
        item = null;
        friendship = 0;
    }

    /* TODO: maybe create a constructor for evolving monsters. Some fields are final and may require constructing
    another monster */

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level <= 0) {
            this.level = 1;
            MonsterUtils.setCalculatedStats(this);
        }
        if (level <= MAX_LEVEL) {
            this.level = level;
            MonsterUtils.setCalculatedStats(this);
        }
    }

    public boolean levelUp() {
        if (level < MAX_LEVEL) {
            setLevel(level + 1);
            return true;
        }
        return false;
    }

    public Moveset getMoveset() {
        return moveset;
    }

    public StatData getStats() {
        return statData;
    }

    public Typing getTyping() {
        return typing;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public int getDexNum() {
        return dexNum;
    }

    public SpeciesInfo getSpecies() {
        return species;
    }

    public void setSpecies(SpeciesInfo species) {
        this.species = species;
    }

    public ItemInfo getItem() {
        return item;
    }

    public void setItem(ItemInfo item) {
        this.item = item;
    }

    public ItemInfo useItem() {
        if (item == null) {
            return null;
        }

        var usedItem = item;
        item.battleHeldEffect(this);
        item = null;
        return usedItem;
    }

    public int getFriendship() {
        return friendship;
    }
    public void setFriendship(int friendship) {
        this.friendship = friendship;
    }

    /* check if evolvable (separate method or something. If so, put the if statements in that method)
       then play the evolve scene.
       if the evolution scene was not cancelled, only then call an evolve() method.
       Don't evolve during battle*/
    public void evolve() {
        if (species.getEvolution(this) != null) {
            if (name.equals(species.toString())) {
                setName(species.getEvolution(this).toString());
            }
            setSpecies(species.getEvolution(this));
        }
    }

    public void evolve(ItemInfo item) {
        if (species.getEvolution(this, item) != null) {
            if (name.equals(species.toString())) {
                setName(species.getEvolution(this, item).toString());
            }
            setSpecies(species.getEvolution(this, item));
        }
    }

    @Override
    public String toString() {
        return this.name;
    }
}
