import io.studentlaptop.monsters.monster.species.SpeciesInfo;

void main() {
    for (SpeciesInfo s : SpeciesInfo.values()) {
        IO.println("//" + s.name() + "_TYPING");
        IO.println('{' + '[' + '"' + "NORMAL" + '"' + ',' + '"' + "NORMAL" + ']' + '}');
    }
}
