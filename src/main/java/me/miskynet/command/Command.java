package me.miskynet.command;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.Plugin;

public class Command {

    /**
     * This method can make it easier to register a {@link BasicCommand}
     * @param plugin instance of the plugin
     * @param label the label of the command in-game
     * @param basicCommand instance of the command class
     * */
    public void registerCommand(Plugin plugin, String label, BasicCommand basicCommand) {
        plugin.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS.newHandler(event -> {
            var registrar = event.registrar();
            registrar.register(label, basicCommand);
        }));
    }

}
