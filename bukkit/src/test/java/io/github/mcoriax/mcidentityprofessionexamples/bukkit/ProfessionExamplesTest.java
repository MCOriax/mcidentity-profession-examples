package io.github.mcoriax.mcidentityprofessionexamples.bukkit;

import io.github.mcoriax.mcidentityprofessions.bukkit.util.ExpAction;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Proves the resources of the distributed jar fit the plugin class and MCIdentityProfessions.
 */
class ProfessionExamplesTest {

    private static final File RESOURCES = new File("src/main/resources");

    /** The keys of a profession that are not EXP actions. */
    private static final Set<String> FIELDS =
        Set.of("display_name", "level", "stats_random", "stats", "skins");

    private static YamlConfiguration resource(String name) {
        return YamlConfiguration.loadConfiguration(new File(RESOURCES, name));
    }

    @Test
    void descriptorNamesThePluginAndItsRequiredPlugins() {
        YamlConfiguration descriptor = resource("plugin.yml");

        assertEquals(MCIdentityProfessionExamplesPlugin.class.getName(), descriptor.getString("main"));
        assertEquals(List.of("MCLibs", "MCIdentityProfessions"), descriptor.getStringList("depend"));
    }

    @Test
    void everyProfessionUsesKnownActions() throws IllegalAccessException {
        Set<String> known = new HashSet<>(FIELDS);
        for (Field constant : ExpAction.class.getFields()) {
            known.add((String) constant.get(null));
        }
        ConfigurationSection professions = YamlConfiguration.loadConfiguration(new java.io.StringReader(DefaultSettings.YAML))
                .getConfigurationSection("professions");

        assertEquals(21, professions.getKeys(false).size());
        for (String code : professions.getKeys(false)) {
            ConfigurationSection profession = professions.getConfigurationSection(code);

            assertEquals(code.toLowerCase(Locale.ROOT), code);
            assertTrue(known.containsAll(profession.getKeys(false)), code + ": " + profession.getKeys(false));
        }
    }
}
