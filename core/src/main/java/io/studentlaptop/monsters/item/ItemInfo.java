package io.studentlaptop.monsters.item;

import io.studentlaptop.monsters.monster.Evolution;
import io.studentlaptop.monsters.monster.Monster;
import io.studentlaptop.monsters.monster.move.Move;
import io.studentlaptop.monsters.monster.stats.BattleStats;
import io.studentlaptop.monsters.monster.stats.Stat;
import io.studentlaptop.monsters.monster.status.statuses.*;

public enum ItemInfo {
    AMULET_COIN(new Builder()
        .price(100)) {
        @Override
        public void effect() {
            // TODO: program prize money mechanic
        }
    },
    ANTIDOTE(new Builder()
        .price(100)) {
        @Override
        public boolean effectCondition(Monster monster) {
            if (monster.getStatus() instanceof Poison) {
                return true;
            } else {
                IO.println(monster.getName() + " is not poisoned.");
                return false;
            }
        }
        @Override
        public void effect(Monster monster) {
            monster.setStatus(null);
            IO.println(monster.getName() + " is cured!");
        }
    },
    AWAKENING(new Builder()
        .price(250)) {
        @Override
        public boolean effectCondition(Monster monster) {
            if (monster.getStatus() instanceof Sleep) {
                return true;
            } else {
                IO.println(monster.getName() + " is not asleep.");
                return false;
            }
        }

        @Override
        public void effect(Monster monster) {
            monster.setStatus(null);
            IO.println(monster.getName() + " is awake!");
        }
    },
    BROKEN_KEY(new Builder()
        .category(Category.KEY_ITEMS))
    ,
    BERRY(new Builder()
        .price(10)
        .category(Category.BERRIES)) {
        @Override
        public boolean effectCondition(Monster monster) {
            return ItemInfoUtils.healCondition(monster);
        }

        @Override
        public void effect(Monster monster) {
            ItemInfoUtils.healEffect(monster, 10);
        }

        @Override
        public boolean battleHeldCondition(Monster monster) {
            BattleStats stats = monster.getStats().battleStats();
            int currentHealth = stats.get(Stat.HEALTH);
            int maxHealth = stats.get(BattleStats.MaxHealth.MAX_HEALTH);

            return currentHealth <= (maxHealth / 2);
        }
    },
    FIRE_STONE(new Builder()
        .price(2100)) {
        @Override
        public boolean effectCondition(Monster monster) {
            return ItemInfoUtils.evolutionCondition(monster, this);
        }

        @Override
        public void effect(Monster monster) {
            Evolution.tryEvolve(monster, this);
        }
    },
    WATER_STONE(new Builder()
        .price(2100)) {
        @Override
        public boolean effectCondition(Monster monster) {
            return ItemInfoUtils.evolutionCondition(monster, this);
        }

        @Override
        public void effect(Monster monster) {
            Evolution.tryEvolve(monster, this);
        }
    },
    LIGHTNING_STONE(new Builder()
        .price(2100)) {
        @Override
        public boolean effectCondition(Monster monster) {
            return ItemInfoUtils.evolutionCondition(monster, this);
        }

        @Override
        public void effect(Monster monster) {
            Evolution.tryEvolve(monster, this);
        }
    },
    GOLD_BERRY(new Builder()
        .price(10)
        .category(Category.BERRIES)) {
        @Override
        public boolean effectCondition(Monster monster) {
            return ItemInfoUtils.healCondition(monster);
        }

        @Override
        public void effect(Monster monster) {
            ItemInfoUtils.healEffect(monster, 30);
        }

        @Override
        public boolean battleHeldCondition(Monster monster) {
            BattleStats stats = monster.getStats().battleStats();
            int currentHealth = stats.get(Stat.HEALTH);
            int maxHealth = stats.get(BattleStats.MaxHealth.MAX_HEALTH);

            return currentHealth <= (maxHealth / 2);
        }
    },
    ICE_BERRY(new Builder()
        .price(10)
        .category(Category.BERRIES)) {
        @Override
        public boolean effectCondition(Monster monster) {
            if (monster.getStatus() instanceof Burn) {
                return true;
            } else {
                IO.println(monster.getName() + " is not burned.");
                return false;
            }
        }

        @Override
        public void effect(Monster monster) {
            if (monster.getStatus() instanceof Burn) { // TODO: change monster status to a Status object with a parameter for a Statuses Enum
                monster.setStatus(null);
                IO.println(monster.getName() + " is no longer burned!");
            }
        }

        @Override
        public boolean battleHeldCondition(Monster monster) {
            return monster.getStatus() instanceof Burn;
        }
    },
    MINT_BERRY(new Builder()
        .price(10)
        .category(Category.BERRIES)) {
        @Override
        public boolean effectCondition(Monster monster) {
            if (monster.getStatus() instanceof Sleep) {
                return true;
            } else {
                IO.println(monster.getName() + " is not asleep.");
                return false;
            }
        }

        @Override
        public void effect(Monster monster) {
                monster.setStatus(null);
                IO.println(monster.getName() + " is awake!");
        }

        @Override
        public boolean battleHeldCondition(Monster monster) {
            return monster.getStatus() instanceof Sleep;
        }
    },
    MIRACLE_BERRY(new Builder()
        .price(10)
        .category(Category.BERRIES)) {
        @Override
        public boolean effectCondition(Monster monster) {
            if (monster.getStatus() != null) {
                return true;
            } else {
                IO.println(monster.getName() + " does not have a status.");
                return false;
            }
        }
        @Override
        public void effect(Monster monster) {
            if (monster.getStatus() != null) {
                monster.setStatus(null);
                IO.println(monster.getName() + " is cured!"); // TODO: maybe detect which specific status is cured
            }
        }

        @Override
        public boolean battleHeldCondition(Monster monster) {
            return monster.getStatus() != null;
        }
    },
    MYSTERY_BERRY(new Builder()
        .price(10)
        .category(Category.BERRIES)) {
        Move move = null;
        boolean isReadyToUseWhileHeld = false;

        @Override
        public boolean effectCondition(Monster monster) {
            for (Move move : monster.getMoveset()) {
                if (move == null) {
                    continue;
                }
                if (move.getPowerPoints() == 0) {
                    return true;
                }
            }
            IO.println(monster.getName() + "'s moves are at max PP.");
            return false;
        }

        public void effect(Monster monster) {
            if (isReadyToUseWhileHeld) {
                effect();
                isReadyToUseWhileHeld = false;
                return;
            }
            /*
            open monster moves and select a move.
            Assign this.move as the picked move, then call effect()
             */
        }

        @Override
        public void effect() {
            int currentPP = move.getPowerPoints();
            int maxPP = move.getMaxPowerPoints();

            move.setPowerPoints(currentPP + 5);

            if (currentPP <= maxPP - 5) {
                IO.println(move.getName() + "'s PP restored by 5!");
            } else {
                IO.println(move.getName() + "'s PP restored by " + (maxPP - currentPP) + "!");
            }

            move = null;
        }

        @Override
        public boolean battleHeldCondition(Monster monster) {
            for (Move move : monster.getMoveset()) {
                if (move == null) {
                    continue;
                }
                if (move.getPowerPoints() == 0) {
                    this.move = move;
                    isReadyToUseWhileHeld = true;
                    return true;
                }
            }
            return false;
        }
    },
    BURNT_BERRY(new Builder()
        .price(10)
        .category(Category.BERRIES)) {
        @Override
        public boolean effectCondition(Monster monster) {
            if (monster.getStatus() instanceof Freeze) {
                return true;
            } else {
                IO.println(monster.getName() + " is not frozen.");
                return false;
            }
        }

        @Override
        public void effect(Monster monster) {
            monster.setStatus(null);
            IO.println(monster.getName() + " thawed out!");
        }

        @Override
        public boolean battleHeldCondition(Monster monster) {
            return monster.getStatus() instanceof Freeze;
        }
    },
    PRZ_CURE_BERRY(new Builder()
        .price(10)
        .category(Category.BERRIES)) {
        @Override
        public boolean effectCondition(Monster monster) {
            if (monster.getStatus() instanceof Paralyze) {
                return true;
            } else {
                IO.println(monster.getName() + " is not paralyzed.");
                return false;
            }
        }

        @Override
        public void effect(Monster monster) {
            if (monster.getStatus() instanceof Paralyze) {
                monster.setStatus(null);
                IO.println(monster.getName() + " is no longer paralyzed!");
            }
        }

        @Override
        public boolean battleHeldCondition(Monster monster) {
            return monster.getStatus() instanceof Paralyze;
        }
    },
    PSN_CURE_BERRY(new Builder()
        .price(10)
        .category(Category.BERRIES)) {
        @Override
        public boolean effectCondition(Monster monster) {
            if (monster.getStatus() instanceof Poison) {
                return true;
            } else {
                IO.println(monster.getName() + " is not poisoned.");
                return false;
            }
        }

        @Override
        public void effect(Monster monster) {
            if (monster.getStatus() instanceof Poison) {
                monster.setStatus(null);
                IO.println(monster.getName() + " is cured!");
            }
        }

        @Override
        public boolean battleHeldCondition(Monster monster) {
            return monster.getStatus() instanceof Poison;
        }
    },
    RARE_CANDY(new Builder()
        .price(4800)) {
        @Override
        public boolean effectCondition(Monster monster) {
            return monster.canLevelUp();
        }

        @Override
        public void effect(Monster monster) {
            monster.setLevel(monster.getLevel() + 1);
            IO.println(monster.getName() + " leveled up to " + monster.getLevel() + '!');
            // TODO: display stat gains

            Evolution.tryEvolve(monster);
        }
    },
    ;

