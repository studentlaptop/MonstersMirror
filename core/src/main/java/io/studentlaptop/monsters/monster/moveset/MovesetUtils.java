package io.studentlaptop.monsters.monster.moveset;

import io.studentlaptop.monsters.interfaces.ValidateLength;
import io.studentlaptop.monsters.monster.move.Move;
import io.studentlaptop.monsters.monster.move.MoveInfo;
import io.studentlaptop.monsters.monster.species.SpeciesInfo;
import io.studentlaptop.monsters.monster.species.learnset.Learnset;

import java.util.*;

import static io.studentlaptop.monsters.monster.moveset.Moveset.REQ_LENGTH;

public class MovesetUtils {
    static ValidateLength<Move> length = (c, length) -> {
        if (c.size() > length) {
            throw new IllegalArgumentException("Moveset length out of range");
        }
    };

    static void validateNoDuplicates(Collection<Move> c) {
        Set<MoveInfo> duplicateCheck = new HashSet<>();
        for (Move move : c) {
            if (move == null) {
                continue;
            }
            if (!duplicateCheck.add(move.getInfo())) {
                throw new IllegalArgumentException("Duplicate move: " + move.getName());
            }
        }
    }

    static Moveset initMoves(SpeciesInfo species, int level) {
        var moveset = new Moveset();
        var learnset = species.getLearnset().getLevelUpLearnset();
        int headMapKey = learnset.floorKey(level) + 1;
        Deque<MoveInfo[]> learnQueue = new ArrayDeque<>();

        int i = 0;
        for (var entry : learnset.headMap(headMapKey).reversed().entrySet()) {
            if (i < REQ_LENGTH) {
                learnQueue.offer(entry.getValue());
                i++;
                continue;
            }
            break;
        }

        while (!learnQueue.isEmpty()) {
            MoveInfo[] learnable = learnQueue.poll();
            if (learnable.length == 1) {
                moveset.add(learnable[0].create());
            } else {
                for (MoveInfo moveInfo : learnable) {
                    if (moveset.contains(moveInfo)) {
                        continue;
                    }
                    moveset.add(moveInfo.create());
                }
            }
        }
        return moveset;
    }
}
