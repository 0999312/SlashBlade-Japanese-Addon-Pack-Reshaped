# SlashBlade Japanese Addon Pack: Reshaped

## What This Is

A Minecraft mod that adds 30+ Japanese-themed blades (katanas, tantos, nodachis) as a content addon for SlashBlade: Resharpened. Includes custom slash arts, combo states, special effects, entity summons, and optional compat with Botania and TofuCraft. Currently built for **Minecraft 1.20.1 Forge** — undergoing migration to **Minecraft 1.21.1 NeoForge**.

## Core Value

All existing blades, slash arts, combos, and special effects work identically on NeoForge 1.21.1 — players notice no difference.

## Requirements

### Validated

- ✓ Slash Arts registration (6 arts) — existing (1.20.1 Forge)
- ✓ Combo States registration (12 states) — existing
- ✓ Special Effects registration (Burst Drive) — existing
- ✓ Entity registration (5 types) — existing
- ✓ Blade built-in registry (21 blade definitions) — existing
- ✓ Recipe generation (shaped + conditional) — existing
- ✓ Conditional mod compat (Botania, TofuCraft, EnergyBlade) — existing
- ✓ Client rendering / model baking / OBJ models — existing
- ✓ Lang file generation (5 locales) — existing
- ✓ Villager trade registration — existing

### Active

- [ ] **BUILD-01**: Build system migrated from ForgeGradle to NeoGradle with NeoForge MDK
- [ ] **BUILD-02**: Mod entry point updated for NeoForge conventions
- [ ] **REG-01**: All DeferredRegister instances use NeoForge's registry system
- [ ] **REG-02**: Entity registration migrated from RegisterEvent to NeoForge DeferredRegister
- [ ] **EVENT-01**: Mod event bus and Forge event bus subscriptions migrated to NeoForge buses
- [ ] **DATA-01**: Capability system migrated to NeoForge Data Components
- [ ] **DATA-02**: NBT persistence migrated to updated Data Component API
- [ ] **NET-01**: Custom networking migrated to NeoForge Payload system
- [ ] **NET-02**: Entity spawn synchronization updated for 1.21.1
- [ ] **DATA-03**: Data generation updated for NeoForge patterns (GatherDataEvent → NeoForge datagen)
- [ ] **CLIENT-01**: Client-only systems (renderers, overlays, input) updated for NeoForge
- [ ] **CLIENT-02**: Particle system updated for NeoForge client APIs
- [ ] **CLEAN-01**: All Forge-specific code and imports cleaned up
- [ ] **CLEAN-02**: Compilation and runtime validated end-to-end

### Out of Scope

- Dual-version compatibility layer — migration is one-way, no backport
- New blade content or features — migration only, no feature additions
- Overhaul of existing systems beyond what migration requires

## Context

This is the GSD-managed migration of the SlashBlade Japanese Addon Pack from Minecraft 1.20.1 Forge to 1.21.1 NeoForge. The existing codebase is well-mapped (see `.planning/codebase/`). The migration follows a 7-phase plan from `docs/migration/MIGRATION_PLAN.md`.

### Key Codebase Facts
- **Mod ID:** `slashblade_addon`
- **Base package:** `cn.mmf.slashblade_addon`
- **Java source:** 31 files, ~138KB
- **Assets:** 33 textures, 18 OBJ models, 5 lang files
- **Dependencies:** SlashBlade: Resharpened (core API), MMLib, EnergyBlade, TofuCraft, Botania (optional)
- **Existing mapping:** Full codebase map in `.planning/codebase/` (ARCHITECTURE.md, STACK.md, STRUCTURE.md)

## Constraints

- **Java**: JDK 21 required (NeoForge 1.21.1 targets Java 21, up from Java 17)
- **Gradle**: Needs NeoGradle (NeoForge Gradle plugin) instead of ForgeGradle
- **Dependencies**: SlashBlade: Resharpened must have a 1.21.1 NeoForge version available
- **No dual compat**: Single-target migration, no Forge/NeoForge cross-compat layer

## Key Decisions

| Decision | Rationale | Outcome |
|----------|-----------|---------|
| Migration target 1.20.1 Forge → 1.21.1 NeoForge | Per AGENTS.md spec | — Pending |
| No dual-version compatibility | Per MIGRATION_PLAN.md rules | — Pending |
| One phase at a time, no parallel phases | Per MIGRATION_PLAN.md rules | — Pending |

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
*Last updated: 2026-05-09 after initialization*
