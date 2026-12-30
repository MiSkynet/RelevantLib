package me.miskynet.menu;

import me.miskynet.item.Item;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.awt.*;

/**
 * An {@link Menu} is an {@link Inventory}. The {@link Menu} Class
 * can help create an {@link Inventory} more easy.
 * */
public class Menu implements InventoryHolder {

    private Inventory inventory;

    /**
     * @param title the title of the {@link Menu}
     * @param size  the size of the Inventory (A multiple of 9 and max 54)
     */
    public Menu(Component title, int size) {
        this.inventory = Bukkit.createInventory(this, size, title);
    }

    /**
     * Builds the menu. Requires custom implementation!
     */
    public void buildMenu() {};

    /**
     * Builds the menu for a specific player. Requires custom implementation!
     * @param player the player the menu is being built for
     */
    public void buildMenu(Player player) {
        buildMenu();
    };

    /**
     * Sets an {@link ItemStack} into a specific slot
     * @param slot slot where the item should be put
     * @param itemStack the {@link ItemStack} that should be put into the slot
     */
    public Menu setItem(int slot, ItemStack itemStack) {
        this.inventory.setItem(slot, itemStack);
        return this;
    }

    /**
     * Sets an {@link Item} into a specific slot
     * @param slot slot where the item should be put
     * @param item the {@link Item} that should be put into the slot
     */
    public Menu setItem(int slot, Item item) {
        this.inventory.setItem(slot, item.toItemStack());
        return this;
    }

    /**
     * Adds an {@link ItemStack} into a {@link Menu}
     * @param itemStack the {@link ItemStack} that should be added to the {@link Menu}
     * @see #addItem(Item)
     */
    public Menu addItem(ItemStack itemStack) {
        this.inventory.addItem(itemStack);
        return this;
    }

    /**
     * Adds an {@link Item} to the {@link Menu}
     * @param item the {@link Item} that should be added to the {@link Menu}
     * @see #addItem(ItemStack)
     */
    public Menu addItem(Item item) {
        this.inventory.addItem(item.toItemStack());
        return this;
    }

    /**
     * Gets an {@link ItemStack} out of a menu {@link Menu}
     * @param slot the slot the {@link ItemStack} should be got from
     * @return {@link ItemStack} of the given slot
     */
    public ItemStack getItem(int slot) {
        return this.inventory.getItem(slot);
    }

    /**
     * Gets the inventory of the {@link Menu}
     * @return inventory of the shop
     */
    @Override
    public @NotNull Inventory getInventory() {
        return this.inventory;
    }

    /**
     * Opens the {@link Menu} for a player
     * @param player the player that the menu should be opened for
     */
    public void openForPlayer(Player player) {
        player.openInventory(this.inventory);
    }
}