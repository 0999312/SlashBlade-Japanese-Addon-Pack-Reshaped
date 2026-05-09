# STRUCTURE.md — Directory Layout

**Date:** 2026-05-09
**Focus:** arch
**Scope:** full repo

## Top-Level Layout

```
SlashBlade-Japanese-Addon-Pack-Reshaped/
├── .git/                          # Git repository data
├── .planning/                     # AI planning cache (codebase mapping output)
├── docs/                          # Migration documentation
│   ├── migration/                 # GSD migration docs (plan, progress, API maps)
│   └── mods/                      # External mod API references (SLASHBLADE.md)
├── gradle/wrapper/                # Gradle wrapper distribution
├── src/
│   ├── generated/resources/       # Datagen output (recipes, blade defs, drops, advancements)
│   └── main/
│       ├── java/                  # All Java source code (31 files)
│       └── resources/             # Assets, metadata, lang files
├── build.gradle                   # Forge Gradle build script (314 lines)
├── settings.gradle                # Plugin repository management
├── gradle.properties              # Version and mod metadata properties
├── gradlew / gradlew.bat          # Gradle wrapper scripts
├── AGENTS.md                      # GSD workflow instructions (AI config)
├── opencode.json                  # OpenCode AI tool configuration
├── LICENSE.txt                    # MIT License
├── README.md                      # Brief project intro
├── .gitignore                     # Ignores build/, run/, .gradle/, IDE files
└── .gitattributes                 # Git LFS / text encoding config
```

## Java Source Structure (31 files)

```
src/main/java/cn/mmf/slashblade_addon/
├── SlashBladeAddon.java                (74 lines)   @Mod entry point, bus setup, conditional compat
├── CommonEventHandler.java             (38 lines)   Forge bus subscriber for villager trades
├── VillagerSlashBladeListing.java      (33 lines)   Villager trade listing implementation
│
├── client/
│   └── SJAPClientHandler.java         (78 lines)   Client-only: item props, model baking, creative tab
│
├── compat/
│   ├── PlayerAnimationRegisterEvent.java  (44 lines)  VMD animation registration
│   ├── SBATofuCraftItems.java          (36 lines)   TofuCraft item registration
│   └── botania/
│       ├── SBABotaniaCompat.java       (53 lines)   Botania DeferredRegister setup
│       ├── BlisteringTerraSwords.java  (72 lines)   Botania combo state implementation
│       ├── ManaBurst.java              (45 lines)   Botania special effect: mana burst
│       └── ManaRapair.java             (37 lines)   Botania special effect: mana repair
│
├── data/
│   ├── SlashAddonDataGen.java          (58 lines)   GatherDataEvent handler, RegistrySetBuilder setup
│   ├── SlashBladeAddonBuiltInRegistry.java (625 lines) 21 blade definitions with stats
│   ├── SlashBladeAddonRecipeProvider.java  (341 lines) Shaped recipes + conditional recipes
│   └── SBAEntityDropRegistry.java      (25 lines)   Entity loot drop definitions
│
├── entity/
│   ├── BlisteringSwordsEntity.java     (205 lines)  Base summoned sword entity
│   ├── SpiralEdgeSwordsEntity.java     (149 lines)  Orbiting summoned sword
│   ├── GaleSwordsEntity.java           (32 lines)   Exploding summoned sword
│   ├── LightingSwordEntity.java        (46 lines)   Lightning-summoning sword
│   └── EntityWaterDrive.java           (30 lines)   Water projectile (extends EntityDrive)
│
├── item/
│   └── TofuSlashBladeItem.java         (162 lines)  TofuCraft blade with TF energy system
│
├── registry/
│   ├── SBAComboStateRegistry.java      (139 lines)  12 ComboStates via DeferredRegister
│   ├── SBAEntitiesRegistry.java        (88 lines)   5 EntityTypes via RegisterEvent
│   ├── SBASlashArtsRegistry.java       (26 lines)   6 SlashArts via DeferredRegister
│   └── SBASpecialEffectsRegistry.java  (15 lines)   1 SpecialEffect via DeferredRegister
│
├── specialattacks/
│   ├── FireSpiral.java                 (100 lines)  Fire spiral slash art
│   ├── GaleSwords.java                 (57 lines)   Gale swords slash art
│   ├── LightingSwords.java             (90 lines)   Lightning swords slash art
│   ├── RapidBlisteringSwords.java      (63 lines)   Rapid blistering swords slash art
│   ├── SpiralEdge.java                 (74 lines)   Spiral edge slash art
│   └── WaterDrive.java                 (104 lines)  Water drive slash art
│
└── specialeffect/
    └── BurstDrive.java                 (37 lines)   Burst Drive special effect
```

