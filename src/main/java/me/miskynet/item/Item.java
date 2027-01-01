package me.miskynet.item;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

/**
 * An {@link Item} is a type of object that is used to create an
 * {@link org.bukkit.inventory.ItemStack} more easy.
 * */
public class Item {

    private Component displayName;
    private Material material;
    private List<Component> lore;
    private int amount;
    private ItemMeta itemMeta;
    private boolean setItemMetaHard;

    /**
     * @param material material of the item
     * */
    public Item(Material material) {
        this.material = material;
    }

    /**
     * @param material material of the item
     * @param displayName the display name of the item
     * */
    public Item(Material material, Component displayName) {
        this.material = material;
        this.displayName = displayName;
    }

    /**
     * Set the material for the item
     * @param material the new material
     * @return {@link Item}
     * */
    public Item setMaterial(Material material) {
        this.material = material;
        return this;
    }

    /**
     * Get the material of the item
     * @return {@link Material}
     * */
    public Material getMaterial() {
        return this.material;
    }

    /**
     * Set the new display name of the item
     * @return {@link Item}
     * */
    public Item setDisplayName(Component displayName) {
        this.displayName = displayName;
        return this;
    }

    /**
     * Get the current display name of the item
     * @return display name as {@link Component}, null when non is set
     * */
    public Component getDisplayName() {
        return this.displayName;
    }

    /**
     * Set the lore of the item
     * @return {@link Item}
     * */
    public Item setLore(List<Component> lore) {
        this.lore = lore;
        return this;
    }

    /**
     * Get the lore of the item
     * @return lore as {@link List<>}, null when non is set
     * */
    public List<Component> getLore() {
        return lore;
    }

    /**
     * Set the amount of the item
     * @param amount the new amount of the item
     * @return {@link Item}
     * */
    public Item setAmount(int amount) {
        this.amount = amount;
        return this;
    }

    /**
     * Get the amount of the item
     * @return amount as int
     * */
    public int getAmount() {
        return this.amount;
    }

    /**
     * Set the item meta of the item. This will not override
     * values set before (e.g. set with {@link #setDisplayName(Component)}, {@link #setLore(List)}, {@link #setAmount(int)})
     * @param itemMeta additional item meta
     * */
    public Item setItemMeta(ItemMeta itemMeta) {
        this.itemMeta = itemMeta;
        return this;
    }

    /**
     * Set the item meta of the item.
     * @param itemMeta additional item meta
     * @param hard if set to true will override
     * values set before (e.g. set with {@link #setDisplayName(Component)}, {@link #setLore(List)}, {@link #setAmount(int)})
     * @return {@link Item}
     * */
    public Item setItemMeta(ItemMeta itemMeta, boolean hard) {
        this.itemMeta = itemMeta;
        this.setItemMetaHard = hard;
        return this;
    }

    /**
     * Create an {@link ItemStack} out of the item
     * @return item as {@link ItemStack}
     * */
    public ItemStack toItemStack() {

        ItemStack buildStack = new ItemStack(this.material);
        ItemMeta buildMeta;

        // if the item meta should be set hard
        // (hard means to replace every value set before
        if (this.setItemMetaHard) {
            buildMeta = this.itemMeta;
        } else {

            // small fix created by AI to ensure the case that the itemMeta is null doesn't create
            // a nullPointException
            buildMeta = this.itemMeta != null ? this.itemMeta.clone() : buildStack.getItemMeta();

            if (buildMeta != null) {
                // check if a display name is set
                if (this.displayName != null) {
                    buildMeta.displayName(this.displayName);
                }

                // check if a lore is set
                if (this.lore != null) {
                    buildMeta.lore(this.lore);
                }

                // check if the amount is greater than 0
                if (this.amount > 0) {
                    buildStack.setAmount(this.amount);
                }
            }
        }

        buildStack.setItemMeta(buildMeta);
        return buildStack;
    }
}
