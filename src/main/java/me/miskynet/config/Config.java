package me.miskynet.config;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * The {@link Config} provides a more easy way to create custom configs.
 * Use {@link #setup(JavaPlugin, String)} to create a config.
 * */
public class Config {

    public static final Map<String, FileConfiguration> configs = new HashMap<>();
    public static final Map<String, File> files = new HashMap<>();

    /**
     * Set up a new file
     * @param plugin The plugin instance
     * @param filePath Path where the file should be created
     * */
    public static void setup(JavaPlugin plugin, String filePath) {

        File file = new File(plugin.getDataFolder(), filePath);

        if (!file.exists()) {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }

            plugin.saveResource(filePath, false);
        }

        files.put(filePath, file);
        configs.put(filePath, YamlConfiguration.loadConfiguration(file));
    }

    /**
     * Gets an instance of a file
     * @param plugin The plugin instance
     * @param filePath Path to the file
     * @return Instance of a config
     * */
    public static FileConfiguration get(JavaPlugin plugin, String filePath) {
        if (configs.containsKey(filePath)) {
            return configs.get(filePath);
        }
        // load the file in case it isn't already
        File file = new File(plugin.getDataFolder(), filePath);
        if (file.exists()) {
            files.put(filePath, file);
            FileConfiguration config = YamlConfiguration.loadConfiguration(file);
            configs.put(filePath, config);
            return config;
        }
        return configs.get(filePath);
    }

    /**
     * Gets a key out of a config
     * @param plugin The plugin instance
     * @return {@link Object} out of config
     * @see #get(JavaPlugin, String)
     * */
    public static Object get(JavaPlugin plugin, String filePath, String key) {
        // load the file in case it isn't already
        File file = new File(plugin.getDataFolder(), filePath);
        if (file.exists()) {
            files.put(filePath, file);
            FileConfiguration config = YamlConfiguration.loadConfiguration(file);
            configs.put(filePath, config);
        }else {
            return null;
        }

        FileConfiguration config = Config.get(plugin, filePath);
        return (config != null) ? config.get(key) : null;
    }

    /**
     * Saves content into a file
     * @param filePath
     * */
    public static void save(String filePath) {
        try {
            configs.get(filePath).save(files.get(filePath));
        } catch (IOException e) {
            Bukkit.getLogger().warning("Could not save " + filePath);
        }
    }

    /**
     * Sets a key and value into a filepath (this must be an)
     * existing fileconfiguration / config. Call {@link #save(String)} to apply the changes
     * afterwards to save the changes into the file.
     * @param plugin The plugin instance
     * @param filepath Path to the file
     * @param key Key for the setting
     * @param value Value for the setting
     * */
    public static void set(JavaPlugin plugin, String filepath, String key, Object value) {
        Config.get(plugin, filepath).set(key, value);
    }

    /**
     * Reloads a file
     * @param plugin The plugin instance
     * @param filePath Path to the file that should be reloaded
     * */
    public static void reload(JavaPlugin plugin, String filePath) {
        File file = new File(plugin.getDataFolder(), filePath);

        if (!file.exists()) {

            Bukkit.getLogger().warning("'" + filePath + "' does not exist. Trying to regenerate it!");

            try {
                Config.setup(plugin, filePath);
            } catch (IllegalArgumentException e) {
                Bukkit.getLogger().warning("Could not regenerate '" + filePath + "'. Skipping it!");
                files.remove(filePath);
                configs.remove(filePath);
                return;
            }
        }

        files.put(filePath, file);
        configs.put(filePath, YamlConfiguration.loadConfiguration(file));
    }

    /**
     * Checks if the settings file of a player exists
     * @param plugin The plugin instance
     * @param filepath Path to the file that should be checked
     * @return True if the file exists, false if not
     * */
    public static boolean checkForExistence(JavaPlugin plugin, String filepath) {
        File file = new File(plugin.getDataFolder(), filepath);
        if (file.exists()) return true;
        else return false;
    }
}