## Resource Structure

```
src/main/resources/
├── META-INF/
│   └── mods.toml                   # Forge mod metadata (to be converted to neoforge.mods.toml)
├── pack.mcmeta                     # Pack format 15 (needs 34 for 1.21.1)
├── assets/
│   └── slashblade_addon/
│       ├── lang/                   # 5 language files
│       │   ├── en_us.json
│       │   ├── ja_jp.json
│       │   ├── zh_cn.json
│       │   ├── zh_hk.json
│       │   └── zh_tw.json
│       ├── model/                  # 18 OBJ models + 33 PNG textures
│       │   ├── blademaster/        # (3 textures + 1 obj)
│       │   ├── darkraven/          # (2 textures + 2 objs)
│       │   ├── fluorescentbar/     # (1 texture + 1 obj)
│       │   ├── frostwolf/          # (2 textures + 2 objs)
│       │   ├── kamuy/              # (4 textures + 1 obj)
│       │   ├── kirisaya/           # (1 texture + 1 obj)
│       │   ├── laemmle/            # (1 texture + 1 obj)
│       │   ├── murakumo/           # (1 texture + 1 obj)
│       │   ├── murasama/           # (1 texture + 1 obj)
│       │   ├── nihil/              # (6 textures + 1 obj)
│       │   ├── tboen/              # (1 texture + 1 obj)
│       │   ├── terra/              # (1 texture + 1 obj)
│       │   ├── toyako/             # (1 texture + 1 obj)
│       │   ├── wa/                 # (4 textures + 1 obj)
│       │   ├── wanderer/           # (1 texture + 1 obj)
│       │   └── yukari/             # (1 texture + 1 obj)
│       └── models/
│           └── item/               # 3 item model JSONs (tofu blades)
│               ├── slash_blade_tofu_diamond.json
│               ├── slash_blade_tofu_ishi.json
│               └── slash_blade_tofu_metal.json
```

## Generated Data Output (86 files)

```
src/generated/resources/data/slashblade_addon/
├── recipes/                        # Shaped recipes for all built-in blades (~30 JSONs)
├── slashblade/                     # Blade definitions (~30 JSONs, ones per ResourceKey)
├── entity_drops/                   # Entity drop definitions (2 JSONs)
├── advancements/                   # Advancements (1 JSON)
└── .cache/                         # Datagen cache (gitignored)
```

## Documentation Structure

```
docs/
├── migration/
│   ├── INDEX.md                    # Document index (empty template)
│   ├── LOADER_API_MAP.md           # Forge->NeoForge API mappings (empty template)
│   ├── MIGRATION_PLAN.md           # 7-phase migration roadmap (filled)
│   ├── PREREQUISITES.md            # Environment prerequisites (empty template)
│   └── PROGRESS.md                 # Phase progress tracker (empty template)
└── mods/
    └── SLASHBLADE.md               # SlashBlade API migration reference (736 lines, filled)
```

## Key Locator Map

| What | Where |
|------|-------|
| Mod version | `gradle.properties` → `mod_version=1.2.16` |
| Mod ID | `SlashBladeAddon.MODID` = `"slashblade_addon"` |
| Base package | `cn.mmf.slashblade_addon` |
| Resource namespace | `slashblade_addon` |
| Java toolchain | `build.gradle` → `JavaLanguageVersion.of(17)` |
| Gradle version | `gradle-wrapper.properties` → `gradle-8.6-bin.zip` |
| Forge version | `gradle.properties` → `forge_version=47.1.47` |
| SlashBlade version | `gradle.properties` → `slashblade_version=1.4.46` |
| DeferredRegister setup | `SlashBladeAddon.java` constructor |
| Entity registration | `SBAEntitiesRegistry.java` via `RegisterEvent` |
| Datagen output dir | `src/generated/resources/` |
| Model assets | `resources/assets/slashblade_addon/model/` |
| Migration plan | `docs/migration/MIGRATION_PLAN.md` |
| API migration ref | `docs/mods/SLASHBLADE.md` |
