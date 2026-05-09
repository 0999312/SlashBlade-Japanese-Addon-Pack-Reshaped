package cn.mmf.slashblade_addon.data;

import baguchan.tofucraft.registry.TofuBlocks;
import baguchan.tofucraft.registry.TofuItems;
import cn.mmf.slashblade_addon.SlashBladeAddon;
import cn.mmf.slashblade_addon.compat.SBATofuCraftItems;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.data.builtin.SlashBladeBuiltInRegistry;
import mods.flammpfeil.slashblade.item.SwordType;
import mods.flammpfeil.slashblade.recipe.RequestDefinition;
import mods.flammpfeil.slashblade.recipe.SlashBladeIngredient;
import mods.flammpfeil.slashblade.recipe.SlashBladeShapedRecipeBuilder;
import mods.flammpfeil.slashblade.recipe.SlashBladeSmithingRecipeBuilder;
import mods.flammpfeil.slashblade.registry.SlashBladeItems;
import mods.flammpfeil.slashblade.registry.slashblade.EnchantmentDefinition;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import net.neoforged.neoforge.common.crafting.DifferenceIngredient;
import net.neoforged.neoforge.common.crafting.DataComponentIngredient;

import java.util.concurrent.CompletableFuture;

public class SlashBladeAddonRecipeProvider extends RecipeProvider implements IConditionBuilder {
	private final CompletableFuture<HolderLookup.Provider> lookup;

	public SlashBladeAddonRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
		this.lookup = registries;
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		// EnergyBlade conditional recipes
		buildConditionalEnergyblade(output);
		
