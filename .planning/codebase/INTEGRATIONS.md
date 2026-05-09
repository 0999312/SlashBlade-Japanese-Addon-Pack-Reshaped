# INTEGRATIONS.md — External Integrations

**Date:** 2026-05-09
**Focus:** tech
**Scope:** full repo

## Mod API Integrations

### SlashBlade: Resharpened (Core — Mandatory)
- **Version:** 1.4.46
- **Usage depth:** Very high
- **APIs consumed:**
  - `DeferredRegister` with `SlashArts.REGISTRY_KEY`, `ComboState.REGISTRY_KEY`, `SpecialEffect.REGISTRY_KEY`
  - `EntityAbstractSummonedSword` — base class for 4 summoned sword entities
  - `EntityDrive` — base class for WaterDrive projectile
  - `ItemSlashBlade` — base class for TofuSlashBladeItem
  - `BladeStateAccess` — state access via `ItemSlashBlade.BLADESTATE` capability pattern
  - `ConcentrationRankCapabilityProvider.RANK_POINT` — rank point capability
  - `SlashBladeEvent.DoSlashEvent` — custom event for slash effects
  - `Drive.doSlash()` — drive attack utility
  - `ComboState.Builder` — combo state construction
  - `PlayerAnimationOverrider` — animation registration
  - `SlashBladeDefinition` / `SlashBladeDefinitionSerializer` — data-driven blade definitions
  - `SlashBladeShapedRecipeBuilder` — custom recipe builder
  - `SummonedSwordRenderer`, `DriveRenderer` — entity renderers
  - `BladeModel`, `BladeModel.user` — item model properties
- **Integration points in code:** Every package except VillagerSlashBladeListing

### TofuCraft Reload (Optional — Conditional)
- **Version:** 1.20.1-5.12.0.1+
- **Detection:** `ModList.get().isLoaded("tofucraft")`
- **APIs consumed:**
  - `IEnergyContained`, `IEnergyExtractable`, `IEnergyInsertable` — TofuCraft energy interfaces
  - `TofuItemEnergy` — energy storage (TF energy)
  - TofuCraft creative tab override
- **Files:** `item/TofuSlashBladeItem.java`, `compat/SBATofuCraftItems.java`

### Botania (Optional — Conditional)
- **Version:** 1.20.1-446-FORGE
- **Detection:** `ModList.get().isLoaded(BotaniaAPI.MODID)`
- **APIs consumed:**
  - `BotaniaAPI.MODID` — mod ID constant
  - `ManaItemHandler` — mana consumption for sword attacks
  - `ManaBurstEntity` — Botania mana burst projectile
- **Files:** `compat/botania/SBABotaniaCompat.java`, `compat/botania/ManaBurst.java`, `compat/botania/ManaRapair.java`, `compat/botania/BlisteringTerraSwords.java`

### EnergyBlade (Optional — Conditional)
- **Version:** 1.0.1
- **Detection:** Conditional recipe loading (`icondition: energyblade_loaded`)
- **APIs consumed:** None directly in Java code — only recipe conditions
- **Integration:** Recipes for HF Murasama and Wanderer HF blades are gated behind `energyblade_loaded`

### Player Animation Lib (Runtime Only)
- **Version:** 1.0.2-rc1+1.20
- **Type:** Runtime-only dependency
- **APIs consumed:**
  - `PlayerAnimationOverrider` — registers VMD animation overrides for all combo states
- **Files:** `compat/PlayerAnimationRegisterEvent.java`

### Curios API
- **Version:** 5.5.0+1.20.1
- **Usage:** Implementation dependency, present at compile time
- **APIs consumed:** None directly in this codebase; likely used transitively via SlashBlade

### JEI (Just Enough Items)
- **Version:** 15.2.0.27
- **Type:** Compile-only API + runtime
- **APIs consumed:** None directly; standard JEI compatibility through SlashBlade

### Patchouli
- **Version:** 1.20.1-84-FORGE
- **Usage:** Implementation dependency
- **APIs consumed:** None directly; transitive Botania dependency

## External Services (Publishing)

| Service | ID | Mechanism |
|---------|----|-----------|
| **CurseForge** | Project ID `310187` | `modpublisher` plugin via `$CURSE_TOKEN` env var |
| **Modrinth** | Project ID `sjap` | `modpublisher` plugin via `$MODRINTH_TOKEN` env var |

## Maven Repositories (Non-Standard)

| Repository | Purpose | Content Hosted |
|------------|---------|----------------|
| `MMMaven` (GitHub Pages) | Primary source for MMLib, SlashBlade, EnergyBlade | Internal mod jars |
| `CurseMaven` | TofuCraft Reload | CurseForge-mirrored artifacts |
| `KosmX Maven` | Player Animation Lib | Animation library |

## No External APIs

This mod has **no external web APIs, databases, auth providers, or webhooks**. All integrations are Minecraft mod API integrations (jar-in-jar or runtime dependencies).
