package io.studentlaptop.monsters.monster.species.basestats;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Json;
import io.studentlaptop.monsters.monster.stats.Stat;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.HashMap;

public enum BaseStats {
    BULBASAUR_BASE_STATS,
    IVYSAUR_BASE_STATS,
    VENUSAUR_BASE_STATS,
    CHARMANDER_BASE_STATS,
    CHARMELEON_BASE_STATS,
    CHARIZARD_BASE_STATS,
    SQUIRTLE_BASE_STATS,
    WARTORTLE_BASE_STATS,
    BLASTOISE_BASE_STATS,
    CATERPIE_BASE_STATS,
    METAPOD_BASE_STATS,
    BUTTERFREE_BASE_STATS,
    WEEDLE_BASE_STATS,
    KAKUNA_BASE_STATS,
    BEEDRILL_BASE_STATS,
    PIDGEY_BASE_STATS,
    PIDGEOTTO_BASE_STATS,
    PIDGEOT_BASE_STATS,
    RATTATA_BASE_STATS,
    RATICATE_BASE_STATS,
    SPEAROW_BASE_STATS,
    FEAROW_BASE_STATS,
    EKANS_BASE_STATS,
    ARBOK_BASE_STATS,
    PIKACHU_BASE_STATS,
    RAICHU_BASE_STATS,
    SANDSHREW_BASE_STATS,
    SANDSLASH_BASE_STATS,
    NIDORAN_FEMALE_BASE_STATS,
    NIDORINA_BASE_STATS,
    NIDOQUEEN_BASE_STATS,
    NIDORAN_MALE_BASE_STATS,
    NIDORINO_BASE_STATS,
    NIDOKING_BASE_STATS,
    CLEFAIRY_BASE_STATS,
    CLEFABLE_BASE_STATS,
    VULPIX_BASE_STATS,
    NINETALES_BASE_STATS,
    JIGGLYPUFF_BASE_STATS,
    WIGGLYTUFF_BASE_STATS,
    ZUBAT_BASE_STATS,
    GOLBAT_BASE_STATS,
    ODDISH_BASE_STATS,
    GLOOM_BASE_STATS,
    VILEPLUME_BASE_STATS,
    PARAS_BASE_STATS,
    PARASECT_BASE_STATS,
    VENONAT_BASE_STATS,
    VENOMOTH_BASE_STATS,
    DIGLETT_BASE_STATS,
    DUGTRIO_BASE_STATS,
    MEOWTH_BASE_STATS,
    PERSIAN_BASE_STATS,
    PSYDUCK_BASE_STATS,
    GOLDUCK_BASE_STATS,
    MANKEY_BASE_STATS,
    PRIMEAPE_BASE_STATS,
    GROWLITHE_BASE_STATS,
    ARCANINE_BASE_STATS,
    POLIWAG_BASE_STATS,
    POLIWHIRL_BASE_STATS,
    POLIWRATH_BASE_STATS,
    ABRA_BASE_STATS,
    KADABRA_BASE_STATS,
    ALAKAZAM_BASE_STATS,
    MACHOP_BASE_STATS,
    MACHOKE_BASE_STATS,
    MACHAMP_BASE_STATS,
    BELLSPROUT_BASE_STATS,
    WEEPINBELL_BASE_STATS,
    VICTREEBEL_BASE_STATS,
    TENTACOOL_BASE_STATS,
    TENTACRUEL_BASE_STATS,
    GEODUDE_BASE_STATS,
    GRAVELER_BASE_STATS,
    GOLEM_BASE_STATS,
    PONYTA_BASE_STATS,
    RAPIDASH_BASE_STATS,
    SLOWPOKE_BASE_STATS,
    SLOWBRO_BASE_STATS,
    MAGNEMITE_BASE_STATS,
    MAGNETON_BASE_STATS,
    FARFETCH_D_BASE_STATS,
    DODUO_BASE_STATS,
    DODRIO_BASE_STATS,
    SEEL_BASE_STATS,
    DEWGONG_BASE_STATS,
    GRIMER_BASE_STATS,
    MUK_BASE_STATS,
    SHELLDER_BASE_STATS,
    CLOYSTER_BASE_STATS,
    GASTLY_BASE_STATS,
    HAUNTER_BASE_STATS,
    GENGAR_BASE_STATS,
    ONIX_BASE_STATS,
    DROWZEE_BASE_STATS,
    HYPNO_BASE_STATS,
    KRABBY_BASE_STATS,
    KINGLER_BASE_STATS,
    VOLTORB_BASE_STATS,
    ELECTRODE_BASE_STATS,
    EXEGGCUTE_BASE_STATS,
    EXEGGUTOR_BASE_STATS,
    CUBONE_BASE_STATS,
    MAROWAK_BASE_STATS,
    HITMONLEE_BASE_STATS,
    HITMONCHAN_BASE_STATS,
    LICKITUNG_BASE_STATS,
    KOFFING_BASE_STATS,
    WEEZING_BASE_STATS,
    RHYHORN_BASE_STATS,
    RHYDON_BASE_STATS,
    CHANSEY_BASE_STATS,
    TANGELA_BASE_STATS,
    KANGASKHAN_BASE_STATS,
    HORSEA_BASE_STATS,
    SEADRA_BASE_STATS,
    GOLDEEN_BASE_STATS,
    SEAKING_BASE_STATS,
    STARYU_BASE_STATS,
    STARMIE_BASE_STATS,
    MR_MIME_BASE_STATS,
    SCYTHER_BASE_STATS,
    JYNX_BASE_STATS,
    ELECTABUZZ_BASE_STATS,
    MAGMAR_BASE_STATS,
    PINSIR_BASE_STATS,
    TAUROS_BASE_STATS,
    MAGIKARP_BASE_STATS,
    GYARADOS_BASE_STATS,
    LAPRAS_BASE_STATS,
    DITTO_BASE_STATS,
    EEVEE_BASE_STATS,
    VAPOREON_BASE_STATS,
    JOLTEON_BASE_STATS,
    FLAREON_BASE_STATS,
    PORYGON_BASE_STATS,
    OMANYTE_BASE_STATS,
    OMASTAR_BASE_STATS,
    KABUTO_BASE_STATS,
    KABUTOPS_BASE_STATS,
    AERODACTYL_BASE_STATS,
    SNORLAX_BASE_STATS,
    ARTICUNO_BASE_STATS,
    ZAPDOS_BASE_STATS,
    MOLTRES_BASE_STATS,
    DRATINI_BASE_STATS,
    DRAGONAIR_BASE_STATS,
    DRAGONITE_BASE_STATS,
    MEWTWO_BASE_STATS,
    MEW_BASE_STATS,
    ;

