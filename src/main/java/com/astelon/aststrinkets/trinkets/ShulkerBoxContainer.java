package com.astelon.aststrinkets.trinkets;

import com.astelon.aststrinkets.AstsTrinkets;
import com.astelon.aststrinkets.Power;
import com.astelon.aststrinkets.trinkets.inventory.BindingPowder;
import com.astelon.aststrinkets.utils.NamespacedKeys;
import com.astelon.aststrinkets.utils.Utils;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.block.ShulkerBox;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;

public abstract class ShulkerBoxContainer extends Trinket {

    protected final String filledName;
    protected final TextColor nameColour;
    protected final List<Component> filledLore;

    public ShulkerBoxContainer(AstsTrinkets plugin, NamespacedKeys keys, String name, TextColor infoColour, Power power,
                               boolean op, String usage, String filledName, TextColor nameColour, List<Component> filledLore) {
        super(plugin, keys, name, infoColour, power, op, usage);
        this.filledName = filledName;
        this.nameColour = nameColour;
        this.filledLore = filledLore;
    }

    public ShulkerBoxContainer(AstsTrinkets plugin, NamespacedKeys keys, String name, Power power,
                               boolean op, String usage, String filledName, TextColor nameColour, List<Component> filledLore) {
        super(plugin, keys, name, power, op, usage);
        this.filledName = filledName;
        this.nameColour = nameColour;
        this.filledLore = filledLore;
    }

    public boolean hasShulkerBox(ItemStack itemStack) {
        if (!isTrinket(itemStack))
            throw new IllegalArgumentException("Not a trinket");
        PersistentDataContainer container = itemStack.getItemMeta().getPersistentDataContainer();
        return container.has(keys.shulkerBoxKey, PersistentDataType.BYTE_ARRAY);
    }

    public boolean canContainShulkerBox(ItemStack shulkerBox) {
        if (!Utils.isShulkerBox(shulkerBox))
            throw new IllegalArgumentException("Not a shulker box");
        BlockStateMeta meta = (BlockStateMeta) shulkerBox.getItemMeta();
        if (meta == null || !meta.hasBlockState())
            return false;
        ShulkerBox box = (ShulkerBox) meta.getBlockState();
        for (ItemStack item: box.getInventory().getContents()) {
            if (hasPower(item))
                return false;
        }
        return true;
    }

    public ItemStack setContainedShulkerBox(ItemStack trinket, ItemStack shulkerBox) {
        if (!isTrinket(trinket))
            throw new IllegalArgumentException("Not a trinket");
        if (!Utils.isShulkerBox(shulkerBox))
            throw new IllegalArgumentException("Not a shulker box");
        if (hasShulkerBox(trinket))
            return null;
        ItemStack result = trinket.asOne();
        byte[] serializedShulkerBox = shulkerBox.serializeAsBytes();
        ItemMeta meta = result.getItemMeta();
        PersistentDataContainer container = meta.getPersistentDataContainer();
        container.set(keys.shulkerBoxKey, PersistentDataType.BYTE_ARRAY, serializedShulkerBox);
        meta.displayName(Component.text(filledName, nameColour)
                .decoration(TextDecoration.ITALIC, false));
        ArrayList<Component> newLore = new ArrayList<>();
        if (container.has(keys.ownerKey, PersistentDataType.STRING)) {
            String ownerName = container.get(keys.ownerKey, PersistentDataType.STRING);
            newLore.add(BindingPowder.getOwnerLoreLine(ownerName, infoColour));
        }
        String blockName = Utils.getBlockName(shulkerBox.getType());
        ItemMeta shulkerMeta = shulkerBox.getItemMeta();
        Component shulkerDisplayName = null;
        if (shulkerMeta != null) {
            shulkerDisplayName = shulkerMeta.displayName();
        }
        TextComponent shulkerName = Component.text("Contains: " + blockName, infoColour);
        if (shulkerDisplayName != null)
            shulkerName = shulkerName.append(Component.text(" named ", infoColour)).append(shulkerDisplayName);
        newLore.add(shulkerName.decoration(TextDecoration.ITALIC, false));
        if (filledLore == null)
            newLore.addAll(this.itemStack.lore());
        else
            newLore.addAll(filledLore);
        meta.lore(newLore);
        result.setItemMeta(meta);
        return result;
    }

    public ItemStack getContainedShulkerBox(ItemStack trinket) {
        if (!isTrinket(trinket))
            throw new IllegalArgumentException("Not a trinket");
        PersistentDataContainer container = trinket.getItemMeta().getPersistentDataContainer();
        if (!container.has(keys.shulkerBoxKey, PersistentDataType.BYTE_ARRAY))
            return null;
        byte[] result = container.get(keys.shulkerBoxKey, PersistentDataType.BYTE_ARRAY);
        return ItemStack.deserializeBytes(result);
    }
}
