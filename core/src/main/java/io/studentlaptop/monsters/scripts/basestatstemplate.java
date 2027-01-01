import io.studentlaptop.monsters.monster.species.basestats.BaseStats;
import io.studentlaptop.monsters.monster.stats.Stat;

void main() {
    // NOTE: says filepath is invalid. will have to look into that
    for (var b : BaseStats.values()) {
        IO.println();
        IO.println("//" + b.name());


        for (var s : Stat.values) {
            if (s.equals(Stat.HEALTH)) {
                IO.print('{');
            }
            IO.print('"' + s.name() + '"' + ':');
            IO.print('"' + Integer.toString(1) + '"');

            if (s.equals(Stat.SPECIAL_DEFENSE)) {
                IO.print('}');
            } else {
                IO.print(',');
            }
        }
    }
}
