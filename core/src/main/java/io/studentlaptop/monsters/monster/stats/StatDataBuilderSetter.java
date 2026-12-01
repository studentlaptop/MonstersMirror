import io.studentlaptop.monsters.monster.Monster;
import io.studentlaptop.monsters.monster.SpeciesInfo;
import io.studentlaptop.monsters.monster.stats.StatData;

import static io.studentlaptop.monsters.monster.stats.StatType.EV;
import static io.studentlaptop.monsters.monster.stats.StatType.IV;

void main() {
    Monster monster = new Monster(SpeciesInfo.BULBASAUR);
    Monster monster2 = new Monster(SpeciesInfo.BULBASAUR);

    new StatData.Setter()
        .monster(monster)
        .statType(EV)
        .attack(300)
        .defense(500)
        .set()
        .statType(IV)
        .attack(100)
        .set()

        .monster(monster2)
        .statType(EV)
        .attack(1)
        .set()
    ;

    IO.println(monster.getEVs().getAttack());
    IO.println(monster.getEVs().getDefense());
    IO.println(monster.getIVs().getAttack());
    IO.println(monster2.getEVs().getAttack());
}
