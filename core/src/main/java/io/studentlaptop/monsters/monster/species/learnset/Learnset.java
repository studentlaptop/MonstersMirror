package io.studentlaptop.monsters.monster.species.learnset;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.IntMap;
import com.badlogic.gdx.utils.Json;
import io.studentlaptop.monsters.item.ItemInfo;
import io.studentlaptop.monsters.monster.move.MoveInfo;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.*;

public enum Learnset {
    BULBASAUR_MOVES,
    IVYSAUR_MOVES,
    VENUSAUR_MOVES,
    CHARMANDER_MOVES,
    CHARMELEON_MOVES,
    CHARIZARD_MOVES,
    SQUIRTLE_MOVES,
    WARTORTLE_MOVES,
    BLASTOISE_MOVES,
    CATERPIE_MOVES,
    METAPOD_MOVES,
    BUTTERFREE_MOVES,
    WEEDLE_MOVES,
    KAKUNA_MOVES,
    BEEDRILL_MOVES,
    PIDGEY_MOVES,
    PIDGEOTTO_MOVES,
    PIDGEOT_MOVES,
    RATTATA_MOVES,
    RATICATE_MOVES,
    SPEAROW_MOVES,
    FEAROW_MOVES,
    EKANS_MOVES,
    ARBOK_MOVES,
    PIKACHU_MOVES,
    RAICHU_MOVES,
    SANDSHREW_MOVES,
    SANDSLASH_MOVES,
    NIDORAN_FEMALE_MOVES,
    NIDORINA_MOVES,
    NIDOQUEEN_MOVES,
    NIDORAN_MALE_MOVES,
    NIDORINO_MOVES,
    NIDOKING_MOVES,
    CLEFAIRY_MOVES,
    CLEFABLE_MOVES,
    VULPIX_MOVES,
    NINETALES_MOVES,
    JIGGLYPUFF_MOVES,
    WIGGLYTUFF_MOVES,
    ZUBAT_MOVES,
    GOLBAT_MOVES,
    ODDISH_MOVES,
    GLOOM_MOVES,
    VILEPLUME_MOVES,
    PARAS_MOVES,
    PARASECT_MOVES,
    VENONAT_MOVES,
    VENOMOTH_MOVES,
    DIGLETT_MOVES,
    DUGTRIO_MOVES,
    MEOWTH_MOVES,
    PERSIAN_MOVES,
    PSYDUCK_MOVES,
    GOLDUCK_MOVES,
    MANKEY_MOVES,
    PRIMEAPE_MOVES,
    GROWLITHE_MOVES,
    ARCANINE_MOVES,
    POLIWAG_MOVES,
    POLIWHIRL_MOVES,
    POLIWRATH_MOVES,
    ABRA_MOVES,
    KADABRA_MOVES,
    ALAKAZAM_MOVES,
    MACHOP_MOVES,
    MACHOKE_MOVES,
    MACHAMP_MOVES,
    BELLSPROUT_MOVES,
    WEEPINBELL_MOVES,
    VICTREEBEL_MOVES,
    TENTACOOL_MOVES,
    TENTACRUEL_MOVES,
    GEODUDE_MOVES,
    GRAVELER_MOVES,
    GOLEM_MOVES,
    PONYTA_MOVES,
    RAPIDASH_MOVES,
    SLOWPOKE_MOVES,
    SLOWBRO_MOVES,
    MAGNEMITE_MOVES,
    MAGNETON_MOVES,
    FARFETCH_D_MOVES,
    DODUO_MOVES,
    DODRIO_MOVES,
    SEEL_MOVES,
    DEWGONG_MOVES,
    GRIMER_MOVES,
    MUK_MOVES,
    SHELLDER_MOVES,
    CLOYSTER_MOVES,
    GASTLY_MOVES,
    HAUNTER_MOVES,
    GENGAR_MOVES,
    ONIX_MOVES,
    DROWZEE_MOVES,
    HYPNO_MOVES,
    KRABBY_MOVES,
    KINGLER_MOVES,
    VOLTORB_MOVES,
    ELECTRODE_MOVES,
    EXEGGCUTE_MOVES,
    EXEGGUTOR_MOVES,
    CUBONE_MOVES,
    MAROWAK_MOVES,
    HITMONLEE_MOVES,
    HITMONCHAN_MOVES,
    LICKITUNG_MOVES,
    KOFFING_MOVES,
    WEEZING_MOVES,
    RHYHORN_MOVES,
    RHYDON_MOVES,
    CHANSEY_MOVES,
    TANGELA_MOVES,
    KANGASKHAN_MOVES,
    HORSEA_MOVES,
    SEADRA_MOVES,
    GOLDEEN_MOVES,
    SEAKING_MOVES,
    STARYU_MOVES,
    STARMIE_MOVES,
    MR_MIME_MOVES,
    SCYTHER_MOVES,
    JYNX_MOVES,
    ELECTABUZZ_MOVES,
    MAGMAR_MOVES,
    PINSIR_MOVES,
    TAUROS_MOVES,
    MAGIKARP_MOVES,
    GYARADOS_MOVES,
    LAPRAS_MOVES,
    DITTO_MOVES,
    EEVEE_MOVES,
    VAPOREON_MOVES,
    JOLTEON_MOVES,
    FLAREON_MOVES,
    PORYGON_MOVES,
    OMANYTE_MOVES,
    OMASTAR_MOVES,
    KABUTO_MOVES,
    KABUTOPS_MOVES,
    AERODACTYL_MOVES,
    SNORLAX_MOVES,
    ARTICUNO_MOVES,
    ZAPDOS_MOVES,
    MOLTRES_MOVES,
    DRATINI_MOVES,
    DRAGONAIR_MOVES,
    DRAGONITE_MOVES,
    MEWTWO_MOVES,
    MEW_MOVES,
    ;

