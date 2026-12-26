package com.astelon.aststrinkets.trinkets;

import com.astelon.aststrinkets.AstsTrinkets;
import com.astelon.aststrinkets.Power;
import com.astelon.aststrinkets.utils.NamespacedKeys;
import com.astelon.aststrinkets.utils.Usages;
import com.astelon.aststrinkets.utils.Utils;
import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.List;

public class PresentBox extends ShulkerBoxContainer {

    public static final String DEFAULT_TEXTURE = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjVjOWQzMTc0M2Y0ZDM2YzVhODkxN2ExODE5ZjJmYWUwYWIwODM4MjJlNGZhYmYxNmU4ODkxMjgxMWU2NzZlMCJ9fX0=";

    private String texture;

    public PresentBox(AstsTrinkets plugin, NamespacedKeys keys) {
        super(plugin, keys, "presentBox", Power.STORE_SHULKER_BOXES, false, Usages.SHULKER_BOX_UNIT,
                "Present", NamedTextColor.GOLD, List.of(Component.text("A present to gift to someone.")));
        texture = DEFAULT_TEXTURE;
    }

    @Override
    protected ItemStack createItemStack() {
        ItemStack itemStack = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta meta = (SkullMeta) itemStack.getItemMeta();
        PlayerProfile playerProfile = createPlayerProfile();
        meta.setPlayerProfile(playerProfile);
        meta.displayName(Component.text("Present Box", NamedTextColor.GOLD));
        meta.lore(List.of(Component.text("An empty present box to put"),
                Component.text("your gift in.")));
        itemStack.setItemMeta(meta);
        return itemStack;
    }

    private PlayerProfile createPlayerProfile() {
        PlayerProfile playerProfile = Bukkit.createProfile(Utils.CUSTOM_HEAD_OWNER);
        String localTexture = texture == null ? DEFAULT_TEXTURE : texture;
        playerProfile.getProperties().add(new ProfileProperty("textures", localTexture));
        return playerProfile;
    }

    public String getTexture() {
        return texture;
    }

    public void setTexture(String texture) {
        this.texture = texture;
        SkullMeta meta = (SkullMeta) itemStack.getItemMeta();
        PlayerProfile playerProfile = createPlayerProfile();
        meta.setPlayerProfile(playerProfile);
        itemStack.setItemMeta(meta);
    }
}
