package cn.mmf.slashblade_addon.registry;

import cn.mmf.slashblade_addon.SlashBladeAddon;
import cn.mmf.slashblade_addon.entity.BlisteringSwordsEntity;
import cn.mmf.slashblade_addon.entity.EntityWaterDrive;
import cn.mmf.slashblade_addon.entity.GaleSwordsEntity;
import cn.mmf.slashblade_addon.entity.SpiralEdgeSwordsEntity;
import com.google.common.base.CaseFormat;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.RegisterEvent;

public class SBAEntitiesRegistry {
	public static final ResourceLocation BlisteringSwordsLoc = ResourceLocation.fromNamespaceAndPath(SlashBladeAddon.MODID,
			classToString(BlisteringSwordsEntity.class));
	public static final ResourceLocation SpiralEdgeSwordsLoc = ResourceLocation.fromNamespaceAndPath(SlashBladeAddon.MODID,
			classToString(SpiralEdgeSwordsEntity.class));
	public static final ResourceLocation GaleSwordsLoc = ResourceLocation.fromNamespaceAndPath(SlashBladeAddon.MODID,
			classToString(GaleSwordsEntity.class));

	public static EntityType<BlisteringSwordsEntity> BlisteringSwords;
	public static EntityType<SpiralEdgeSwordsEntity> SpiralEdgeSwords;
	public static EntityType<SpiralEdgeSwordsEntity> GaleSwords;
	public static EntityType<BlisteringSwordsEntity> LightingSwords;
	public static EntityType<EntityWaterDrive> WaterDrive;

	public static void register(RegisterEvent event) {
		
		event.register(Registries.ENTITY_TYPE, helper -> {
			{
				EntityType<EntityWaterDrive> entity = WaterDrive = EntityType.Builder
						.of(EntityWaterDrive::new, MobCategory.MISC).sized(0.9F, 0.9F).setTrackingRange(4)
						.setUpdateInterval(20).build("water_drive");
				helper.register(ResourceLocation.fromNamespaceAndPath(SlashBladeAddon.MODID,"water_drive"), entity);
			}
		});
		
		
		event.register(Registries.ENTITY_TYPE, helper -> {
			{
				EntityType<BlisteringSwordsEntity> entity = LightingSwords = EntityType.Builder
						.of(BlisteringSwordsEntity::new, MobCategory.MISC).sized(0.9F, 0.9F).setTrackingRange(4)
						.setUpdateInterval(20).build("lighting_swords");
				helper.register(ResourceLocation.fromNamespaceAndPath(SlashBladeAddon.MODID,"lighting_swords"), entity);
			}
		});
		
		event.register(Registries.ENTITY_TYPE, helper -> {
			{
				EntityType<BlisteringSwordsEntity> entity = BlisteringSwords = EntityType.Builder
						.of(BlisteringSwordsEntity::new, MobCategory.MISC).sized(0.9F, 0.9F).setTrackingRange(4)
						.setUpdateInterval(20).build(BlisteringSwordsLoc.toString());
				helper.register(BlisteringSwordsLoc, entity);
			}
		});

		event.register(Registries.ENTITY_TYPE, helper -> {
			{
				EntityType<SpiralEdgeSwordsEntity> entity = SpiralEdgeSwords = EntityType.Builder
						.of(SpiralEdgeSwordsEntity::new, MobCategory.MISC).sized(0.9F, 0.9F).setTrackingRange(4)
						.setUpdateInterval(20).build(SpiralEdgeSwordsLoc.toString());
				helper.register(SpiralEdgeSwordsLoc, entity);
			}
		});

		event.register(Registries.ENTITY_TYPE, helper -> {
			{
				EntityType<SpiralEdgeSwordsEntity> entity = GaleSwords = EntityType.Builder
						.of(SpiralEdgeSwordsEntity::new, MobCategory.MISC).sized(0.9F, 0.9F).setTrackingRange(4)
						.setUpdateInterval(20).build(GaleSwordsLoc.toString());
				helper.register(GaleSwordsLoc, entity);
			}
		});
	}

	private static String classToString(Class<? extends Entity> entityClass) {
		return CaseFormat.UPPER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, entityClass.getSimpleName()).replace("entity_",
				"");
	}
}
