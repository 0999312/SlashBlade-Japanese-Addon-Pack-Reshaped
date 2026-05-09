package cn.mmf.slashblade_addon.compat;

import cn.mmf.slashblade_addon.registry.SBAComboStateRegistry;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.compat.playerAnim.PlayerAnimationOverrider;
import mods.flammpfeil.slashblade.compat.playerAnim.VmdAnimation;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.EventBusSubscriber.Bus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(bus = Bus.MOD, value = Dist.CLIENT)
public class PlayerAnimationRegisterEvent {
    private static final ResourceLocation MotionLocation = ResourceLocation.fromNamespaceAndPath(SlashBlade.MODID,
            "model/pa/player_motion.vmd");
    
	@SubscribeEvent
	public static void onRegisterPlayerAnim(FMLClientSetupEvent event) {
		if (ModList.get().isLoaded("playeranimator")) {
			PlayerAnimationOverrider.getInstance().getAnimation().put(SBAComboStateRegistry.RAPID_BLISTERING_SWORDS.getId(), 
					new VmdAnimation(MotionLocation, 400, 488, false));
			PlayerAnimationOverrider.getInstance().getAnimation().put(SBAComboStateRegistry.SPIRAL_EDGE.getId(), 
					new VmdAnimation(MotionLocation, 400, 488, false));
			PlayerAnimationOverrider.getInstance().getAnimation().put(SBAComboStateRegistry.GALE_SWORDS.getId(), 
					new VmdAnimation(MotionLocation, 400, 488, false));
			
			PlayerAnimationOverrider.getInstance().getAnimation().put(SBAComboStateRegistry.WATER_DRIVE.getId(), 
					new VmdAnimation(MotionLocation, 400, 488, false));
			PlayerAnimationOverrider.getInstance().getAnimation().put(SBAComboStateRegistry.LIGHTING_SWORDS.getId(), 
					new VmdAnimation(MotionLocation, 400, 488, false));
			PlayerAnimationOverrider.getInstance().getAnimation().put(SBAComboStateRegistry.FIRE_SPIRAL.getId(), 
					new VmdAnimation(MotionLocation, 400, 488, false));
		}
	}
}
