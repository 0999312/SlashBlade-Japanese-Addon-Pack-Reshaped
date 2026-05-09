# AGENTS.md

本仓库用于将模组从 `Minecraft 1.20.1 Forge` 迁移到 `Minecraft 1.21.1 NeoForge`。

## 目标

- 迁移目标固定为 `1.20.1 Forge` -> `1.21.1 NeoForge`
- 默认不保留双版本兼容层
- 优先最小改动，优先修正编译错误、行为回归和迁移阻塞

## GSD 工作流

本迁移完全遵循 GSD (Get Shit Done) 工作流。不使用自定义命令或自定义子代理，全部工作通过 GSD 内置子代理编排。

### 初始阶段（前置确认）

首次会话时，主代理应通过 GSD 子代理逐步确认前置依赖，而非一次性执行：

1. **项目源代码**
   - 检查 `MC_FORGE_PROJECT_PATH` 或 `MC_FORGE_PROJECT_REPO` 环境变量
   - 均未设置则询问用户
   - GitHub 源自动 `git clone` 到本地
   - 通过 `gsd-project-researcher` 分析项目基本信息
   - 将结果写入 `docs/migration/PREREQUISITES.md`

2. **环境依赖**
   - 主代理自行运行 `java -version`、`node -v`、`opencode --version`、`./gradlew --version`
   - 结果填入 `docs/migration/PREREQUISITES.md`

3. **MCP 连通性**
   - 使用 `loader-docs_search_fabric_docs` 查询（`loader: neoforge`、`minecraft_version: 1.21.1`）
   - 使用 `mc-source_list_minecraft_versions` 查询
   - 结果填入 `docs/migration/PREREQUISITES.md`

4. **MODID 与现有文档**
   - 搜索 `build.gradle`、`mods.toml`、Java 主类提取 MODID
   - 扫描 `docs/**/*<MODID>*`、`*MIGRATION*`、`*PORT*`、`*移植*`
   - 发现现有文档后，通过 `gsd-doc-classifier` 分类，`gsd-doc-synthesizer` 合成上下文
   - 结果写入 `docs/migration/INDEX.md`，可复用方案写入 `LOADER_API_MAP.md`

5. **初始 roadmap**
   - 前置全部通过后，调用 `gsd-roadmapper` 创建迁移路线图
   - 输出写入 `docs/migration/MIGRATION_PLAN.md`

### 每个 Phase 的执行

| GSD 阶段 | 子代理 | 迁移角色 |
|---|---|---|
| Research | `gsd-phase-researcher` | 研究当前 phase 涉及的 API 变化与迁移策略 |
| Plan | `gsd-planner` | 任务分解、依赖分析、成功标准 |
| Execute | 主代理直接执行 | 按计划实施最小改动 |
| Verify | `gsd-verifier` | 回溯验证 phase 目标是否达成 |
| Code Review | `gsd-code-reviewer` | 审查改动的代码质量与安全性 |

### 迁移文档映射

| 文档 | 用途 | GSD 对应 |
|---|---|---|
| `docs/migration/PREREQUISITES.md` | 前置依赖清单 | 初始阶段逐步填写 |
| `docs/migration/INDEX.md` | 现有文档索引 | `gsd-doc-classifier` + `gsd-doc-synthesizer` |
| `docs/migration/MIGRATION_PLAN.md` | 阶段路线图 | `gsd-roadmapper` 产出 |
| `docs/migration/PROGRESS.md` | 进度与阻塞 | GSD Verify 阶段更新 |
| `docs/migration/LOADER_API_MAP.md` | Forge/NeoForge API 映射 | 按需更新 |

### MCP 工具使用

- `loader-docs_*`：解决 Forge/NeoForge loader API 差异
- `mc-source_*`：查询原版源码、映射、版本差异、注册表

调用规则：
1. Loader API 不确定时，优先使用 `loader-docs_search_fabric_docs`，始终传 `loader: neoforge`、`minecraft_version: 1.21.1`
2. `search_fabric_docs` 名称是历史遗留，NeoForge 查询仍然使用它
3. 原版类/方法/注册表不确定时，使用 `mc-source_*` 工具
4. 主代理负责查询 MCP，将结果作为上下文传递给 GSD 子代理

### 查询建议

