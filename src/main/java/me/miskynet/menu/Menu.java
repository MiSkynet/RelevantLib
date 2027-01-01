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
import java.util.HashMap;
import java.util.function.Consumer;

/**
 * An {@link Menu} is an {@link Inventory}. The {@link Menu} Class
 * can help create an {@link Inventory} more easy.
 * */
public class Menu implements InventoryHolder {

    private final Inventory inventory;

    // concept by smcode on youtube:
    // https://www.youtube.com/watch?v=Hv6FVfob_NQ
    private final HashMap<Integer, Consumer<Player>> actionsMap = new HashMap<>();

    /**
     * @param title the title of the {@link Menu}
     * @param size  the size of the inventory (A multiple of 9 and max 54)
     */
    public Menu(Component title, int size) {
        this.inventory = Bukkit.createInventory(this, size, title);
    }

    /**
     * Called by the {@link MenuClickListener} when a slot in the menu is clicked
     * @param player the player that clicked in the menu
     * @param slot the slot the {@code player} clicked on
     * */
    // concept by smcode on youtube:
    // https://www.youtube.com/watch?v=Hv6FVfob_NQ
    public void onClick(Player player, int slot) {
        if (this.actionsMap.get(slot) != null) {
            actionsMap.get(slot).accept(player);
        }
    }

    /**
     * Sets an {@link ItemStack} into a specific slot
     * @param slot slot where the item should be put
     * @param itemStack the {@link ItemStack} that should be put into the slot
     * @apiNote Make sure to register {@link MenuClickListener} in your plugin's {@code onEnable()}.
     */
    public Menu setItem(int slot, ItemStack itemStack) {
        setItem(slot, itemStack, player -> {});
        return this;
    }

    /**
     * Sets an {@link Item} into a specific slot
     * @param slot slot where the item should be put
     * @param item the {@link Item} that should be put into the slot
     * @apiNote Make sure to register {@link MenuClickListener} in your plugin's {@code onEnable()}.
     */
    public Menu setItem(int slot, Item item) {
        setItem(slot, item, player -> {});
        return this;
    }

    /**
     * Sets an {@link ItemStack} into a specific slot
     * @param slot slot where the item should be put
     * @param itemStack the {@link ItemStack} that should be put into the slot
     * @param action the action that is performed when the item is clicked
     * @apiNote Make sure to register {@link MenuClickListener} in your plugin's {@code onEnable()}.
     */
    // concept by smcode on youtube:
    // https://www.youtube.com/watch?v=Hv6FVfob_NQ
    public Menu setItem(int slot, ItemStack itemStack, Consumer<Player> action) {
        this.actionsMap.put(slot, action);
        this.inventory.setItem(slot, itemStack);
        return this;
    }

    /**
     * Sets an {@link Item} into a specific slot
     * @param slot slot where the item should be put
     * @param item the {@link Item} that should be put into the slot
     * @param action the action that is performed when the item is clicked
     * @apiNote Make sure to register {@link MenuClickListener} in your plugin's {@code onEnable()}.
     */
    // concept by smcode on youtube:
    // https://www.youtube.com/watch?v=Hv6FVfob_NQ
    public Menu setItem(int slot, Item item, Consumer<Player> action) {
        this.actionsMap.put(slot, action);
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
     * @return inventory of the menu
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