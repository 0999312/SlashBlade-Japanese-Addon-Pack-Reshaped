# Milestones

## v1.0

| Field | Value |
|-------|-------|
| **Version** | v1.0 |
| **Name** | Migration |
| **Shipped** | 2026-05-10 |
| **Phases** | 8 (0-7) |
| **Plans** | 9 |
| **Commits** | 32 |
| **Files changed** | 84 (+6,324 / -1,058) |
| **Requirements** | 29/29 satisfied |

### Accomplishments

1. Build system migrated from ForgeGradle to NeoGradle/ModDevGradle (Gradle 8.14.3, Java 21, NeoForge 21.1.228)
2. All ~100 compilation errors resolved across 21 Java files (SlashBlade 2.x API, NeoForge patterns, Vanilla 1.21 changes)
3. Zero old Forge API patterns remain — capabilities, events, registries all migrated
4. Botania compat removed; TofuCraft and EnergyBlade compat preserved and migrated
5. Datagen fully working; `./gradlew build` succeeds with zero errors

### Known Gaps

- `bagus_lib` transitive dep for TofuCraft unresolved (blocks runData for tofu recipes)
- No runtime testing performed (compileJava and build only)
- TofuSlashBladeItem.initCapabilities() removed without verified replacement path