- 注册：`DeferredRegister`、`creative tab`、`block entity`、`menu type`
- 生命周期与事件：`EventBusSubscriber`、`mod event bus`、`lifecycle event`
- 数据与状态：`capability`、`data component`、`saved data`
- 网络：`custom packet`、`payload`、`spawn sync`
- Datagen：`GatherDataEvent`、`DatapackBuiltinEntriesProvider`、`tags`、`loot`
- 条件与资源：`neoforge:conditions`、`ResourceLocation`、`ResourceKey`

### 设计决策优先级

- 现有文档中的决策 > 基于 MCP 查询的新方案 > 默认推断
- 现有文档与 AGENTS.md 矛盾时，先询问开发者
- 每确认一个 loader API 映射，立即写入 `LOADER_API_MAP.md`

### 验证

- 小改动优先 `./gradlew compileJava`
- 涉及 datagen 时运行 `./gradlew runData`
- 涉及客户端路径时运行 `./gradlew runClient`
- phase 结束时通过 `gsd-verifier` 回溯验证

### 上下文控制

- 会话积累大量输出时，通过 `gsd-integration-checker` 确认 cross-phase 一致性
- 暂停前更新 `PROGRESS.md`，输出 `Next Prompt`

<!-- GSD:project-start source:PROJECT.md -->
## Project

**SlashBlade Japanese Addon Pack: Reshaped**

A Minecraft mod that adds 30+ Japanese-themed blades (katanas, tantos, nodachis) as a content addon for SlashBlade: Resharpened. Includes custom slash arts, combo states, special effects, entity summons, and optional compat with Botania and TofuCraft. Currently built for **Minecraft 1.20.1 Forge** — undergoing migration to **Minecraft 1.21.1 NeoForge**.

**Core Value:** All existing blades, slash arts, combos, and special effects work identically on NeoForge 1.21.1 — players notice no difference.

### Constraints

- **Java**: JDK 21 required (NeoForge 1.21.1 targets Java 21, up from Java 17)
- **Gradle**: Needs NeoGradle (NeoForge Gradle plugin) instead of ForgeGradle
- **Dependencies**: SlashBlade: Resharpened must have a 1.21.1 NeoForge version available
- **No dual compat**: Single-target migration, no Forge/NeoForge cross-compat layer
<!-- GSD:project-end -->

<!-- GSD:stack-start source:codebase/STACK.md -->
## Technology Stack

