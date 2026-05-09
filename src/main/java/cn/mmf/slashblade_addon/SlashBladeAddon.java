package cn.mmf.slashblade_addon;

import cn.mmf.slashblade_addon.compat.SBATofuCraftItems;
import cn.mmf.slashblade_addon.registry.SBAComboStateRegistry;
import cn.mmf.slashblade_addon.registry.SBASlashArtsRegistry;
import cn.mmf.slashblade_addon.registry.SBASpecialEffectsRegistry;
import cn.mmf.slashblade_addon.registry.SBAEntitiesRegistry;
import com.mojang.logging.LogUtils;

import mods.flammpfeil.slashblade.client.renderer.entity.DriveRenderer;
import mods.flammpfeil.slashblade.client.renderer.entity.SummonedSwordRenderer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.RegisterEvent;

import org.slf4j.Logger;

@Mod(SlashBladeAddon.MODID)
public class SlashBladeAddon {
    public static final String MODID = "slashblade_addon";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SlashBladeAddon(IEventBus modBus) {
        modBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);

        modBus.addListener(this::register);
        modBus.addListener(this::onRegisterRenderers);

        SBASlashArtsRegistry.SLASH_ARTS.register(modBus);
        SBAComboStateRegistry.COMBO_STATES.register(modBus);
        SBASpecialEffectsRegistry.SPECIAL_EFFECT.register(modBus);
    }

    public static ResourceLocation prefix(String path) {
        return ResourceLocation.of(MODID, path);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    public void register(RegisterEvent event) {
        if (ModList.get().isLoaded("tofucraft")) {
            SBATofuCraftItems.register(event);
        }
        SBAEntitiesRegistry.register(event);
    }

    public void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerEntityRenderer(SBAEntitiesRegistry.BlisteringSwords, SummonedSwordRenderer::new);
        event.registerEntityRenderer(SBAEntitiesRegistry.SpiralEdgeSwords, SummonedSwordRenderer::new);
        event.registerEntityRenderer(SBAEntitiesRegistry.GaleSwords, SummonedSwordRenderer::new);
        event.registerEntityRenderer(SBAEntitiesRegistry.LightingSwords, SummonedSwordRenderer::new);
        event.registerEntityRenderer(SBAEntitiesRegistry.WaterDrive, DriveRenderer::new);
    }

}
