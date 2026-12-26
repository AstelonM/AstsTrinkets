package com.astelon.aststrinkets.trinkets;

import com.astelon.aststrinkets.AstsTrinkets;
import com.astelon.aststrinkets.Power;
import com.astelon.aststrinkets.utils.NamespacedKeys;
import com.astelon.aststrinkets.utils.Usages;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class ShulkerBoxContainmentUnit extends ShulkerBoxContainer {

    public ShulkerBoxContainmentUnit(AstsTrinkets plugin, NamespacedKeys keys) {
        super(plugin, keys, "shulkerBoxContainmentUnit", NamedTextColor.YELLOW, Power.STORE_SHULKER_BOXES,
                false, Usages.SHULKER_BOX_UNIT, "Filled Shulker Box Containment Unit", NamedTextColor.BLUE,
                null);
    }

    @Override
    protected ItemStack createItemStack() {
        ItemStack itemStack = new ItemStack(Material.ENDER_CHEST);
        ItemMeta meta = itemStack.getItemMeta();
        meta.displayName(Component.text("Shulker Box Containment Unit", NamedTextColor.BLUE));
        meta.lore(List.of(Component.text("This chest contains a pocket"),
                Component.text("dimension in which you can store a"),
                Component.text("shulker box. It can then be placed"),
                Component.text("in another shulker box.")));
        itemStack.setItemMeta(meta);
        return itemStack;
    }
}