## Languages
| Language | Version | Usage |
|----------|---------|-------|
| Java | 17 (source), targets Java 17 runtime | All mod source code (31 files, ~138KB) |
| Groovy | Gradle DSL | `build.gradle` (314 lines), `settings.gradle` |
| JSON | — | Lang files, recipes, item models, pack.mcmeta, opencode.json |
| TOML | — | `META-INF/mods.toml` (mod metadata) |
| PowerShell/Bash | — | `gradlew.bat`, `gradlew` (wrapper scripts) |
| Markdown | — | `docs/`, `AGENTS.md`, `README.md` |
## Runtime & Platform
| Component | Value |
|-----------|-------|
| **Minecraft** | 1.20.1 (targeting migration to 1.21.1) |
| **Mod Loader** | Minecraft Forge 47.1.47 (migrating to NeoForge 1.21.1) |
| **Java** | JDK 17 (Mojang ships Java 17 for 1.20.x; NeoForge 1.21.1 requires Java 21) |
| **Gradle** | 8.6 (via `gradle-wrapper.properties`) |
| **ForgeGradle** | `[6.0,6.2)` — Forge-specific Gradle plugin |
| **Mixin** | 0.8.5 (SpongePowered, annotation processor only) |
## Build System
| Plugin | Version | Purpose |
|--------|---------|---------|
| `net.minecraftforge.gradle` | `[6.0,6.2)` | Forge MDK build system |
| `com.hypherionmc.modutils.modpublisher` | `2.1.7` | Publishing to Modrinth & CurseForge |
| `org.spongepowered.mixin` | `0.7-SNAPSHOT` | Mixin annotation processing |
| `org.gradle.toolchains.foojay-resolver-convention` | `0.7.0` | Auto-download JDK toolchains |
## Core Dependencies
| Dependency | Version | Type | Purpose |
|------------|---------|------|---------|
| **Minecraft Forge** | 1.20.1-47.1.47 | `minecraft` | Base modding platform |
| **SlashBlade: Resharpened** | 1.4.46 | `fg.deobf` (implementation) | Core API — provides blade system, combo states, slash arts, special effects, entities |
| **MMLib** | 1.5.25-1.20.1 | `fg.deobf` (implementation) | Mysterious Mountain Lib — datagen utilities, conditional datapack entries |
| **EnergyBlade** | 1.0.1 | `fg.deobf` (implementation) | HF Murasama / Wanderer HF blade compat |
| **TofuCraft Reload** | curse.maven:317469:5350643 | `fg.deobf` (implementation) | TofuCraft compat — 3 tofu blades with energy system |
## Optional / Runtime Dependencies
| Dependency | Version | Type | Purpose |
|------------|---------|------|---------|
| **JEI** | 15.2.0.27 | `compileOnly` + `runtimeOnly` | Recipe viewing (compile-time API, full jar at runtime) |
| **Player Animation Lib** | 1.0.2-rc1+1.20 | `runtimeOnly` | VMD animation overrides for slash arts |
| **Curios API** | 5.5.0+1.20.1 | `fg.deobf` (implementation) | Bauble/curio slot integration |
| **Botania** | 1.20.1-446-FORGE | `fg.deobf` (implementation) | Botania compat — terra blade, mana burst, mana repair |
| **Patchouli** | 1.20.1-84-FORGE | `fg.deobf` (implementation) | Botania guide book dependency |
## Maven Repositories
| Repository | URL | Purpose |
|------------|-----|---------|
| CurseMaven | `https://cursemaven.com` | TofuCraft Reload |
| MMMaven | `https://raw.github.com/0999312/MMMaven/main/repository` | MMLib, SlashBlade, EnergyBlade |
| ModMaven | `https://modmaven.dev` | JEI (fallback) |
| KosmX Maven | `https://maven.kosmx.dev` | Player Animation Lib |
| Minecraft Forge | `https://maven.minecraftforge.net` | Forge MDK |
| SpongePowered | `https://repo.spongepowered.org/repository/maven-public` | Mixin processor |
| ModPublisher | `https://maven.firstdark.dev/releases` | Publishing plugin |
## Asset Types
| Asset | Count | Location |
|-------|-------|----------|
| Textures (PNG) | 33 | `src/main/resources/assets/slashblade_addon/model/` |
| 3D Models (OBJ) | 18 | `src/main/resources/assets/slashblade_addon/model/` |
| Item Models (JSON) | 3 | `src/main/resources/assets/slashblade_addon/models/item/` |
| Language Files (JSON) | 5 | `src/main/resources/assets/slashblade_addon/lang/` (en_us, ja_jp, zh_cn, zh_hk, zh_tw) |
| Generated Recipes | ~30 | `src/generated/resources/data/slashblade_addon/recipes/` |
| Generated Blade Defs | ~30 | `src/generated/resources/data/slashblade_addon/slashblade/` |
| Entity Drops | 2 | `src/generated/resources/data/slashblade_addon/entity_drops/` |
| Advancements | 1 | `src/generated/resources/data/slashblade_addon/advancements/` |
## Tooling Config
| Tool | File | Notes |
|------|------|-------|
| OpenCode AI | `opencode.json` | Configured with MCP tools (`mc-source`, `loader-docs`), build agent with GSD permissions |
| Git | `.gitignore`, `.gitattributes` | Standard MC dev ignores (build, run, .gradle, IDE files) |
| AGENTS.md | Root | GSD workflow instructions for AI-assisted migration |
<!-- GSD:stack-end -->

<!-- GSD:conventions-start source:CONVENTIONS.md -->
## Conventions

