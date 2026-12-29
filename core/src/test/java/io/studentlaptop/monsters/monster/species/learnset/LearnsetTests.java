package io.studentlaptop.monsters.monster.species.learnset;

import io.studentlaptop.monsters.monster.Monster;
import io.studentlaptop.monsters.monster.move.MoveInfo;
import io.studentlaptop.monsters.monster.species.SpeciesInfo;
import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class LearnsetTests {
    private static final int REQ_LENGTH = 4;

    @Test
    public void MonsterMoveSetInitializationPrototype(){
        Monster monster = new Monster(SpeciesInfo.VENUSAUR, 7);
        var learnset = monster.getSpecies().getLearnset().getLevelUpLearnset();

        //monster.getMoveset().add(learnset.get(monster.getLevel())[0].create());

        int headMapKey = learnset.floorKey(monster.getLevel()) + 1;

        /*if (!learnset.containsKey(monster.getLevel())) {
            for (int i = monster.getLevel(); learnset.get(i) == null; i--) {
                if (learnset.containsKey(i - 1)) {
                    headMapKey = i;
                }
            }
        } else {
            headMapKey = monster.getLevel();
        } made obsolete by floorKey()*/

        Deque<MoveInfo[]> learnQueue = new ArrayDeque<>();
        int i = 0;
        for (var entry : learnset.headMap(headMapKey).reversed().entrySet()) {
            if (i < REQ_LENGTH) {
                String key = entry.getKey().toString();
                String value = Arrays.toString(entry.getValue());
                IO.println(key + " " + value);
                learnQueue.offer(entry.getValue());
                i++;
                continue;
            }
            break;
        }

        while (!learnQueue.isEmpty()) {
            MoveInfo[] learnable = learnQueue.poll();
            if (learnable.length == 1) {
                monster.getMoveset().add(learnable[0].create());
            } else {
                for (MoveInfo moveInfo : learnable) {
                    if (monster.getMoveset().contains(moveInfo)) {
                        continue;
                    }
                    monster.getMoveset().add(moveInfo.create());
                }
            }
        }
        IO.println("Monster moves: " + Arrays.toString(monster.getMoveset().toArray()));
    }
}