    private final int price;
    private final String texturePath;
    private final String description;
    private final Category category;

    ItemInfo(Builder builder) {
        this.price = builder.price;
        this.category = builder.category;
        this.texturePath = builder.texturePath;
        this.description = builder.description;
    }

    public void effect() {}
    public void effect(Monster monster) {}
    public boolean effectCondition(Monster monster) {return false;}
    public void heldEffect(Monster monster) {}
    public boolean battleHeldCondition(Monster monster) {return false;}

    public int getPrice() {
        return price;
    }

    public String getTexturePath() {
        return texturePath;
    }
    public String getDescription() {
        return description;
    }

    public Category getCategory() {
        if (category == null) {
            return Category.ITEMS;
        }
        return category;
    }

    private static class Builder {
        private int price = 0;
        private Category category;
        private String texturePath;
        private String description;

        private Builder price(int price) {
            this.price = price;
            return this;
        }

        private Builder category(Category category) {
            this.category = category;
            return this;
        }

        private Builder texturePath(String texturePath) {
            this.texturePath = texturePath;
            return this;
        }

        private Builder description(String description) {
            this.description = description;
            return this;
        }
    }

    public enum Category {
        ITEMS,
        KEY_ITEMS,
        POKE_BALLS,
        TM_AND_HM,
        BERRIES,
    }
}
