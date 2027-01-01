package io.github.mcoriax.mcidentityprofessionexamples.bukkit;

import io.github.mcengine.mclibs.bukkit.agent.AgentCommands;
import io.github.mcengine.mclibs.bukkit.log.PluginLogs;
import io.github.mcengine.mclibs.bukkit.settings.PluginSettings;
import io.github.mcengine.mclibs.bukkit.version.PluginVersions;
import io.github.mcengine.mclibs.common.log.LogDraft;
import io.github.mcoriax.mcidentityprofessions.common.MCIdentityProfessionsProvider;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Gives MCIdentityProfessions 21 ready-made professions. They are settings of this plugin,
 * which the server owner can change; MCIdentityProfessions does the rest.
 */
final class MCIdentityProfessionExamplesLifecycle {

    private final JavaPlugin plugin;

    /**
     * @param plugin The plugin this starts.
     */
    MCIdentityProfessionExamplesLifecycle(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    /** Starts the plugin. */
    void start() {
        PluginSettings.load(plugin, DefaultSettings.YAML);
        MCIdentityProfessionsProvider professionsProvider =
                plugin.getServer().getServicesManager().load(MCIdentityProfessionsProvider.class);
        if (professionsProvider == null) {
            refuse("MCIdentityProfessions 0.1.0 or newer is required.");
            return;
        }
        ConfigurationSection professions = plugin.getConfig().getConfigurationSection("professions");
        if (professions != null) {
            professionsProvider.registerProfessions(professions.getValues(false));
            PluginLogs.of(plugin).record(LogDraft.operation("professions.registered")
                    .with("professions", professions.getKeys(false).size()));
        }
        PluginVersions.enable(plugin, "mcidentityprofessionexamples",
                "mcoriax.mcidentityprofessionexamples.command.version");
        AgentCommands.enable(plugin, "mcidentityprofessionexamples", "mcoriax.mcidentityprofessionexamples.command");
        PluginLogs.enable(plugin, "mcidentityprofessionexamples", "mcoriax.mcidentityprofessionexamples.command");
    }

    private void refuse(String reason) {
        plugin.getLogger().warning(reason + " Disabling...");
        plugin.getServer().getPluginManager().disablePlugin(plugin);
    }
}
