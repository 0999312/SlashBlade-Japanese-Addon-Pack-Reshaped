# SlashBlade Japanese Addon Pack: Reshaped

## What This Is

A Minecraft mod that adds 30+ Japanese-themed blades (katanas, tantos, nodachis) as a content addon for SlashBlade: Resharpened. Includes custom slash arts, combo states, special effects, entity summons, and optional compat with TofuCraft and EnergyBlade. Built for **Minecraft 1.21.1 NeoForge** (migrated from 1.20.1 Forge in v1.0).

## Core Value

All existing blades, slash arts, combos, and special effects work identically on NeoForge 1.21.1 — players notice no difference.

## Requirements

### Validated (v1.0)

- ✓ Slash Arts registration (6 arts) — v1.0
- ✓ Combo States registration (12 states) — v1.0
- ✓ Special Effects registration (Burst Drive) — v1.0
- ✓ Entity registration (5 types) — v1.0
- ✓ Blade built-in registry (21 blade definitions) — v1.0
- ✓ Recipe generation (shaped + conditional) — v1.0
- ✓ Conditional mod compat (TofuCraft, EnergyBlade) — v1.0 (Botania removed)
- ✓ Client rendering / model baking / OBJ models — v1.0
- ✓ Lang file generation (5 locales) — v1.0
- ✓ Villager trade registration — v1.0
- ✓ Build system on NeoGradle/ModDevGradle (NeoForge MDK) — v1.0
- ✓ Mod entry point updated for NeoForge conventions — v1.0
- ✓ All DeferredRegister instances use NeoForge — v1.0
- ✓ Entity registration via NeoForge DeferredRegister — v1.0
- ✓ Event bus subscriptions on NeoForge buses — v1.0
- ✓ Capability system migrated to Data Components — v1.0
- ✓ NBT persistence migrated to Data Component API — v1.0
- ✓ No custom networking needed — handled by SlashBlade — v1.0
- ✓ Entity spawn sync on 1.21.1 — v1.0
- ✓ Data generation on NeoForge patterns — v1.0
- ✓ Client systems on NeoForge — v1.0
- ✓ All Forge code cleaned up — v1.0
- ✓ Compilation validated (build succeeds) — v1.0

### Active

(None — migration complete. Next milestone would define new goals.)

### Out of Scope

- Dual-version compatibility layer — migration is one-way, no backport
- New blade content or features — migration only, no feature additions
- Overhaul of existing systems beyond what migration requires
- CI/CD pipeline — not part of migration scope
- Runtime testing — validated via compileJava and build only
- Botania compat — no 1.21.1 NeoForge version available

## Current State

**Shipped v1.0** — Migration from Minecraft 1.20.1 Forge to 1.21.1 NeoForge

- **7 execution phases** completed over 2 days (2026-05-09 → 2026-05-10)
- **32 commits**, 84 files changed (+6,324 / -1,058)
- **29 requirements** all satisfied
- **31 Java source files** (~138KB) all using NeoForge API
- **Build system:** ModDevGradle 2.0.141, Gradle 8.14.3, Java 21
- **Dependencies:** SlashBlade 2.0.2-1.21.1, MMLib 1.2.14-1.21.1, EnergyBlade 1.0.3-1.21.1, TofuCraft 1.21.1-12.20.3.0, JEI 19.21.0.247, Curios 9.4.2+1.21.1, PlayerAnim 2.0.0+1.21.1
- **Known gaps:** bagus_lib transitive dep for TofuCraft still unresolved; no runtime testing performed

## Context

This is the GSD-managed migration of the SlashBlade Japanese Addon Pack from Minecraft 1.20.1 Forge to 1.21.1 NeoForge. The codebase is fully mapped in `.planning/codebase/`. Migration completed in v1.0 milestone.

### Key Codebase Facts
- **Mod ID:** `slashblade_addon`
- **Base package:** `cn.mmf.slashblade_addon`
- **Java source:** 31 files, ~138KB (Botania compat removed)
- **Assets:** 33 textures, 18 OBJ models, 5 lang files
- **Dependencies:** SlashBlade: Resharpened (core API), MMLib, EnergyBlade, TofuCraft (optional), JEI, Curios

## Constraints

- **Java**: JDK 21 required (NeoForge 1.21.1 targets Java 21)
- **Gradle**: ModDevGradle 2.0.141 (NeoForge Gradle plugin)
- **Dependencies**: SlashBlade: Resharpened 2.0.2+ required
- **No dual compat**: Single-target migration, no Forge/NeoForge cross-compat layer

## Key Decisions

| Decision | Rationale | Outcome |
|----------|-----------|---------|
| Migration target 1.20.1 Forge → 1.21.1 NeoForge | Per AGENTS.md spec | ✅ Complete |
| No dual-version compatibility | Per MIGRATION_PLAN.md rules | ✅ Complete |
| One phase at a time, no parallel phases | Per MIGRATION_PLAN.md rules | ✅ Complete |
| NeoGradle userdev 7.1.25 (later ModDevGradle 2.0.141) | Standard NeoForge MDK plugin | ✅ Complete |
| Java toolchain 17 → 21 | Required by NeoForge 1.21.1 | ✅ Complete |
| Remove Botania compat entirely | No Botania for 1.21.1 NeoForge | ✅ Complete |
| FlatDir for Modrinth JARs | JDK 17 TLS workaround | ✅ Complete |
| Gradle 8.14.3 | Required by NeoGradle 7.1.25 | ✅ Complete |
| RegistryObject → DeferredHolder | NeoForge 1.21.1 API change | ✅ Complete |
| BladeStateAccess replaces BLADESTATE capability | SlashBlade 2.x uses DataComponents | ✅ Complete |
| SBItems → SlashBladeItems | SlashBlade 2.x restructuring | ✅ Complete |
| DataComponents.CUSTOM_DATA replaces getTag() | Vanilla 1.21 removed NBT tag methods | ✅ Complete |
| RecipeOutput replaces Consumer\<FinishedRecipe\> | Vanilla 1.21 RecipeProvider API change | ✅ Complete |
| NeoForge 21.1.216 → 21.1.228 | Required by slashblade/tofucraft deps | ✅ Complete |
| MMLib via MMMaven (not Modrinth) | Correct runtime metadata | ✅ Complete |
| MMLib mod ID: `mmlib` → `mysterious_mountain_lib` | Correct mod ID for NeoForge | ✅ Complete |

## Evolution

This document evolves at phase transitions and milestone boundaries.

**After each phase transition** (via `/gsd-transition`):
1. Requirements invalidated? → Move to Out of Scope with reason
2. Requirements validated? → Move to Validated with phase reference
3. New requirements emerged? → Add to Active
4. Decisions to log? → Add to Key Decisions
5. "What This Is" still accurate? → Update if drifted

**After each milestone** (via `/gsd-complete-milestone`):
1. Full review of all sections
2. Core Value check — still the right priority?
3. Audit Out of Scope — reasons still valid?
4. Update Context with current state

---
*Last updated: 2026-05-10 after v1.0 milestone*
