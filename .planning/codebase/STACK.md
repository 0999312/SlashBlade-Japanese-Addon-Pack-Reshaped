# STACK.md — Technology Stack

**Date:** 2026-05-09
**Focus:** tech
**Scope:** full repo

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
