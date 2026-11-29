package io.studentlaptop.monsters.monster;

import io.studentlaptop.monsters.item.ItemInfo;
import io.studentlaptop.monsters.monster.moveset.Moveset;
import io.studentlaptop.monsters.monster.stats.BattleStats;
import io.studentlaptop.monsters.monster.stats.Stats;
import io.studentlaptop.monsters.monster.status.Status;

import java.util.EnumMap;
import java.util.random.RandomGenerator;

import static io.studentlaptop.monsters.monster.stats.BattleStats.*;

public class Monster {
    private String name;
    private final Moveset moveset;
    private int level;
    private int dv;
    private Status status;
    private Typing typing;
    private int dexNum;
    private SpeciesInfo species;
    private int friendship;
    private ItemInfo item;

    private final Stats stats;

    public Monster(SpeciesInfo species) {
        this.species = species;
        this.stats = new Stats(this);
        this.name = species.toString();
        this.typing = species.getTyping();
        this.moveset = new Moveset(/*species, level*/); // TODO: instantiate with first learnable move via MoveSet.Builder
        this.dexNum = species.getDexNum();
        this.level = 1;
        status = null;
        item = null;
        friendship = 0;
    }

    /*public Monster(int health, int attack, int defense, int special, int speed, int level, Moveset moveset, int dv) {
        this.health = health;
        this.attack = attack;
        this.defense = defense;
        this.special = special;
        this.speed = speed;
        this.level = level;
        this.moveset = moveset;
        this.dv = dv;
        status = null;
        item = null;
        friendship = 0;
    }*/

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
        this.level = level;
    }

    public Moveset getMoveset() {
        return moveset;
    }

    public Stats getStats() {
        return stats;
    }

    public int getDv() {
        return dv;
    }

    public void setDv(int dv) {
        this.dv = dv;
    }

    public Typing getTyping() {
        return typing;
    }

    public void setRandomDv() {
        RandomGenerator rng = RandomGenerator.of("L64X128MixRandom");
        this.dv = rng.nextInt(0, 25);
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
