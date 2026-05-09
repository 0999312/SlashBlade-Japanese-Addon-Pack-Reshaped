# Project Retrospective

*A living document updated after each milestone. Lessons feed forward into future planning.*

## Milestone: v1.0 — Migration

**Shipped:** 2026-05-10
**Phases:** 8 | **Plans:** 9 | **Sessions:** 7

### What Was Built
- Full build system migration from ForgeGradle to NeoGradle/ModDevGradle (Gradle 8.14.3, Java 21, NeoForge 21.1.228)
- All 31 Java source files migrated from Forge 1.20.1 to NeoForge 1.21.1 API (registries, events, capabilities→data components, data gen)
- ~100 compilation errors resolved across 21 files covering SlashBlade 2.x API changes, Vanilla 1.21 changes, and NeoForge patterns
- Botania compat removed (4 files); TofuCraft and EnergyBlade compat preserved and migrated
- Build and datagen both verified clean (`./gradlew build` and `./gradlew runData` succeed)

### What Worked
- Phase-by-phase execution with clear boundaries prevented scope creep
- Deferred compile errors from Phase 1 to Phase 2 was the right call — understanding SlashBlade 2.x API was needed before fixing registry-level errors
- YOLO mode kept momentum high — no unnecessary gates for a well-understood migration
- Verification-only phases (3, 4, 6) were efficient — confirmed requirements satisfied with zero code changes
- Datagen environment issues (NeoForge version, MMLib runtime, mod ID) were caught and fixed in Phase 5

### What Was Inefficient
- REQUIREMENTS.md traceability table wasn't kept in sync during execution — by Phase 2 completion, it only showed 19/29 complete when actually all were done
- STATE.md had phase 2 stuck at "◐ In Progress" even after both plans completed — forgetting to update state after Phase 2
- JDK 17 TLS issues cost ~15min of manual workaround (flatDir + PowerShell downloads) — should have switched to JDK 21 earlier
- No parallel phase execution — purely sequential meant total wall clock = sum of all phases

### Patterns Established
- `DeferredRegister` + `DeferredHolder` for all registry types (SlashArts, ComboStates, SpecialEffects, Entities, Items)
- `BladeStateAccess.of(stack)` for blade state queries (replaces `getCapability`)
- `DataComponents.CUSTOM_DATA` for custom item NBT
- `output.withConditions(modLoaded(...))` for conditional recipes (replaces `ConditionalRecipe.builder()`)
- `RecipeOutput` for datagen recipe building (replaces `Consumer<FinishedRecipe>`)
- `EventBusSubscriber` (separate annotation) not nested in `@Mod`
- `ResourceLocation.fromNamespaceAndPath()` (no more `new ResourceLocation()` or `.of()`)

### Key Lessons
1. Keep REQUIREMENTS.md traceability table in sync after each phase to avoid stale status at milestone close
2. Switch to JDK 21 immediately at project start — avoids JDK 17 TLS issues with modern CDNs
3. Update STATE.md immediately after each plan completes, not at phase boundary
4. Verification-only phases are valuable but shouldn't be separate phases — fold into the execution phase they verify
5. ModDevGradle is the current standard over Userdev — start with it next time

### Cost Observations
- Model mix: 100% AI-assisted (single model throughout)
- Sessions: 7 (one per phase)
- Notable: 2-day turnaround for full migration including environment workarounds

---

## Cross-Milestone Trends

### Process Evolution

| Milestone | Sessions | Phases | Key Change |
|-----------|----------|--------|------------|
| v1.0 | 7 | 8 | Initial migration — established all patterns |

### Cumulative Quality

| Milestone | Tests | Coverage | Zero-Dep Additions |
|-----------|-------|----------|-------------------|
| v1.0 | 0 | N/A | 0 (migration only) |

### Top Lessons (Verified Across Milestones)

1. *First milestone — baseline established for cross-milestone tracking in v1.1+*
