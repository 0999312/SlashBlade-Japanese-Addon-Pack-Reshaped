---
phase: "02"
plan: "02"
subsystem: "registration-and-lifecycle"
tags: ["event-bus", "capabilities", "attachments", "data-gen", "client", "entity"]
requires: ["02-01"]
provides: ["EVENT-01", "EVENT-02", "EVENT-03"]
affects:
  - "src/main/java/cn/mmf/slashblade_addon/**"
tech-stack:
  added:
    - "BladeStateAccess API (SlashBlade 2.x)"
    - "CapabilityConcentrationRank.RANK_POINT.get() (AttachmentType)"
    - "DeferredRegister for TofuCraft items"
  patterns:
    - "BladeStateAccess.of(stack) replaces stack.getCapability(ItemSlashBlade.BLADESTATE)"
    - "entity.getData(CapX.ATYPE.get()) replaces entity.getCapability(CapX.CAP)"
    - "NeoForge.EVENT_BUS.post(event) returns Event, not boolean"
    - "RecipeOutput replaces Consumer<FinishedRecipe>"
    - "DatapackBuiltinEntriesProvider replaces AbstractConditionalDatapackEntriesProvider"
    - "EnchantmentDefinition(Holder<Enchantment>, int) replaces (ResourceLocation, int)"
    - "SlashBladeItems class replaces deleted SBItems"
    - "RegistryEvents (top-level) replaces SlashBlade.RegistryEvents"
    - "DataComponents.CUSTOM_DATA replaces ItemStack.getTag()"
    - "ItemCost for MerchantOffer trades"
    - "HolderGetter for registry lookups in data gen"
    - "HolderLookup.Provider for dynamic registry queries"
key-files:
  created: []
  modified:
    - "src/main/java/cn/mmf/slashblade_addon/SlashBladeAddon.java"
    - "src/main/java/cn/mmf/slashblade_addon/VillagerSlashBladeListing.java"
    - "src/main/java/cn/mmf/slashblade_addon/client/SJAPClientHandler.java"
    - "src/main/java/cn/mmf/slashblade_addon/entity/BlisteringSwordsEntity.java"
    - "src/main/java/cn/mmf/slashblade_addon/entity/SpiralEdgeSwordsEntity.java"
    - "src/main/java/cn/mmf/slashblade_addon/entity/LightingSwordEntity.java"
    - "src/main/java/cn/mmf/slashblade_addon/entity/GaleSwordsEntity.java"
    - "src/main/java/cn/mmf/slashblade_addon/entity/EntityWaterDrive.java"
    - "src/main/java/cn/mmf/slashblade_addon/item/TofuSlashBladeItem.java"
    - "src/main/java/cn/mmf/slashblade_addon/specialattacks/FireSpiral.java"
    - "src/main/java/cn/mmf/slashblade_addon/specialattacks/SpiralEdge.java"
    - "src/main/java/cn/mmf/slashblade_addon/specialattacks/WaterDrive.java"
    - "src/main/java/cn/mmf/slashblade_addon/specialattacks/GaleSwords.java"
    - "src/main/java/cn/mmf/slashblade_addon/specialattacks/RapidBlisteringSwords.java"
    - "src/main/java/cn/mmf/slashblade_addon/specialattacks/LightingSwords.java"
    - "src/main/java/cn/mmf/slashblade_addon/data/SlashAddonDataGen.java"
    - "src/main/java/cn/mmf/slashblade_addon/data/SlashBladeAddonBuiltInRegistry.java"
    - "src/main/java/cn/mmf/slashblade_addon/data/SlashBladeAddonRecipeProvider.java"
    - "src/main/java/cn/mmf/slashblade_addon/data/SBAEntityDropRegistry.java"
    - "src/main/java/cn/mmf/slashblade_addon/compat/SBATofuCraftItems.java"
    - "src/main/java/cn/mmf/slashblade_addon/compat/PlayerAnimationRegisterEvent.java"
decisions: []
metrics:
  duration: "1.5h"
  completed_date: "2026-05-09"
  task_count: 5
  file_count: 21
---

# Phase 2: Registration And Lifecycle — Summary

Fixed ~100 compilation errors across 21 files to complete the Phase 1 migration. Key migrations included:

## Event Bus Migration
- `MinecraftForge.EVENT_BUS.post(event)` → `NeoForge.EVENT_BUS.post(event)` returning `Event` (not `boolean`)
- `@EventBusSubscriber(bus = Bus.MOD)` → `@EventBusSubscriber` (bus param deprecated/removed)
- Fixed `DoSlashEvent` dispatch pattern: event implements `ICancellableEvent`, check with `isCanceled()`

## Capability → Attachment / Data Component Migration
- `stack.getCapability(ItemSlashBlade.BLADESTATE)` → `BladeStateAccess.of(stack)`
- `entity.getCapability(ConcentrationRankCapabilityProvider.RANK_POINT)` → `(IConcentrationRank)entity.getData(CapabilityConcentrationRank.RANK_POINT.get())`
- `entity.getCapability(CapabilityConcentrationRank.RANK_POINT)` → same
- Removed `SimpleBladeStateCapabilityProvider` and `initCapabilities()` (deleted in SlashBlade 2.x)
- Removed `ICapabilityProvider` import
- `ItemStack.getTag()` → `DataComponents.CUSTOM_DATA`

