package io.studentlaptop.monsters.monster.status.statuses;

import io.studentlaptop.monsters.monster.Monster;
import io.studentlaptop.monsters.monster.status.Status;

import static io.studentlaptop.monsters.monster.stats.Stat.HEALTH;

public class Freeze extends Status {
    private static final String NAME = "Freeze";

    Freeze() {
        super();
    }

    @Override
    public String getName() {
        return NAME;
    }

    @Override
    public void behavior(Monster monster) {
        monster.getStats().battleStats()
            .set(HEALTH,
                monster.getStats().battleStats().get(HEALTH) / 3);
    }
}