## Language & Style
- **Language:** All code and documentation is in English (class names, variables, comments) with Chinese commit messages
- **Java version:** 17 (LTS)
- **Naming conventions:**
## Code Organization
- **One class per file** — standard Java convention
- **File order:** package → imports → class → fields → constructor → methods → inner classes
- **Import style:** Wildcard imports are **not used**; all imports are explicit
- **Line endings:** platform-dependent (GitHub cross-platform repo)
- **Encoding:** UTF-8 (set in `build.gradle` line 220)
## Forge Modding Patterns
### Registry Pattern (DeferredRegister style)
### Registry Pattern (RegisterEvent style — older Forge pattern)
### Conditional Mod Loading
### Event Subscription Styles
### Null Safety
- **@Nullable** from `org.jetbrains.annotations` is used on method parameters that may be null:
- **@NotNull** from `org.jetbrains.annotations` is used minimally (only in `TofuSlashBladeItem.java`)
- **@javax.annotation.Nullable** used once (same file)
- **Most methods lack null-safety annotations** — parameters/methods that could return null are not consistently annotated
### Error Handling
- **No try-catch blocks** in the entire codebase
- No custom exceptions
- No `throw` statements
- Error handling is done via:
### Logging
- Single logger declared in `SlashBladeAddon.java`: `public static final Logger LOGGER = LogUtils.getLogger();`
- **Logger is never used** — no `LOGGER.info()`, `LOGGER.warn()`, or `LOGGER.error()` calls anywhere
### Resource Location Pattern
## Data Generation Patterns
### RegistrySetBuilder
### Recipe Pattern
### Conditional Recipes
## Mixin
- Mixin is declared in `build.gradle` as an annotation processor (`org.spongepowered.mixin:0.8.5:processor`)
- **No actual Mixin classes exist** in this codebase — mixin capability is declared but unused
## Documentation Conventions
- **No Javadoc** on any Java class or method
- No inline code comments — zero `//` or `/* */` comments in source files
- No `TODO`, `FIXME`, `HACK`, `XXX`, or `BUG` comments anywhere in the codebase
## File Size Profile
| Size Range | Count | Files |
|------------|-------|-------|
| < 50 lines | 14 | Small utility classes (entity stubs, registries, effects) |
| 50-100 lines | 9 | Medium classes (attacks, event handlers) |
| 100-200 lines | 5 | Larger classes (BlisteringSwordsEntity, TofuSlashBladeItem, FireSpiral, etc.) |
| 200-400 lines | 2 | SlashBladeAddonRecipeProvider (341), BlisteringSwordsEntity (205) |
| 400+ lines | 1 | SlashBladeAddonBuiltInRegistry (625) |
<!-- GSD:conventions-end -->

<!-- GSD:architecture-start source:ARCHITECTURE.md -->
## Architecture

## Architectural Pattern
```
```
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
```
### Runtime Attack Flow
```
```
### Data Generation Flow
```
```
## Event Bus Architecture
| Event Bus | Classes Using It |
|-----------|-----------------|
| **Mod Event Bus** | `SlashBladeAddon` (constructor), `SJAPClientHandler` (via `@EventBusSubscriber`), `SlashAddonDataGen` (via `@EventBusSubscriber`) |
| **Forge Event Bus** | `SlashBladeAddon` (register self), `CommonEventHandler` (via `@EventBusSubscriber`), `BurstDrive` (via `@EventBusSubscriber`) |
- `FMLJavaModLoadingContext.get().getModEventBus()` — constructor injection
- `MinecraftForge.EVENT_BUS.register()` — manual registration
- `@Mod.EventBusSubscriber` — static listener containers
## Conditional Mod Loading Strategy
```
```
## Mod ID
## Entry Points Summary
| Entry Point | Class | Mechanism |
|-------------|-------|-----------|
| Main mod | `SlashBladeAddon` | `@Mod("slashblade_addon")` |
| Common events | `CommonEventHandler` | `@EventBusSubscriber` (Forge bus) |
| Client events | `SJAPClientHandler` | `@EventBusSubscriber(Dist.CLIENT, Bus.MOD)` |
| Data gen events | `SlashAddonDataGen` | `@EventBusSubscriber(Bus.MOD)` |
| Player anim events | `PlayerAnimationRegisterEvent` | `@EventBusSubscriber(Dist.CLIENT, Bus.MOD)` |
| Slash effect events | `BurstDrive` | `@EventBusSubscriber` (Forge bus) + constructor registration |
<!-- GSD:architecture-end -->

<!-- GSD:skills-start source:skills/ -->
## Project Skills

No project skills found. Add skills to any of: `.claude/skills/`, `.agents/skills/`, `.cursor/skills/`, `.github/skills/`, or `.codex/skills/` with a `SKILL.md` index file.
<!-- GSD:skills-end -->

<!-- GSD:workflow-start source:GSD defaults -->
## GSD Workflow Enforcement

Before using Edit, Write, or other file-changing tools, start work through a GSD command so planning artifacts and execution context stay in sync.

Use these entry points:
- `/gsd-quick` for small fixes, doc updates, and ad-hoc tasks
- `/gsd-debug` for investigation and bug fixing
- `/gsd-execute-phase` for planned phase work

Do not make direct repo edits outside a GSD workflow unless the user explicitly asks to bypass it.
<!-- GSD:workflow-end -->

<!-- GSD:profile-start -->
## Developer Profile

> Profile not yet configured. Run `/gsd-profile-user` to generate your developer profile.
> This section is managed by `generate-claude-profile` -- do not edit manually.
<!-- GSD:profile-end -->