    private static final Array<TreeMap<Integer, MoveInfo[]>> jsonLevelUpLearnsets = getJsonLevelUpLearnsets();
    public static final Learnset[] values = Learnset.values();

    static {
        for (Learnset learnset : values) {
            initLevelUpLearnset(learnset);
        }
    }
    private final TreeMap<Integer, MoveInfo[]> levelUpLearnset;
    private final EnumMap<ItemInfo, MoveInfo> tmAndHmLearnset;

    Learnset() {
        levelUpLearnset = new TreeMap<>();
        tmAndHmLearnset = new EnumMap<>(ItemInfo.class);
    }

    public TreeMap<Integer, MoveInfo[]> getLevelUpLearnset() {
        return levelUpLearnset;
    }

    private static Array<TreeMap<Integer, MoveInfo[]>> getJsonLevelUpLearnsets() {
        Json json = new Json();
        FileHandle levelUpJson;

        if (Gdx.app == null) {
            // path for headless use (unit tests, etc.)
            levelUpJson = new FileHandle(new File(Path.of("src/main/java/io/studentlaptop/monsters/monster/species/learnset/learnset.json").toAbsolutePath().toString()));
        } else {
            levelUpJson = new FileHandle(new File(Path.of("core/src/main/java/io/studentlaptop/monsters/monster/species/learnset/learnset.json").toAbsolutePath().toString()));
        }

        Array<TreeMap<Integer, MoveInfo[]>> jsonLearnsets = new Array<>();

        try (var reader = new BufferedReader(levelUpJson.reader("UTF-8"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty() && !line.startsWith("//") && !line.startsWith("{}")) {
                    @SuppressWarnings("unchecked")
                    IntMap<Array<String>> data = json.fromJson(IntMap.class, line);
                    TreeMap<Integer, MoveInfo[]> learnset = new TreeMap<>();

                    for (var entry : data.entries()) {
                        int key = entry.key;
                        Array<String> oldValue = entry.value;
                        MoveInfo[] newValue = new MoveInfo[oldValue.size];

                        for (int i = 0; i < newValue.length; i++) {
                            newValue[i] = MoveInfo.valueOf(oldValue.get(i));
                        }
                        learnset.put(key, newValue);
                    }
                    jsonLearnsets.add(learnset);
                }
            }
        } catch (IOException e) {
            Gdx.app.error("JsonParser", "Error reading level up learnset file", e);
        }
        return jsonLearnsets;
    }

    private static void initLevelUpLearnset(Learnset learnsetEnum) {
        try {
            learnsetEnum.levelUpLearnset.putAll(jsonLevelUpLearnsets.get(learnsetEnum.ordinal()));
        } catch (IndexOutOfBoundsException | NullPointerException e) {
            System.err.println("Learnset may not be written in learnset.json");
        }
    }
}