		// Wanderer recipe (always available)
		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.WANDERER.location())
			.pattern("  I")
			.pattern("QI ")
			.pattern("BC ")
			.define('C', Items.CLOCK)
			.define('I', (ItemLike)SlashBladeItems.PROUDSOUL_INGOT.get())
			.define('Q', Tags.Items.GEMS_QUARTZ)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeBuiltInRegistry.DOUTANUKI.location()).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		// TofuCraft conditional recipes
		if (ModList.get().isLoaded("tofucraft")) {
			buildTofuCraftRecipes(output);
		}

		// Kamuy blades
		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.KAMUY_NONE.location()).pattern("SNS")
			.pattern("IBI").pattern("SDS")
			.define('S', (ItemLike)SlashBladeItems.PROUDSOUL_SPHERE.get())
			.define('I', (ItemLike)SlashBladeItems.PROUDSOUL_INGOT.get())
			.define('N', Tags.Items.GEMS_QUARTZ)
			.define('D', Items.BOOK)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance().killCount(100).refineCount(1).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.KAMUY_WATER.location()).pattern("SNS")
			.pattern("ABQ").pattern("SDS")
			.define('S', (ItemLike)SlashBladeItems.PROUDSOUL_SPHERE.get())
			.define('A', Items.PACKED_ICE)
			.define('Q', Items.SNOW_BLOCK)
			.define('N', Tags.Items.STORAGE_BLOCKS_LAPIS)
			.define('D', Items.WATER_BUCKET)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeAddonBuiltInRegistry.KAMUY_NONE.location()).killCount(500)
					.proudSoul(5000).refineCount(20).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.KAMUY_LIGHTING.location()).pattern("SNS")
			.pattern("ABQ").pattern("SDS")
			.define('S', (ItemLike)SlashBladeItems.PROUDSOUL_SPHERE.get())
			.define('A', Tags.Items.STORAGE_BLOCKS_GOLD)
			.define('Q', Tags.Items.STORAGE_BLOCKS_DIAMOND)
			.define('N', Tags.Items.STORAGE_BLOCKS_IRON)
			.define('D', Tags.Items.STORAGE_BLOCKS_EMERALD)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeAddonBuiltInRegistry.KAMUY_NONE.location()).killCount(500)
					.proudSoul(5000).refineCount(20).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.KAMUY_FIRE.location()).pattern("SNS")
			.pattern("ABQ").pattern("SDS")
			.define('S', (ItemLike)SlashBladeItems.PROUDSOUL_SPHERE.get())
			.define('A', Items.FIRE_CHARGE)
			.define('Q', Tags.Items.RODS_BLAZE)
			.define('N', Tags.Items.STORAGE_BLOCKS_REDSTONE)
			.define('D', Items.LAVA_BUCKET)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeAddonBuiltInRegistry.KAMUY_NONE.location()).killCount(500)
					.proudSoul(5000).refineCount(20).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		// Nihil blades
		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.NIHIL.location()).pattern("SIS")
			.pattern("IBI").pattern("SIS")
			.define('S', (ItemLike)SlashBladeItems.PROUDSOUL_SPHERE.get())
			.define('I', (ItemLike)SlashBladeItems.PROUDSOUL_INGOT.get())
			.define('B', SlashBladeIngredient.of(RequestDefinition.Builder.newInstance().build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.NIHILEX.location()).pattern("SNS")
			.pattern("IBI").pattern("SDS")
			.define('S', (ItemLike)SlashBladeItems.PROUDSOUL_SPHERE.get())
			.define('I', (ItemLike)SlashBladeItems.PROUDSOUL_INGOT.get())
			.define('N', Items.NETHER_STAR)
			.define('D', Items.DIAMOND_BLOCK)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeAddonBuiltInRegistry.NIHIL.location()).killCount(1000).proudSoul(100)
					.refineCount(1).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.NIHILUL.location()).pattern("SNS")
			.pattern("DBD").pattern("SYS")
			.define('S', SlashBladeIngredient.of(RequestDefinition.Builder.newInstance().build()))
			.define('Y',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeBuiltInRegistry.YAMATO.location()).build()))
			.define('N', Items.NETHER_STAR)
			.define('D', Items.DIAMOND_BLOCK)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeAddonBuiltInRegistry.NIHILEX.location()).killCount(3000).proudSoul(6500)
					.refineCount(3).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.CRIMSONCHERRY.location()).pattern("DUD")
			.pattern("DED").pattern("DDD")
			.define('E',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeAddonBuiltInRegistry.NIHIL.location()).build()))
			.define('D', Items.DIAMOND_BLOCK)
			.define('U',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeAddonBuiltInRegistry.NIHILEX.location()).killCount(3000).proudSoul(6500)
					.refineCount(3).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.NIHILBX.location()).pattern("DDD")
			.pattern("CSU").pattern("DDD")
			.define('S', SlashBladeIngredient.of(RequestDefinition.Builder.newInstance().build()))
			.define('D', Items.DIAMOND_BLOCK)
			.define('C',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeAddonBuiltInRegistry.CRIMSONCHERRY.location()).killCount(3000)
					.proudSoul(6500).refineCount(3).build()))
			.define('U',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeAddonBuiltInRegistry.NIHILUL.location()).killCount(3000).proudSoul(6500)
					.refineCount(3).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		// WA blades
		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.KATANA.location()).pattern("  P")
			.pattern(" B ").pattern("S  ")
			.define('P', (ItemLike)SlashBladeItems.PROUDSOUL_INGOT.get())
			.define('S', Items.IRON_SWORD)
			.define('B',
				SlashBladeIngredient.of((ItemLike)SlashBladeItems.SLASHBLADE_SILVERBAMBOO.get(),
					RequestDefinition.Builder.newInstance().addSwordType(SwordType.BROKEN).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE_SILVERBAMBOO.get()), has((ItemLike)SlashBladeItems.SLASHBLADE_SILVERBAMBOO.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.TACHI.location()).pattern("  P")
			.pattern(" B ").pattern("S  ")
			.define('P', (ItemLike)SlashBladeItems.PROUDSOUL_SPHERE.get())
			.define('S', Items.IRON_SWORD)
			.define('B',
				SlashBladeIngredient.of((ItemLike)SlashBladeItems.SLASHBLADE_SILVERBAMBOO.get(),
					RequestDefinition.Builder.newInstance().addSwordType(SwordType.BROKEN).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE_SILVERBAMBOO.get()), has((ItemLike)SlashBladeItems.SLASHBLADE_SILVERBAMBOO.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.BLUE.location()).pattern("BCI")
			.pattern("CI ").pattern("SL ")
			.define('B', Items.BLUE_DYE)
			.define('C', Items.COAL_BLOCK)
			.define('I', (ItemLike)SlashBladeItems.PROUDSOUL_INGOT.get())
			.define('S', Items.STICK)
			.define('L', Items.STRING)
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.PROUDSOUL_INGOT.get()), has((ItemLike)SlashBladeItems.PROUDSOUL_INGOT.get()))
			.save(output);

		// BladeMaster blades
		buildBladeMasterRecipes(output);

		// Dark Raven: Snow Crow
		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.SNOW_CROW.location()).pattern(" FQ")
			.pattern("SQ ").pattern("B  ")
			.define('F', Items.FEATHER)
			.define('S', Items.SNOWBALL)
			.define('Q', Items.QUARTZ_BLOCK)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeBuiltInRegistry.DOUTANUKI.location()).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		// Fluorescent Bar
		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.FLUORESCENT_BAR.location()).pattern(" PS")
			.pattern("PGP").pattern("SP ")
			.define('P', Items.PAPER)
			.define('G', Items.GLASS)
			.define('S', (ItemLike)SlashBladeItems.PROUDSOUL.get())
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.PROUDSOUL.get()), has((ItemLike)SlashBladeItems.PROUDSOUL.get()))
			.save(output);

		// Frost Wolf
		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.FROSTY_CHERRY.location()).pattern(" ID")
			.pattern("SP ").pattern("BQ ")
			.define('I', Items.ICE)
			.define('D', Items.BLUE_DYE)
			.define('S', Items.SNOW_BLOCK)
			.define('P', (ItemLike)SlashBladeItems.PROUDSOUL_SPHERE.get())
			.define('Q', Items.QUARTZ)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeBuiltInRegistry.DOUTANUKI.location()).refineCount(10)
					.addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.FIRE_PROTECTION), 1))
					.build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.FROST_WOLF.location()).pattern(" ID")
			.pattern("SP ").pattern("BQ ")
			.define('I', Items.ICE)
			.define('D', Items.BLUE_DYE)
			.define('S', Items.SNOW_BLOCK)
			.define('P', (ItemLike)SlashBladeItems.PROUDSOUL_SPHERE.get())
			.define('Q', Items.QUARTZ)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeBuiltInRegistry.MURAMASA.location()).refineCount(25)
					.addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.FIRE_PROTECTION), 1))
					.build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.YUKARI.location()).pattern("ISI")
			.pattern("SBS").pattern("ISI")
			.define('I', (ItemLike)SlashBladeItems.PROUDSOUL_INGOT.get())
			.define('S', (ItemLike)SlashBladeItems.PROUDSOUL_SPHERE.get())
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeBuiltInRegistry.TUKUMO.location()).killCount(1000)
					.addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.FIRE_ASPECT), 1))
					.build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.KIRISAYA.location()).pattern("DID")
			.pattern("SBS").pattern("IDI")
			.define('D', Items.MUSIC_DISC_13)
			.define('I', Items.GOLDEN_APPLE)
			.define('S', (ItemLike)SlashBladeItems.PROUDSOUL_SPHERE.get())
			.define('B',
				SlashBladeIngredient.of((ItemLike)SlashBladeItems.SLASHBLADE_SILVERBAMBOO.get(), RequestDefinition.Builder.newInstance()
					.proudSoul(10000).killCount(1000).refineCount(1).addSwordType(SwordType.BROKEN)
					.addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.SHARPNESS), 3))
					.build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE_SILVERBAMBOO.get()), has((ItemLike)SlashBladeItems.SLASHBLADE_SILVERBAMBOO.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.LAEMMLE.location()).pattern("XGO")
			.pattern("GBG").pattern("QGX")
			.define('G', Tags.Items.INGOTS_GOLD)
			.define('X', Ingredient.of(Items.POTION))
			.define('Q', Items.QUARTZ_BLOCK)
			.define('O', Tags.Items.OBSIDIANS)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeBuiltInRegistry.MURAMASA.location()).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.TBOEN.location()).pattern("SSS")
			.pattern("SBS").pattern("SSS")
			.define('S', (ItemLike)SlashBladeItems.PROUDSOUL.get())
			.define('B', (ItemLike)SlashBladeItems.SLASHBLADE_WHITE.get())
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE_WHITE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE_WHITE.get()))
			.save(output);
	}

	private void buildConditionalEnergyblade(RecipeOutput output) {
		// HF Murasama
		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.HF_MURASAMA.location())
			.pattern(" RI").pattern("RBG").pattern("SL ")
			.define('S', (ItemLike)SlashBladeItems.PROUDSOUL_CRYSTAL.get())
			.define('I', Tags.Items.INGOTS_IRON)
			.define('G', Tags.Items.GUNPOWDERS)
			.define('R', Tags.Items.STORAGE_BLOCKS_REDSTONE)
			.define('L', Items.LEVER)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeBuiltInRegistry.MURAMASA.location()).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output.withConditions(modLoaded("energyblade")), SlashBladeAddon.prefix("murasama_blade"));

		// Wanderer HF
		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.WANDERER_HF.location())
			.pattern("  I").pattern("QI ").pattern("BC ")
			.define('C', (ItemLike)SlashBladeItems.PROUDSOUL_CRYSTAL.get())
			.define('I', Tags.Items.DUSTS_REDSTONE)
			.define('Q', Tags.Items.GEMS_QUARTZ)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeAddonBuiltInRegistry.WANDERER.location()).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output.withConditions(modLoaded("energyblade")), SlashBladeAddon.prefix("wanderer_hf"));
	}

	private void buildTofuCraftRecipes(RecipeOutput output) {
		// Tofu Diamond upgrade
		SlashBladeSmithingRecipeBuilder.smithing(
			Ingredient.of(TofuItems.TOFU_UPGRADE_SMITHING_TEMPLATE.get()),
			SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
				.name(ResourceLocation.fromNamespaceAndPath(SlashBladeAddon.MODID, "slashblade_tofu_metal")).build()),
			Ingredient.of(TofuBlocks.DIAMONDTOFU.get()),
			RecipeCategory.COMBAT,
			ResourceLocation.fromNamespaceAndPath(SlashBladeAddon.MODID, "slashblade_tofu_diamond")
		).save(output, SlashBladeAddon.prefix("tofu_diamond_blade"));

		// Tofu Metal blade
		SlashBladeShapedRecipeBuilder.shaped((ItemLike)SBATofuCraftItems.TOFUMETAL_SLASHBLADE.get())
			.pattern(" ST").pattern("ST ").pattern("WR ")
			.define('S', TofuItems.TOFUISHI.get())
			.define('R', Tags.Items.STRINGS)
			.define('W', Tags.Items.RODS_WOODEN)
			.define('T', TofuItems.TOFUMETAL.get())
			.unlockedBy(getHasName((ItemLike)SBATofuCraftItems.TOFUISHI_SLASHBLADE.get()), has((ItemLike)SBATofuCraftItems.TOFUISHI_SLASHBLADE.get()))
			.save(output);

		// Tofu Ishi blade
		SlashBladeShapedRecipeBuilder.shaped((ItemLike)SBATofuCraftItems.TOFUISHI_SLASHBLADE.get())
			.pattern(" SS").pattern("SS ").pattern("WR ")
			.define('S', TofuItems.TOFUISHI.get())
			.define('R', Tags.Items.STRINGS)
			.define('W', Tags.Items.RODS_WOODEN)
			.unlockedBy(getHasName(Items.WOODEN_SWORD), has(Items.WOODEN_SWORD))
			.save(output);
	}

	private void buildBladeMasterRecipes(RecipeOutput output) {
		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.GREEN_MIST.location()).pattern("PRE")
			.pattern("RE ").pattern("BGC")
			.define('P', (ItemLike)SlashBladeItems.PROUDSOUL_SPHERE.get())
			.define('R', Items.REDSTONE_BLOCK)
			.define('E', Items.EMERALD_BLOCK)
			.define('G', Items.GOLD_BLOCK)
			.define('C', Items.CHERRY_LEAVES)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeBuiltInRegistry.MURAMASA.location()).killCount(1000).proudSoul(10000)
					.refineCount(25).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.AQUABLAZE.location()).pattern("PRW")
			.pattern("RL ").pattern("BGC")
			.define('P', (ItemLike)SlashBladeItems.PROUDSOUL_SPHERE.get())
			.define('R', Items.REDSTONE_BLOCK)
			.define('W', Items.WATER_BUCKET)
			.define('L', Items.LAVA_BUCKET)
			.define('G', Items.GOLD_BLOCK)
			.define('C', Items.CHERRY_LEAVES)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeBuiltInRegistry.MURAMASA.location()).killCount(1000).proudSoul(10000)
					.refineCount(25).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);

		SlashBladeShapedRecipeBuilder.shaped(SlashBladeAddonBuiltInRegistry.MOONLIGHT_CHERRY.location()).pattern("PRQ")
			.pattern("RL ").pattern("BGC")
			.define('P', (ItemLike)SlashBladeItems.PROUDSOUL_SPHERE.get())
			.define('R', Items.REDSTONE_BLOCK)
			.define('Q', Items.QUARTZ_BLOCK)
			.define('L', Items.GLOWSTONE)
			.define('G', Items.GOLD_BLOCK)
			.define('C', Items.CHERRY_LEAVES)
			.define('B',
				SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
					.name(SlashBladeBuiltInRegistry.MURAMASA.location()).killCount(1000).proudSoul(10000)
					.refineCount(25).build()))
			.unlockedBy(getHasName((ItemLike)SlashBladeItems.SLASHBLADE.get()), has((ItemLike)SlashBladeItems.SLASHBLADE.get()))
			.save(output);
	}

	private Holder<Enchantment> getEnchantmentID(ResourceKey<Enchantment> enchantmentKey) {
		return ((RegistryLookup)this.lookup.join().lookup(Registries.ENCHANTMENT).orElseThrow()).getOrThrow(enchantmentKey);
	}
}
