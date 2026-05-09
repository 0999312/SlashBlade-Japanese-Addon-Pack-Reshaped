package cn.mmf.slashblade_addon.registry;

import cn.mmf.slashblade_addon.SlashBladeAddon;
import cn.mmf.slashblade_addon.entity.BlisteringSwordsEntity;
import cn.mmf.slashblade_addon.entity.EntityWaterDrive;
import cn.mmf.slashblade_addon.entity.GaleSwordsEntity;
import cn.mmf.slashblade_addon.entity.LightingSwordEntity;
import cn.mmf.slashblade_addon.entity.SpiralEdgeSwordsEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SBAEntitiesRegistry {
	public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister
			.create(Registries.ENTITY_TYPE, SlashBladeAddon.MODID);

	public static final DeferredHolder<EntityType<?>, EntityType<BlisteringSwordsEntity>> BlisteringSwords = ENTITY_TYPES
			.register("blistering_swords",
					() -> EntityType.Builder.<BlisteringSwordsEntity>of(BlisteringSwordsEntity::new, MobCategory.MISC)
							.sized(0.9F, 0.9F).setTrackingRange(4).setUpdateInterval(20)
							.build("blistering_swords"));

	public static final DeferredHolder<EntityType<?>, EntityType<SpiralEdgeSwordsEntity>> SpiralEdgeSwords = ENTITY_TYPES
			.register("spiral_edge_swords",
					() -> EntityType.Builder.<SpiralEdgeSwordsEntity>of(SpiralEdgeSwordsEntity::new, MobCategory.MISC)
							.sized(0.9F, 0.9F).setTrackingRange(4).setUpdateInterval(20)
							.build("spiral_edge_swords"));

	public static final DeferredHolder<EntityType<?>, EntityType<BlisteringSwordsEntity>> GaleSwords = ENTITY_TYPES
			.register("gale_swords",
					() -> EntityType.Builder.<BlisteringSwordsEntity>of(GaleSwordsEntity::new, MobCategory.MISC)
							.sized(0.9F, 0.9F).setTrackingRange(4).setUpdateInterval(20)
							.build("gale_swords"));

	public static final DeferredHolder<EntityType<?>, EntityType<BlisteringSwordsEntity>> LightingSwords = ENTITY_TYPES
			.register("lighting_swords",
					() -> EntityType.Builder.<BlisteringSwordsEntity>of(BlisteringSwordsEntity::new, MobCategory.MISC)
							.sized(0.9F, 0.9F).setTrackingRange(4).setUpdateInterval(20)
							.build("lighting_swords"));

	public static final DeferredHolder<EntityType<?>, EntityType<EntityWaterDrive>> WaterDrive = ENTITY_TYPES
			.register("water_drive",
					() -> EntityType.Builder.<EntityWaterDrive>of(EntityWaterDrive::new, MobCategory.MISC)
							.sized(0.9F, 0.9F).setTrackingRange(4).setUpdateInterval(20)
							.build("water_drive"));
}
