# Phase 1: Build And Entry — Discussion Log

> **Audit trail only.** Do not use as input to planning, research, or execution agents.
> Decisions are captured in CONTEXT.md — this log preserves the alternatives considered.

**Date:** 2026-05-09
**Phase:** 01-build-and-entry
**Areas discussed:** Unavailable Dependencies, Gradle + JDK, Publishing + CI

---

## Unavailable Dependencies

**SlashBlade: Resharpened**

| Option | Description | Selected |
|--------|-------------|----------|
| Use 1.21.1 build | A 1.21.1 NeoForge build exists — use it directly | ✓ |
| Stub/interface | Create minimal stubs to compile against | |
| Contact upstream | Pause until availability confirmed | |

**User's choice:** Provided exact dependency string: `mods.flammpfeil.slashblade:SlashBlade_Resharped:2.0.2-1.21.1` from MMMaven

**Other Dependencies — per-dependency confirmations:**

| Dependency | Version String | Source |
|------------|---------------|--------|
| MMLib | `maven.modrinth:mmlib:1.2.14-1.21.1` | Modrinth Maven |
| EnergyBlade | `cn.mmf.energyblade:energyblade:1.0.3-1.21.1` | MMMaven |
| TofuCraft Reload | `maven.modrinth:tofucraftreload:1.21.1-12.20.3.0` | Modrinth Maven |
| Botania | Remove compat entirely | N/A |

---

## Gradle + JDK

| Option | Description | Selected |
|--------|-------------|----------|
| Standard NeoGradle | net.neoforged.moddev plugin, Gradle 8.7+, JDK 21 toolchain | ✓ |
| Manual setup | Keep Gradle 8.6, manual config | |
| Let agent decide | No strong opinion | |

**User's choice:** Standard NeoGradle setup
**Notes:** Standard NeoForge MDK plugin approach. Upgrade JDK toolchain from 17 to 21.

---

## Publishing + CI

**Publishing:**

| Option | Description | Selected |
|--------|-------------|----------|
| Keep modpublisher | Same plugin, update for NeoForge metadata | ✓ |
| Drop for now | Remove publishing config | |
| Let agent decide | Use judgment | |

**User's choice:** Keep modpublisher plugin.

**CI:**

| Option | Description | Selected |
|--------|-------------|----------|
| Skip CI | No CI work — pure migration focus | ✓ |
| Add GitHub Actions | Set up basic compile check CI now | |

**User's choice:** Skip CI for now.

---

## the agent's Discretion

- Exact Gradle wrapper version (8.7 vs 8.8 vs 8.9)
- Exact NeoGradle plugin version
- `java-version.txt` config for toolchain
- Run config (client/server/data) task setup details
- Whether to keep `org.gradle.toolchains.foojay-resolver-convention`

## Deferred Ideas

- CI pipeline setup — skip for migration phase
- Publishing configuration details — handled in cleanup phase
