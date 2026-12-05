package io.studentlaptop.monsters.monster.status.statuses;

import io.studentlaptop.monsters.monster.Monster;
import io.studentlaptop.monsters.monster.status.Status;

import static io.studentlaptop.monsters.monster.stats.Stat.HEALTH;

public class Confusion extends Status {
    private static final String NAME = "Confusion";

    Confusion() {
        super();
    }

    @Override
    public String getName() {
        return NAME;
    }

    @Override
    public void behavior(Monster monster) {
        int recoverChance = recoverChance(1, 3);

        if (recoverChance == 3) {
            monster.setStatus(null);
        }
        monster.getStats().battleStats()
            .set(HEALTH,
                monster.getStats().battleStats().get(HEALTH) / 6);
    }
}
