package io.github.mcoriax.mcidentityprofessionexamples.bukkit;

import io.github.mcoriax.mcidentity.bukkit.MCIdentityPlugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.List;

/**
 * Gives MCIdentity 21 ready-made professions. The files live in this plugin's
 * data folder, where the server owner can edit them; MCIdentity does the rest.
 */
public final class MCIdentityProfessionExamplesPlugin extends JavaPlugin {

    /** The profession files in the jar, without their extension. */
    static final List<String> PROFESSIONS = List.of(
        "acrobat", "archaeologist", "archer", "builder", "chef", "crafter", "enchanter",
        "engineer", "explorer", "farmer", "fighter", "fisher", "gatherer", "guard",
        "lumberjack", "mariner", "merchant", "miner", "supporter", "tamer", "tanker");

    @Override
    public void onEnable() {
        // A disabled plugin writes config.yml, which holds the switch, and nothing else.
        saveDefaultConfig();
        if (!getConfig().getBoolean("enable", false)) {
            stop("Plugin is disabled in config.yml. No data files were generated.");
            return;
        }
        MCIdentityPlugin identity = getPlugin(MCIdentityPlugin.class);
        if (!identity.isEnabled()) {
            stop("MCIdentity is disabled. Set enable to true in its config.yml.");
            return;
        }

        File folder = professionsFolder();
        try {
            identity.registerProfessions(folder);
        } catch (NoSuchMethodError e) {
            stop("MCIdentity 6.1.0 or newer is required.");
        }
    }

    /**
     * Finds the folder of profession files. The examples are written only when
     * the folder does not exist, so a file the owner deleted stays deleted.
     */
    private File professionsFolder() {
        File folder = new File(getDataFolder(), "professions");
        if (!folder.exists()) {
            PROFESSIONS.forEach(name -> saveResource("professions/" + name + ".yml", false));
        }
        return folder;
    }

    private void stop(String reason) {
        getLogger().warning(reason + " Disabling...");
        getServer().getPluginManager().disablePlugin(this);
    }
}