    private static final Array<EnumMap<Stat, Integer>> jsonBaseStats = getJsonBaseStats();
    public static final BaseStats[] values = BaseStats.values();

    static {
        for (BaseStats stat : BaseStats.values) {
            initBaseStats(stat);
        }
    }
    private final EnumMap<Stat, Integer> baseStats;

    BaseStats() {
        baseStats = new EnumMap<>(Stat.class);
    }

    public EnumMap<Stat, Integer> getBaseStats() {
        return baseStats;
    }

    private static Array<EnumMap<Stat, Integer>> getJsonBaseStats() {
        Json json = new Json();
        FileHandle baseStatsJson;

        if (Gdx.app == null) {
            // path for headless use (unit tests, etc.)
            baseStatsJson = new FileHandle(new File(Path.of("src/main/java/io/studentlaptop/monsters/monster/species/basestats/basestats.json").toAbsolutePath().toString()));
        } else {
            baseStatsJson = new FileHandle(new File(Path.of("core/src/main/java/io/studentlaptop/monsters/monster/species/basestats/basestats.json").toAbsolutePath().toString()));
        }

        Array<EnumMap<Stat, Integer>> jsonBaseStats = new Array<>();

        try (var reader = new BufferedReader(baseStatsJson.reader("UTF-8"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty() && !line.startsWith("//") && !line.startsWith("{}")) {
                    @SuppressWarnings("unchecked")
                    HashMap<String, String> data = json.fromJson(HashMap.class, line);
                    EnumMap<Stat, Integer> baseStats = new EnumMap<>(Stat.class);

                    for (var entry : data.entrySet()) {
                        Stat key = Stat.valueOf(entry.getKey());
                        int value = Integer.parseInt(entry.getValue());
                        baseStats.put(key, value);
                    }
                    jsonBaseStats.add(baseStats);
                }
            }
        } catch (IOException e) {
            Gdx.app.error("JsonParser", "Error reading base stat file", e);
        }
        return jsonBaseStats;
    }

    private static void initBaseStats(BaseStats baseStatsEnum) {
        try {
            baseStatsEnum.baseStats.putAll(jsonBaseStats.get(baseStatsEnum.ordinal()));
        } catch (IndexOutOfBoundsException | NullPointerException e) {
            System.err.println("Base stats may not be written in basestats.json");
        }
    }
}
