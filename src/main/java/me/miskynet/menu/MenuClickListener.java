package me.miskynet.menu;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class MenuClickListener implements Listener {

    @EventHandler
    public void inventoryClick(InventoryClickEvent event) {
        // check if the clicked inventory was a menu
        if (event.getInventory().getHolder() instanceof Menu menu) {
            // accept the click / call the action
            menu.onClick((Player) event.getWhoClicked(), event.getSlot());
        }
    }

}
