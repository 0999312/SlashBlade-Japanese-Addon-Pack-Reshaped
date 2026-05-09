# Phase 5: Datagen And Resources — Research

## Current State

### Datagen Entry Point: Already Migrated

`SlashAddonDataGen.java` already uses NeoForge patterns:
- `@EventBusSubscriber` + `@SubscribeEvent` (NeoForge)
- `GatherDataEvent` (NeoForge equivalent)
- `DatapackBuiltinEntriesProvider` (NeoForge)
- `RegistrySetBuilder` for blade definitions
- `RecipeProvider` with `RecipeOutput` (1.21.1 API)
- All imports use `net.neoforged.*` namespaces

### What runData Produces

The datagen generates:
1. **Blade definitions** (21 blades) via `SlashBladeAddonBuiltInRegistry` → JSON in `src/generated/resources/data/slashblade_addon/slashblade/`
2. **Recipes** (~30 shaped recipes with conditional mod support) via `SlashBladeAddonRecipeProvider`
3. **Entity drops** (2 entries) via `SBAEntityDropRegistry`

### Why runData Fails (Environment, Not Code)

From the actual `./gradlew runData` output:
1. **NeoForge 21.1.216 < 21.1.228**: The current `neo_version=21.1.216` in `gradle.properties` is too old. Both `slashblade` and `tofucraft` require `>=21.1.228`.
2. **MMLib missing at runtime**: The `mmlib-1.2.14-1.21.1.jar` is loaded from a flatDir `libs/` directory. While it resolves at compile time, the NeoForge mod loading system doesn't find it at runtime.
3. **bagus_lib missing**: `tofucraft` requires `bagus_lib` 1.21.1-13.25.1+ which is not in the classpath.

### Fix Strategy

**Option A — Bump NeoForge (Recommended):**
- Change `neo_version` in `gradle.properties` from `21.1.216` to `21.1.228` (minimum required by deps)
- The NeoForge 21.1.228+ versions may have Gradle 9 deprecation warnings but are API-compatible with 21.1.216 for all patterns used in this mod
- Still need to resolve MMLib and bagus_lib runtime availability

**Option B — Keep NeoForge + document:**
- Document runData as known environment issue
- Mark Phase 5 as "verification only" like Phase 4

### Key Files

| File | Role |
|------|------|
| `src/main/java/cn/mmf/slashblade_addon/data/SlashAddonDataGen.java` | Datagen entry point |
| `src/main/java/cn/mmf/slashblade_addon/data/SlashBladeAddonBuiltInRegistry.java` | 21 blade definitions |
| `src/main/java/cn/mmf/slashblade_addon/data/SlashBladeAddonRecipeProvider.java` | Recipe generation |
| `src/main/java/cn/mmf/slashblade_addon/data/SBAEntityDropRegistry.java` | Entity loot drops |
| `gradle.properties` | NeoForge version (`neo_version=21.1.216`) |
| `build.gradle` | Dependency resolution |

### Key Decisions

- The datagen code is already NeoForge-compatible — Phase 5 is primarily about fixing the runtime environment
- RecipeProvider uses `RecipeOutput` and `ShapedRecipeBuilder` — correct for 1.21.1
- Conditional recipes use `ICondition` with `ModLoadedCondition` — correct for NeoForge
- Blade registry uses `BootstrapContext<SlashBladeDefinition>` — correct for NeoForge
