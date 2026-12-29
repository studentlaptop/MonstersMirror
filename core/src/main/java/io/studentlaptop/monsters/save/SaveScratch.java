package io.studentlaptop.monsters.save;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonWriter;
import io.studentlaptop.monsters.item.ItemInfo;
import io.studentlaptop.monsters.monster.Monster;
import io.studentlaptop.monsters.monster.move.MoveInfo;
import io.studentlaptop.monsters.monster.species.SpeciesInfo;
import io.studentlaptop.monsters.monster.species.learnset.Learnset;
import io.studentlaptop.monsters.player.Player;

import java.util.Arrays;
import java.util.TreeMap;

public class SaveScratch {

    public static String savePlayer(Json json, Player player){
        return json.toJson(player);
    }
    public static String saveLearnset(Json json, TreeMap<Integer, MoveInfo[]> learnset){return json.toJson(learnset);}

    public static void main() {
        Json json = new Json();
        json.setOutputType(JsonWriter.OutputType.json);

        Player player = new Player("Noah");
        player.getParty().set(0, new Monster(SpeciesInfo.BULBASAUR, 7));
        //player.getParty().add(new Monster(SpeciesInfo.EEVEE, 1));
        /*player.getInventory().add(ItemInfo.FIRE_STONE);
        player.getInventory().add(ItemInfo.FIRE_STONE);
        player.getInventory().add(ItemInfo.WATER_STONE);*/

        if (player.getInventory().containsKey(ItemInfo.FIRE_STONE)) {
            ItemInfo.FIRE_STONE.effect(player.getParty().get(1));
        }

        /*for (var learnset : Learnset.values()) {
            IO.println(learnset);
            for (var entry : learnset.getLevelUpLearnset().entrySet()) {
                IO.println(entry.getKey());
                IO.println(Arrays.toString(entry.getValue()));
            }
        }*/

        FileHandle saveFile = Gdx.files.local("save/data.json");
        FileHandle learnsetFile = Gdx.files.local("core/src/main/java/io/studentlaptop/monsters/monster/species/learnset/learnset.json");
        saveFile.writeString(SaveScratch.savePlayer(json, player), false);
        //for (var learnset : Learnset.values()) {
            //learnsetFile.writeString("//" + learnset.name() + '\n' + SaveScratch.saveLearnset(json, learnset.getLevelUpLearnset()) + '\n', true);
        //}

        //IO.println(json.prettyPrint(player));
        //IO.println(json.prettyPrint(Learnset.BULBASAUR_MOVES.getLevelUpLearnset()));
    }
}
