package io.github.mcoriax.mcidentityprofessionexamples.bukkit;

import io.github.mcoriax.mcidentity.bukkit.util.ExpAction;
import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Proves the resources of the distributed jar fit the plugin class and MCIdentity.
 */
class ProfessionExamplesTest {

    private static final File RESOURCES = new File("../platforms/engine/src/main/resources");

    /** The keys of a profession file that are not EXP actions. */
    private static final Set<String> FIELDS =
        Set.of("system_code", "display_name", "level", "stats_random", "stats", "skins");

    private static YamlConfiguration resource(String name) {
        return YamlConfiguration.loadConfiguration(new File(RESOURCES, name));
    }

    @Test
    void descriptorNamesThePluginAndItsRequiredPlugins() {
        YamlConfiguration descriptor = resource("plugin.yml");

        assertEquals(MCIdentityProfessionExamplesPlugin.class.getName(), descriptor.getString("main"));
        assertEquals(List.of("MCLibs", "MCIdentity"), descriptor.getStringList("depend"));
    }

    @Test
    void thePluginShipsDisabled() {
        assertEquals(Boolean.FALSE, resource("config.yml").get("enable"));
    }

    @Test
    void everyFileInTheJarIsWrittenToTheDataFolder() {
        List<String> files = Arrays.stream(new File(RESOURCES, "professions").list())
            .map(name -> name.replace(".yml", "")).sorted().toList();

        assertEquals(files, MCIdentityProfessionExamplesLifecycle.PROFESSIONS);
    }

    @Test
    void everyProfessionUsesItsFileNameAndKnownActions() throws IllegalAccessException {
        Set<String> known = new HashSet<>(FIELDS);
        for (Field constant : ExpAction.class.getFields()) {
            known.add((String) constant.get(null));
        }
        for (String name : MCIdentityProfessionExamplesLifecycle.PROFESSIONS) {
            YamlConfiguration profession = resource("professions/" + name + ".yml");

            assertEquals(name, profession.getString("system_code"));
            assertTrue(known.containsAll(profession.getKeys(false)), name + ": " + profession.getKeys(false));
        }
    }
}
