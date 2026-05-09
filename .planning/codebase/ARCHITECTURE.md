# ARCHITECTURE.md — System Architecture

**Date:** 2026-05-09
**Focus:** arch
**Scope:** full repo

## Architectural Pattern

This mod follows the **Minecraft Forge mod event-driven architecture** with a layered package structure:

```
[Mod Entry Point] -> [Registries] -> [Content (Entities / Items / Attacks)]
                                       |
                              [Data Generation] -> [Output JSONs]
                                       |
                              [Compat Layer] -> [Optional Mod APIs]
```

It is a **content addon** for SlashBlade: Resharpened — it adds blades, combat mechanics, and visual effects by registering them through the SlashBlade API. It does not introduce new core gameplay systems; it extends existing ones.

## Key Architectural Decisions

| Decision | Rationale |
|----------|-----------|
| **No capability/network usage** (in this mod) | SlashBlade handles all state sync and network; this mod only registers content |
| **Conditional compat via `ModList.get().isLoaded()`** | Avoids hard dependencies on optional mods (Botania, TofuCraft) |
| **Data-driven blade definitions** | Blades defined via `BootstrapContext<SlashBladeDefinition>` and generated to JSON |
| **DeferredRegister for custom registries** | Standard Forge pattern for SlashArts, ComboStates, SpecialEffects |
| **RegisterEvent for vanilla registries** | Entities and items registered via `RegisterEvent` (older Forge pattern) |
| **Separate compat package** | All optional mod integration isolated in `compat/` and `compat/botania/` |

## Layers

### 1. Entry Point Layer
- **`SlashBladeAddon.java`** `@Mod("slashblade_addon")`
  - Creates mod event bus from `FMLJavaModLoadingContext`
  - Registers all `DeferredRegister` instances (always-active ones + conditional Botania ones)
  - Attaches `commonSetup`, `register`, `onRegisterRenderers` listeners

### 2. Registry Layer
- **`SBASlashArtsRegistry`** — `DeferredRegister<SlashArts>` (6 entries)
- **`SBAComboStateRegistry`** — `DeferredRegister<ComboState>` (12 entries: 6 states + 6 end states)
- **`SBASpecialEffectsRegistry`** — `DeferredRegister<SpecialEffect>` (1 entry: Burst Drive)
- **`SBAEntitiesRegistry`** — Entity types via `RegisterEvent` + `ForgeRegistries.Keys.ENTITY_TYPES` (5 entries)
- **`SBATofuCraftItems`** — Items via `RegisterEvent` (3 entries, conditional)
- **`SBABotaniaCompat`** — 3 more DeferredRegisters (conditional)

### 3. Content Layer
- **Entities** (`entity/`): 5 entity classes extending SlashBlade base classes
- **Items** (`item/`): 1 item class extending `ItemSlashBlade`
- **Special Attacks** (`specialattacks/`): 6 slash art implementations
- **Special Effects** (`specialeffect/`): 1 special effect implementation

### 4. Data Generation Layer
- **`SlashAddonDataGen`** — `GatherDataEvent` listener, sets up `RegistrySetBuilder`
- **`SlashBladeAddonBuiltInRegistry`** — 21 `ResourceKey<SlashBladeDefinition>` with full stats
- **`SlashBladeAddonRecipeProvider`** — Shaped recipes for all blades with conditional mod support
- **`SBAEntityDropRegistry`** — Entity loot drops (2 entries)

### 5. Compat Layer
- **`compat/`** — TofuCraft items, Player Animation registration
- **`compat/botania/`** — Botania-specific combos, slash arts, special effects

### 6. Client Layer
- **`client/SJAPClientHandler`** — Item properties, model baking, creative tab

### 7. Common Event Layer
- **`CommonEventHandler`** — Villager trade registration
- **`VillagerSlashBladeListing`** — Trade listing implementation

## Data Flow

### Startup Registration Flow
```
@Mod constructor
  -> Create mod event bus
  -> Register DeferredRegisters (always: SlashArts, ComboStates, SpecialEffects)
  -> If Botania loaded: register Botania compat DeferredRegisters
  -> Attach listeners: commonSetup, register (RegisterEvent), onRegisterRenderers

RegisterEvent fires
  -> If TofuCraft loaded: register TofuCraft items
  -> Register all 5 entity types
```

### Runtime Attack Flow
```
Player uses blade with slash art
  -> SlashBlade detects combo state -> triggers slash art class
  -> Slash art spawns entities (summoned swords, projectiles)
  -> Entities track targets, apply effects (damage, stun, explosion, lightning)
  -> Special effects fire on DoSlashEvent (e.g., BurstDrive triggers extra slash)
```

### Data Generation Flow
```
Gradle runData task
  -> GatherDataEvent fires
  -> RegistrySetBuilder defines SlashBladeDefinitions + EntityDrops
  -> RecipeProvider generates shaped recipes
  -> Output: src/generated/resources/data/slashblade_addon/
```

## Event Bus Architecture

| Event Bus | Classes Using It |
|-----------|-----------------|
| **Mod Event Bus** | `SlashBladeAddon` (constructor), `SJAPClientHandler` (via `@EventBusSubscriber`), `SlashAddonDataGen` (via `@EventBusSubscriber`) |
| **Forge Event Bus** | `SlashBladeAddon` (register self), `CommonEventHandler` (via `@EventBusSubscriber`), `BurstDrive` (via `@EventBusSubscriber`) |

Forge API classes used for event subscription:
- `FMLJavaModLoadingContext.get().getModEventBus()` — constructor injection
- `MinecraftForge.EVENT_BUS.register()` — manual registration
- `@Mod.EventBusSubscriber` — static listener containers

## Conditional Mod Loading Strategy

```
SlashBladeAddon constructor:
  if ModList.get().isLoaded(BotaniaAPI.MODID) -> register Botania DeferredRegisters

SlashBladeAddon.register(RegisterEvent):
  if ModList.get().isLoaded("tofucraft") -> register TofuCraft items

SlashBladeAddonRecipeProvider:
  ConditionalRecipe + ICondition for mod-specific recipes
  (energyblade_loaded, tofucraft_loaded, botania_loaded)

SlashBladeAddonBuiltInRegistry:
  BooleanSupplier conditions for Botania/EnergyBlade blade registration
```

## Mod ID

`slashblade_addon` — defined in `SlashBladeAddon.MODID`, used in `gradle.properties`, `mods.toml`, resource paths, and all registry names.

Resource location helper: `SlashBladeAddon.prefix(String)` returns `new ResourceLocation(MODID, path)` — used throughout the codebase.

## Entry Points Summary

| Entry Point | Class | Mechanism |
|-------------|-------|-----------|
| Main mod | `SlashBladeAddon` | `@Mod("slashblade_addon")` |
| Common events | `CommonEventHandler` | `@EventBusSubscriber` (Forge bus) |
| Client events | `SJAPClientHandler` | `@EventBusSubscriber(Dist.CLIENT, Bus.MOD)` |
| Data gen events | `SlashAddonDataGen` | `@EventBusSubscriber(Bus.MOD)` |
| Player anim events | `PlayerAnimationRegisterEvent` | `@EventBusSubscriber(Dist.CLIENT, Bus.MOD)` |
| Slash effect events | `BurstDrive` | `@EventBusSubscriber` (Forge bus) + constructor registration |
