# Migration Roadmap: SlashBlade Japanese Addon Pack

**7 phases** | **29 requirements** | All v1 covered ✓

---

### Phase 0: Baseline Scan

**Goal:** Analyze full codebase for all Forge API touchpoints before making changes
**Mode:** mvp
**Success Criteria:**
1. Every Forge API usage (reg, event, capability, network, datagen, client) identified and catalogued
2. LOADER_API_MAP.md populated with all required Forge→NeoForge mappings
3. Missing NeoForge equivalents identified and researched
4. All dependency versions confirmed compatible with NeoForge 1.21.1

**Requirements:** (None — informational/audit phase)

---

### Phase 1: Build And Entry

**Goal:** Build system compiles on NeoForge 1.21.1 with minimal code changes
**Mode:** mvp
**Success Criteria:**
1. `./gradlew compileJava` succeeds with NeoForge MDK
2. `@Mod` entry point class loads on NeoForge without crashing
3. All dependencies resolved to 1.21.1 NeoForge versions

**Requirements:** BUILD-01, BUILD-02, BUILD-03, BUILD-04

---

### Phase 2: Registration And Lifecycle

**Goal:** All registries and event subscriptions work on NeoForge
**Mode:** mvp
**Success Criteria:**
1. All 6 SlashArts registered and recognized
2. All 12 ComboStates registered and recognized
3. All 5 entity types registered and spawnable
4. All event bus listeners fire correctly on NeoForge buses
5. Creative tab displays correctly

**Requirements:** REG-01, REG-02, REG-03, REG-04, EVENT-01, EVENT-02, EVENT-03

---

### Phase 3: Data And State

**Goal:** All data persistence and state management migrated from Capabilities to Data Components
**Mode:** mvp
**Success Criteria:**
1. TofuCraft blade energy system persists across save/load
2. Any capability-based data migrated to Data Components
3. No compile errors related to capability API

**Requirements:** DATA-01, DATA-02, DATA-03

---

### Phase 4: Networking And Sync

**Goal:** All custom networking uses NeoForge Payload system; entity sync works correctly
**Mode:** mvp
**Success Criteria:**
1. Custom packets converted to NeoForge Payloads
2. Entity spawn sync works (summoned swords visible to other players)
3. No compile errors related to networking API

**Requirements:** NET-01, NET-02

---

### Phase 5: Datagen And Resources

**Goal:** All data generation produces correct 1.21.1 output
**Mode:** mvp
**Success Criteria:**
1. `./gradlew runData` runs without errors
2. All 21 blade definitions generate correctly
3. All ~30 recipes generate correctly
4. Entity drops and tags generate correctly
5. Output files use NeoForge-compatible format

**Requirements:** DGEN-01, DGEN-02, DGEN-03, DGEN-04, DGEN-05

---

### Phase 6: Client Systems

**Goal:** All client-side rendering, particles, and effects work on NeoForge
**Mode:** mvp
**Success Criteria:**
1. All 18 OBJ models render correctly in-game
2. Entity renderers display summoned sword entities
3. Particles (if any) render correctly
4. Item model properties work (sheath state, etc.)

**Requirements:** CLIENT-01, CLIENT-02, CLIENT-03, CLIENT-04

---

### Phase 7: Cleanup And Validation

**Goal:** Final cleanup, compilation, and runtime validation
**Mode:** mvp
**Success Criteria:**
1. No Forge imports or API usages remain
2. `./gradlew build` succeeds
3. `./gradlew runData` produces clean output
4. Game loads server-side and client-side without errors
5. All 30+ blades function identically to pre-migration

**Requirements:** CLEAN-01, CLEAN-02, CLEAN-03, CLEAN-04, CLEAN-05

---

## Backlog

(None — all requirements mapped to phases.)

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
| DATA-01 | Phase 3 | Pending |
| DATA-02 | Phase 3 | Pending |
| DATA-03 | Phase 3 | Pending |
| NET-01 | Phase 4 | Pending |
| NET-02 | Phase 4 | Pending |
| DGEN-01 | Phase 5 | Pending |
| DGEN-02 | Phase 5 | Pending |
| DGEN-03 | Phase 5 | Pending |
| DGEN-04 | Phase 5 | Pending |
| DGEN-05 | Phase 5 | Pending |
| CLIENT-01 | Phase 6 | Pending |
| CLIENT-02 | Phase 6 | Pending |
| CLIENT-03 | Phase 6 | Pending |
| CLIENT-04 | Phase 6 | Pending |
| CLEAN-01 | Phase 7 | Pending |
| CLEAN-02 | Phase 7 | Pending |
| CLEAN-03 | Phase 7 | Pending |
| CLEAN-04 | Phase 7 | Pending |
| CLEAN-05 | Phase 7 | Pending |

**Coverage:**
- v1 requirements: 29 total
- Mapped to phases: 29
- Unmapped: 0 ✓
