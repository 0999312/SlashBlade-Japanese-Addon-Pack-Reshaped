# Phase 6: Client Systems — Research

## Current State

### CLIENT-01: Client Registration Handler

`SJAPClientHandler.java` already uses NeoForge patterns:
- `@EventBusSubscriber(value = Dist.CLIENT)` — NeoForge
- `FMLClientSetupEvent` for item property registration — NeoForge
- `ModifyBakingResult` for model baking — NeoForge
- `BuildCreativeModeTabContentsEvent` for creative tab — NeoForge
- `ItemProperties.register()` with `ClampedItemPropertyFunction` — standard Minecraft API

No Forge-specific patterns remain (`@OnlyIn` removed, `DistExecutor` not used).

### CLIENT-02: Item Model Properties / Model Baking

Item properties registered via `ItemProperties.register()` (standard 1.21.1 API) with two properties:
- `"slashblade:user"` — sets `BladeModel.user` for entity-aware rendering

Model baking uses `ClientHandler.bakeBlade()` (SlashBlade API, not Forge-specific).
All OBJ models are static assets in `src/main/resources/assets/slashblade_addon/model/` — no code changes needed.

### CLIENT-03: Entity Renderers

No custom entity renderers in this mod. All 5 entity types extend SlashBlade base classes which handle their own rendering:
- `BlisteringSwordsEntity` → `EntityAbstractSummonedSword`
- `GaleSwordsEntity` → `BlisteringSwordsEntity`
- `LightingSwordEntity` → `BlisteringSwordsEntity`
- `SpiralEdgeSwordsEntity` → `EntityAbstractSummonedSword`
- `EntityWaterDrive` → `EntityDrive`

No `EntityRenderersEvent` registration needed — SlashBlade registers its own renderers.

### CLIENT-04: Particle Registration

No custom particles exist in this mod. CLIENT-04 is not applicable.

### Phase Goal Assessment

Roadmap success criteria:
1. "All 18 OBJ models render correctly in-game" — OBJ models are vanilla assets, rendering is handled by SlashBlade
2. "Entity renderers display summoned sword entities" — handled by SlashBlade base classes
3. "Particles (if any) render correctly" — no custom particles
4. "Item model properties work (sheath state, etc.)" — already using standard Minecraft `ItemProperties`

**Conclusion:** All CLIENT requirements are already satisfied with zero code changes needed.
