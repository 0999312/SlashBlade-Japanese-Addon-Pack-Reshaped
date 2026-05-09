package cn.mmf.slashblade_addon.compat;

import baguchan.tofucraft.registry.TofuItemTier;
import cn.mmf.slashblade_addon.SlashBladeAddon;
import cn.mmf.slashblade_addon.item.TofuSlashBladeItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SBATofuCraftItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(BuiltInRegistries.ITEM, SlashBladeAddon.MODID);

    public static final DeferredHolder<Item, Item> TOFUISHI_SLASHBLADE = ITEMS.register("slashblade_tofu_ishi",
            () -> new TofuSlashBladeItem(TofuItemTier.SOLID, 3, -2.4F, 200, new Item.Properties())
                    .setTexture(SlashBladeAddon.prefix("model/tofuishi_katana.png")));

    public static final DeferredHolder<Item, Item> TOFUMETAL_SLASHBLADE = ITEMS.register("slashblade_tofu_metal",
            () -> new TofuSlashBladeItem(TofuItemTier.METAL, 5, -2.4F, 500, new Item.Properties())
                    .setTexture(SlashBladeAddon.prefix("model/tofumetal_katana.png")));

    public static final DeferredHolder<Item, Item> TOFUDIAMOND_SLASHBLADE = ITEMS.register("slashblade_tofu_diamond",
            () -> new TofuSlashBladeItem(TofuItemTier.TOFUDIAMOND, 9, -2.4F, 1200, new Item.Properties())
                    .setTexture(SlashBladeAddon.prefix("model/tofudiamond_katana.png")));

    public static Item getItem(ResourceLocation item) {
        return BuiltInRegistries.ITEM.get(item);
    }

}
