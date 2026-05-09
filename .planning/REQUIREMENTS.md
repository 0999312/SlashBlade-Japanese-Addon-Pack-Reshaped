# Requirements: SlashBlade Japanese Addon Pack (Migration)

**Defined:** 2026-05-09
**Core Value:** All existing blades, slash arts, combos, and special effects work identically on NeoForge 1.21.1

## v1 Requirements

### Build & Entry

- [ ] **BUILD-01**: Build system uses NeoGradle with NeoForge MDK (was ForgeGradle)
- [ ] **BUILD-02**: Mod metadata uses `neoforge.mods.toml` (was `mods.toml`)
- [ ] **BUILD-03**: Mod entry point `@Mod` annotated class compiles on NeoForge 1.21.1
- [ ] **BUILD-04**: Project compiles with `./gradlew compileJava` on JDK 21

### Registration & Lifecycle

- [ ] **REG-01**: All DeferredRegister instances use NeoForge's `DeferredRegister` (same API but NeoForge variant)
- [ ] **REG-02**: Custom registry entries (SlashArts, ComboStates, SpecialEffects) register correctly on NeoForge
- [ ] **REG-03**: Entity types register via NeoForge DeferredRegister (was RegisterEvent)
- [ ] **REG-04**: Creative tab registration updated for NeoForge
- [ ] **EVENT-01**: Mod event bus subscriptions updated for NeoForge mod bus
- [ ] **EVENT-02**: Forge event bus subscriptions updated for NeoForge game bus
- [ ] **EVENT-03**: Lifecycle events (commonSetup, register) use NeoForge equivalents

### Data & State

- [x] **DATA-01**: Capability-based features migrated to NeoForge Data Components
- [x] **DATA-02**: NBT persistence logic updated for NeoForge data component API
- [x] **DATA-03**: Saved data / world persistence migrated (if applicable)

### Networking & Sync

- [x] **NET-01**: Custom packet handling migrated to NeoForge Payload system
- [x] **NET-02**: Entity spawn sync uses NeoForge entity registration patterns

### Datagen & Resources

- [x] **DGEN-01**: Data generation entry point uses NeoForge datagen (was GatherDataEvent)
- [x] **DGEN-02**: Blade built-in registry generates correctly via RegistrySetBuilder
- [x] **DGEN-03**: Recipes generate correctly (shaped + conditional)
- [x] **DGEN-04**: Entity loot drops generate correctly
- [x] **DGEN-05**: Tags and other datagen outputs produce valid 1.21.1 resources

### Client Systems

- [x] **CLIENT-01**: Client registration handler updated for NeoForge mod bus
- [x] **CLIENT-02**: Item model properties / model baking work on NeoForge
- [x] **CLIENT-03**: Entity renderers register via NeoForge client APIs
- [x] **CLIENT-04**: Particle registration updated for NeoForge

### Cleanup & Validation

- [x] **CLEAN-01**: All Forge-specific imports and API usages removed
- [x] **CLEAN-02**: All dependencies resolved to NeoForge 1.21.1 versions
- [x] **CLEAN-03**: `./gradlew build` succeeds without errors
- [x] **CLEAN-04**: `./gradlew runData` produces valid output
- [x] **CLEAN-05**: PROGRESS.md updated with completion status

## v2 Requirements

(None — this is a one-shot migration with no deferred features.)

## Out of Scope

| Feature | Reason |
|---------|--------|
| Dual-version compat layer | Migration is one-way Forge→NeoForge, no backport |
| New blade content or features | Migration only — no feature additions |
| Overhaul of existing systems | Beyond what migration strictly requires |
| CI/CD pipeline setup | Not part of migration scope |
| New mod publishing workflow | Manual first migration, publish later |

## Traceability

| Requirement | Phase | Status |
|-------------|-------|--------|
| BUILD-01 | Phase 1 | Pending |
| BUILD-02 | Phase 1 | Pending |
| BUILD-03 | Phase 1 | Pending |
| BUILD-04 | Phase 1 | Pending |
| REG-01 | Phase 2 | Pending |
| REG-02 | Phase 2 | Pending |
| REG-03 | Phase 2 | Pending |
| REG-04 | Phase 2 | Pending |
| EVENT-01 | Phase 2 | Pending |
| EVENT-02 | Phase 2 | Pending |
| EVENT-03 | Phase 2 | Pending |
| DATA-01 | Phase 3 | Complete |
| DATA-02 | Phase 3 | Complete |
| DATA-03 | Phase 3 | Complete |
| NET-01 | Phase 4 | Complete |
| NET-02 | Phase 4 | Complete |
| DGEN-01 | Phase 5 | Complete |
| DGEN-02 | Phase 5 | Complete |
| DGEN-03 | Phase 5 | Complete |
| DGEN-04 | Phase 5 | Complete |
| DGEN-05 | Phase 5 | Complete |
| CLIENT-01 | Phase 6 | Complete |
| CLIENT-02 | Phase 6 | Complete |
| CLIENT-03 | Phase 6 | Complete |
| CLIENT-04 | Phase 6 | Complete |
| CLEAN-01 | Phase 7 | Complete |
| CLEAN-02 | Phase 7 | Complete |
| CLEAN-03 | Phase 7 | Complete |
| CLEAN-04 | Phase 7 | Complete |
| CLEAN-05 | Phase 7 | Complete |

**Coverage:**
- v1 requirements: 29 total
- Mapped to phases: 29
- Unmapped: 0 ✓

---
*Requirements defined: 2026-05-09*
*Last updated: 2026-05-09 after initial definition*
