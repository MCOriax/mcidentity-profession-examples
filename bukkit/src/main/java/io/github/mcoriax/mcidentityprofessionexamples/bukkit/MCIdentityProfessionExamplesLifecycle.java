package io.github.mcoriax.mcidentityprofessionexamples.bukkit;

import io.github.mcengine.mclibs.bukkit.version.PluginVersions;
import io.github.mcoriax.mcidentity.common.MCIdentityProvider;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.List;

/**
 * Gives MCIdentity 21 ready-made professions. The files live in this plugin's
 * data folder, where the server owner can edit them; MCIdentity does the rest.
 */
final class MCIdentityProfessionExamplesLifecycle {

    /** The profession files in the jar, without their extension. */
    static final List<String> PROFESSIONS = List.of(
        "acrobat", "archaeologist", "archer", "builder", "chef", "crafter", "enchanter",
        "engineer", "explorer", "farmer", "fighter", "fisher", "gatherer", "guard",
        "lumberjack", "mariner", "merchant", "miner", "supporter", "tamer", "tanker");

    private final JavaPlugin plugin;

    /**
     * @param plugin The plugin this starts.
     */
    MCIdentityProfessionExamplesLifecycle(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    /** Starts the plugin. */
    void start() {
        // A disabled plugin writes config.yml, which holds the switch, and nothing else.
        plugin.saveDefaultConfig();
        if (!plugin.getConfig().getBoolean("enable", false)) {
            refuse("Plugin is disabled in config.yml. No data files were generated.");
            return;
        }
        // Null when MCIdentity is disabled, and on MCIdentity older than 7.0.0.
        MCIdentityProvider identity = plugin.getServer().getServicesManager().load(MCIdentityProvider.class);
        if (identity == null) {
            refuse("MCIdentity 7.0.0 or newer is required, with enable set to true in its config.yml.");
            return;
        }
        identity.registerProfessions(professionsFolder());
        PluginVersions.enable(plugin, "mcidentityprofessionexamples",
                "mcoriax.mcidentityprofessionexamples.command.version");
    }

    /**
     * Finds the folder of profession files. The examples are written only when
     * the folder does not exist, so a file the owner deleted stays deleted.
     */
    private File professionsFolder() {
        File folder = new File(plugin.getDataFolder(), "professions");
        if (!folder.exists()) {
            PROFESSIONS.forEach(name -> plugin.saveResource("professions/" + name + ".yml", false));
        }
        return folder;
    }

    private void refuse(String reason) {
        plugin.getLogger().warning(reason + " Disabling...");
        plugin.getServer().getPluginManager().disablePlugin(plugin);
    }
}
