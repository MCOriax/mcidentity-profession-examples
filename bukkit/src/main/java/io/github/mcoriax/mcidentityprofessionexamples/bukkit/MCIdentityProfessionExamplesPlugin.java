package io.github.mcoriax.mcidentityprofessionexamples.bukkit;

import org.bukkit.plugin.java.JavaPlugin;

/**
 * The class the server loads. It only hands the server's calls to
 * {@link MCIdentityProfessionExamplesLifecycle}. This add-on has no API of its own.
 */
public final class MCIdentityProfessionExamplesPlugin extends JavaPlugin {

    private MCIdentityProfessionExamplesLifecycle lifecycle;

    @Override
    public void onEnable() {
        lifecycle = new MCIdentityProfessionExamplesLifecycle(this);
        lifecycle.start();
    }
}
