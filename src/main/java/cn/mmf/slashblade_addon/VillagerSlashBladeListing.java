package cn.mmf.slashblade_addon;

import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.registry.SlashBladeItems;
import mods.flammpfeil.slashblade.registry.slashblade.SlashBladeDefinition;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.neoforged.neoforge.common.BasicItemListing;

public class VillagerSlashBladeListing extends BasicItemListing {
	private final ResourceLocation bladeName;
	public VillagerSlashBladeListing(int emeralds, ResourceLocation bladeName, int maxTrades, int xp, float mult) {
		super(emeralds, SlashBladeItems.SLASHBLADE.get().getDefaultInstance(), maxTrades, xp, mult);
		this.bladeName = bladeName;
	}
	
	public ResourceLocation getBladeName() {
		return bladeName;
	}

	@Override
	public MerchantOffer getOffer(Entity entity, RandomSource random) {
		HolderLookup.Provider lookup = entity.level().getServer().registryAccess();
		ResourceKey<SlashBladeDefinition> key = ResourceKey.create(SlashBladeDefinition.REGISTRY_KEY, this.getBladeName());
		ItemStack blade = SlashBlade.getSlashBladeDefinitionRegistry(lookup).getOrThrow(key).value().getBlade(lookup);
		
		return new MerchantOffer(new ItemCost(Items.EMERALD, 1), blade, maxTrades, xp, priceMult);
	}
}
