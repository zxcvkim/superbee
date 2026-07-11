package io.github.zxcvkim.superbee;

import org.bukkit.plugin.java.JavaPlugin;

public class SuperBee extends JavaPlugin {
    private static SuperBee instance;

    @Override
    public void onEnable() {
        instance = this;

        registerCommands();
        registerListeners();
    }

    @Override
    public void onDisable() {

    }

    private void registerCommands() {

    }

    private void registerListeners() {

    }

    public static SuperBee getInstance() {
        return instance;
    }
}
