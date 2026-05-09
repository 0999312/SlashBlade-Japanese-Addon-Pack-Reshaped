# Phase 1: Build And Entry — Context

**Gathered:** 2026-05-09
**Status:** Ready for planning

<domain>
## Phase Boundary

Migrate the Gradle build system from ForgeGradle (Forge MDK) to NeoGradle (NeoForge MDK), update mod metadata, resolve all dependency versions for NeoForge 1.21.1, and establish the minimal compilation baseline. This phase must produce a `./gradlew compileJava` that succeeds — it unblocks all subsequent phases.

</domain>

<decisions>
## Implementation Decisions

### Dependency Versions (NeoForge 1.21.1)

- **D-01:** SlashBlade: Resharpened — `mods.flammpfeil.slashblade:SlashBlade_Resharped:2.0.2-1.21.1` from MMMaven
- **D-02:** MMLib — `maven.modrinth:mmlib:1.2.14-1.21.1` from Modrinth Maven (add Modrinth maven repo)
- **D-03:** EnergyBlade — `cn.mmf.energyblade:energyblade:1.0.3-1.21.1` from MMMaven
- **D-04:** TofuCraft Reload — `maven.modrinth:tofucraftreload:1.21.1-12.20.3.0` from Modrinth Maven
- **D-05:** Botania compat — remove entirely (no Botania on 1.21.1 NeoForge)
- **D-06:** JEI — update to 1.21.1 NeoForge version (check modpublisher/Modrinth)
- **D-07:** Player Animation Lib — update to 1.21.1 NeoForge version (check KosmX Maven)
- **D-08:** Curios API — update to 1.21.1 NeoForge version (check standard maven)
- **D-09:** Patchouli — no longer needed (Botania removed, was transitive dep)

### Build System

- **D-10:** Use NeoGradle (`net.neoforged.moddev` plugin) — standard NeoForge MDK plugin
- **D-11:** Java toolchain upgraded from 17 to 21
- **D-12:** Gradle wrapper — upgrade to compatible version (8.7+ as required by NeoGradle)
- **D-13:** Remove ForgeGradle plugin, replace with NeoGradle
- **D-14:** Remove `fg.deobf` dependency type — NeoForge uses standard `implementation`/`compileOnly`/`runtimeOnly`
- **D-15:** Maven repos — keep MMMaven, CurseMaven, KosmX Maven; add Modrinth Maven for MMLib and TofuCraft; remove SpongePowered (no mixins used)

### Mod Metadata

- **D-16:** `META-INF/mods.toml` → `META-INF/neoforge.mods.toml` following NeoForge format
- **D-17:** `pack.mcmeta` — update `pack_format` from 15 to 34
- **D-18:** Remove Mixin annotation processor from build (`org.spongepowered.mixin`) — no mixins used in this mod

### Publishing

- **D-19:** Keep `com.hypherionmc.modutils.modpublisher` plugin — update config for NeoForge 1.21.1 artifact
- **D-20:** Publishing fully deferred until migration complete — no CI setup in this phase

### the agent's Discretion

- Exact Gradle wrapper version (8.7 vs 8.8 vs 8.9)
- Exact NeoGradle plugin version
- `java-version.txt` config for toolchain
- Run config (client/server/data) task setup details
- Whether to keep `org.gradle.toolchains.foojay-resolver-convention`

</decisions>

<specifics>
## Specific Ideas

- "Standard NeoGradle setup, same as NeoForge MDK examples"
- All dependency coordinates provided by user — use as-is
- Botania compat phased out — remove all Botania-related code and resources

</specifics>

<canonical_refs>
## Canonical References

### Migration Plan
- `docs/migration/MIGRATION_PLAN.md` — Top-level phase structure and rules
- `docs/migration/LOADER_API_MAP.md` — Forge→NeoForge API mappings (to be updated during execution)

### Codebase Reference
- `.planning/codebase/STACK.md` — Full technology stack (versions, repos, plugins)
- `.planning/codebase/ARCHITECTURE.md` — System architecture, event bus, registration patterns
- `.planning/codebase/STRUCTURE.md` — Directory layout and file locations
- `.planning/codebase/INTEGRATIONS.md` — External dependency details and maven repos
- `.planning/codebase/CONCERNS.md` §1.1–1.4 — Migration risks and Forge API surface counts

### Requirements
- `.planning/REQUIREMENTS.md` — BUILD-01 through BUILD-04 (Phase 1 scope)

### Build Files
- `build.gradle` — Current ForgeGradle build script (to be replaced)
- `gradle.properties` — Version and mod metadata properties
- `settings.gradle` — Plugin repository management
- `gradle/wrapper/gradle-wrapper.properties` — Gradle version config

</canonical_refs>

<code_context>
## Existing Code Insights

### Reusable Assets
- Current `build.gradle` (314 lines) — full reference of what needs to be migrated
- Current `gradle.properties` — version pins to update
- Current `settings.gradle` — plugin repos to update

### Established Patterns
- Mod metadata in `META-INF/mods.toml` — needs conversion to `neoforge.mods.toml`
- MMMaven hosts all core dependencies (SlashBlade, MMLib, EnergyBlade)
- `fg.deobf` wrapper used for all implementation deps — remove with ForgeGradle

### Integration Points
- `SlashBladeAddon.java` (74 lines) — `@Mod` entry point, needs `@Mod` update for NeoForge
- `META-INF/mods.toml` → `META-INF/neoforge.mods.toml`
- `src/main/resources/pack.mcmeta`

</code_context>

<deferred>
## Deferred Ideas

- CI pipeline setup — skip for migration phase
- Publishing configuration details — handled in cleanup phase

</deferred>

---

*Phase: 01-build-and-entry*
*Context gathered: 2026-05-09*
