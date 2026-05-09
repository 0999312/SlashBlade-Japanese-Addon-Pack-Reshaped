# CONCERNS.md — Technical Debt, Risks & Concerns

**Date:** 2026-05-09
**Focus:** concerns
**Scope:** full repo

## 1. Migration Risks (Highest Priority)

### 1.1 Entire Forge API Surface Must Be Migrated

100% of Java source code uses `net.minecraftforge.*` imports. Every single file will need changes for NeoForge 1.21.1:

| Forge API | Count of Uses | Migration Effort |
|-----------|--------------|------------------|
| `net.minecraftforge.registries.*` (DeferredRegister, RegistryObject, RegisterEvent) | 12 files | Medium — API changes but concept preserved |
| `net.minecraftforge.eventbus.*` (IEventBus, SubscribeEvent) | 10 files | Low — NeoForge has equivalent |
| `net.minecraftforge.fml.common.Mod` (including EventBusSubscriber) | 10 files | Low — annotation changes |
| `net.minecraftforge.common.MinecraftForge` (EVENT_BUS) | 4 files | Low — rename to `NeoForge.EVENT_BUS` |
| `net.minecraftforge.network.PlayMessages.SpawnEntity` | 5 files | Medium — entity spawn packet changes |
| `net.minecraftforge.client.event.*` | 2 files | Low-Medium — client event changes |
| `net.minecraftforge.data.event.GatherDataEvent` | 1 file | Low — package change |
| `net.minecraftforge.common.capabilities.*` | 2 files | Medium — DataComponent migration |
| `net.minecraftforge.common.crafting.ConditionalRecipe` | 1 file | Medium — ingredients API changes |
| `net.minecraftforge.common.BasicItemListing` | 1 file | Low — package change |
| `new ResourceLocation(...)` | ~30+ uses | Low — static factory method change |

### 1.2 Build System Migration

| Current | Target | Risk |
|---------|--------|------|
| ForgeGradle 6.x | NeoForge ModDev plugin (`net.neoforged.moddev`) | Medium — different plugin API, task names, run configs |
| Java 17 | Java 21 | Low — language features backward compatible |
| Gradle 8.6 | Gradle 8.6+ (same should work) | Low — Gradle version likely compatible |
| `mods.toml` | `neoforge.mods.toml` | Low — format changes, can co-exist |
| `pack_format: 15` | `pack_format: 34` | Low — one-line change in `pack.mcmeta` |

### 1.3 SlashBlade API Migration Dependency

- `docs/mods/SLASHBLADE.md` documents the SlashBlade API surface changes from 1.20.1 Forge to 1.21.1 NeoForge (736 lines of reference)
- **Key changes for this mod:**
  - `ItemSlashBlade.BLADESTATE` capability access → `BladeStateAccess` (used in 8+ files)
  - `ConcentrationRankCapabilityProvider.RANK_POINT` → AttachmentType (used in 7 files)
  - `RegistryObject<T>` → `DeferredHolder<T, T>` (used in 4 registry files)
  - Custom entity spawn packets → `CustomPacketPayload` (used in 5 entity files)

### 1.4 Dependency Version Unknown for 1.21.1

| Dependency | 1.20.1 Version | 1.21.1 Version | Risk |
|------------|---------------|----------------|------|
| SlashBlade: Resharpened | 1.4.46 | Unknown | High — needed for compilation |
| MMLib | 1.5.25 | Unknown | Medium — datagen utilities |
| EnergyBlade | 1.0.1 | Unknown | Low — optional compat |
| TofuCraft Reload | curse:5350643 | Unknown | Medium — compile-time dependency |
| Botania | 1.20.1-446 | Unknown | Medium — compile-time dependency |

## 2. Code Quality Concerns

### 2.1 No Tests (Critical)
- Zero test infrastructure means **no regression safety net**
- Migration errors will only be caught at compile time or during manual playtesting
- **Recommendation:** Add at least compile-phase tests before or during migration

### 2.2 No Error Handling
- Zero `try-catch` blocks in the entire codebase
- No `throw` statements
- Only 2 `orElseThrow()` calls for null safety
- **Risk:** Runtime errors (null pointers, capability failures) will crash silently or cause hard-to-debug behavior
- **Recommendation:** Add defensive null checks and error logging during migration

### 2.3 Dead Logger
- `LOGGER` declared in `SlashBladeAddon.java` but **never used**
- No logging anywhere in the codebase
- **Risk:** Debugging runtime issues requires adding log statements

### 2.4 No Javadoc or Comments
- Zero Javadoc on any class or method
- Zero inline comments
- **Risk:** Hard for new developers to understand intent, especially for complex combo state timelines and entity behaviors

### 2.5 Code Duplication

Several areas have near-duplicate code:

1. **Summoned sword attack classes:**
   - `RapidBlisteringSwords.java` and `LightingSwords.java` have ~80% identical code (entity spawn logic, rank-based count)
   - `BlisteringSwordsEntity.java` and `SpiralEdgeSwordsEntity.java` share identical entity data accessor patterns

2. **TofuCraft item property registration:**
   - `SJAPClientHandler.java` registers 3 nearly identical `ClampedItemPropertyFunction` lambdas for 3 tofu items

3. **Combo state definitions:**
   - `SBAComboStateRegistry.java` has 12 near-identical combo state builder chains (differing mainly in timeline ticks and motion vectors)

**Recommendation:** Extract common patterns into shared utility methods or base classes.

### 2.6 Large Registry File
- `SlashBladeAddonBuiltInRegistry.java` is 625 lines — the largest file
- Defines 21 blade keys and their full stats inline
- Could benefit from data-driven or builder-based approach to reduce repetition

## 3. Security Concerns

### 3.1 No Hardcoded Secrets (Good)
- API tokens correctly use `System.getenv()` for Modrinth and CurseForge publishing

### 3.2 No Security Review Performed
- No input validation, no permissions system
- Consistent with Minecraft mod expectations (no network-facing attack surface beyond game protocol)

## 4. Performance Concerns

- **No obvious performance issues** detected
- Summoned sword entities (up to 10 per attack) could potentially cause entity count issues in extreme scenarios
- Particle effects in FireSpiral, WaterDrive are moderate

## 5. Missing Feature

- No CI/CD pipeline configured — publishing is a manual Gradle command
- Could benefit from GitHub Actions for automated builds

## 6. Technical Debt Summary

| Issue | Severity | Effort to Fix | Notes |
|-------|----------|---------------|-------|
| No tests | Critical | High | Must be addressed eventually |
| Forge API migration | Critical | Medium | Main project goal |
| No error handling | High | Medium | Add try-catch + logging |
| Code duplication | Medium | Low-Medium | Extract shared base classes |
| Dead logger | Low | Trivial | Remove or start using it |
| No documentation | Medium | Medium | Add Javadoc during migration |
| No CI | Low | Low | Add GitHub Actions |
| Large registry file | Low | Low | Consider splitting |