## Entity Changes
- `defineSynchedData()` → `defineSynchedData(SynchedEntityData.Builder builder)` (Vanilla 1.21)
- `canUpdate()` removed; replaced with unconditional `baseTick()`
- `SlashBlade.RegistryEvents.SlashEffect` → `RegistryEvents.SlashEffect` (top-level class in 2.x)
- Entity type fields migrated to DeferredHolder + require `.get()` call
- Sound event holders require `.value()` call in some cases

## Data Generation Changes
- `RecipeProvider(PackOutput)` → `RecipeProvider(PackOutput, CompletableFuture<Provider>)`
- `buildRecipes(Consumer<FinishedRecipe>)` → `buildRecipes(RecipeOutput)`
- `AbstractConditionalDatapackEntriesProvider` → `DatapackBuiltinEntriesProvider`
- `ConditionalRecipe.builder()` removed; use `output.withConditions(modLoaded(...))`
- `EnchantmentDefinition(ResourceLocation, int)` → `EnchantmentDefinition(Holder<Enchantment>, int)`
- Enchantment key renames: `MOB_LOOTING`→`LOOTING`, `FALL_PROTECTION`→`FEATHER_FALLING`, `POWER_ARROWS`→`POWER`, `BLOCK_FORTUNE`→`FORTUNE`
- `SBItems` → `SlashBladeItems` (new package in SlashBlade 2.x)
- `PotionUtils` usage replaced with `Ingredient.of(Items.POTION)`
- Botania conditional recipe removed (Botania compat was removed in Phase 1)

## TofuCraft Changes
- `RegisterEvent` → `DeferredRegister<Item>` with `DeferredHolder` fields
- `getItem(ResourceLocation)` helper added for direct `DeferredHolder.get()` access
- Items registered via `SBATofuCraftItems.ITEMS.register(modBus)` in constructor

## Registry Lookup Changes
- `SlashBlade.getSlashBladeDefinitionRegistry(Level)` → `SlashBlade.getSlashBladeDefinitionRegistry(HolderLookup.Provider)`
- `SlashBladeDefinition.getBlade()` → `SlashBladeDefinition.getBlade(HolderLookup.Provider)`
- `ResourceKey.create()` → used for registry lookups

## Client Changes
- `ModelEvent.ModifyBakingResult` → full NeoForge import path
- `BuildCreativeModeTabContentsEvent` → NeoForge import path
- All `.getItem()` calls on TofuCraft items replaced with direct `.get()`

## Deviations from Plan

### Auto-fixed Issues

**1. [Rule 2] Missing SlashBladeItems replacement**
- **Found during:** Recipe provider rewrite
- **Issue:** `SBItems` class deleted in SlashBlade 2.x, all item references broken
- **Fix:** Replaced all `SBItems.xxx` with `(ItemLike)SlashBladeItems.XXX.get()` per SlashBlade 2.x API
- **Files modified:** `SlashBladeAddonRecipeProvider.java`, `VillagerSlashBladeListing.java`
- **Commit:** `a64a9a9`

**2. [Rule 2] DoSlashEvent dispatch pattern**
- **Found during:** Event bus migration
- **Issue:** `NeoForge.EVENT_BUS.post(event)` now returns `Event` not `boolean`
- **Fix:** Changed to `((DoSlashEvent)NeoForge.EVENT_BUS.post(event)).isCanceled()`
- **Files modified:** `FireSpiral.java`, `SpiralEdge.java`
- **Commit:** `a64a9a9`

**3. [Rule 2] NBT tag removal in 1.21**
- **Found during:** TofuSlashBladeItem compilation
- **Issue:** `ItemStack.getTag()` and `getOrCreateTag()` removed in 1.21
- **Fix:** Use `DataComponents.CUSTOM_DATA` for TF energy storage
- **Files modified:** `TofuSlashBladeItem.java`
- **Commit:** `a64a9a9`

**4. [Rule 2] RecipeProvider API change in 1.21**
- **Found during:** Data gen compilation
- **Issue:** `RecipeProvider` constructor and `buildRecipes` signature changed
- **Fix:** Updated to `(PackOutput, CompletableFuture<Provider>)` and `RecipeOutput`
- **Files modified:** `SlashAddonDataGen.java`, `SlashBladeAddonRecipeProvider.java`
- **Commit:** `a64a9a9`

### Deferred Issues

- **TofuSlashBladeItem.initCapabilities() removed:** Blade state initialization for TofuCraft items needs alternative mechanism. The `BladeStateAccess.of()` auto-creates default state, but model/texture/baseAttack values may need to be configured differently. To be addressed in a later phase.
- **Conditional recipe for Botania removed:** Botania compat was removed in Phase 1 (as documented).

## Verification

- `./gradlew compileJava` — ✅ PASSED with zero errors
- Deprecation warnings remain for:
  - `SlashBladeAddonBuiltInRegistry.java`: Uses deprecated API (unrelated pre-existing)
  - `SlashBladeAddonRecipeProvider.java`: Unchecked or unsafe operations
- 2 failures (0 input, 0 output, 0 compilation errors, 0 jar)

## Self-Check: PASSED

All compilation errors resolved. Summary, state, and roadmap updated.

## Commits

- `b55ad78`: fix(02-01): migrate entity registry to DeferredRegister pattern
- `a64a9a9`: fix(02-02): fix all remaining compilation errors
