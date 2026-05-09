# Phase 1: Build And Entry — Research

## NeoForge 1.21.1 Build System

### NeoGradle (net.neoforged.gradle.userdev) v7.1.25+

NeoForge 1.21.1 uses the `net.neoforged.gradle.userdev` Gradle plugin (NeoGradle >= 7.1), replacing ForgeGradle.

**Key changes from ForgeGradle:**
- Plugin: `net.neoforged.gradle.userdev` (was `net.minecraftforge.gradle`)
- Maven repo: `https://maven.neoforged.net/releases` (was `https://maven.minecraftforge.net`)
- No `fg.deobf` wrapper — all dependencies use standard `implementation`/`compileOnly`/`runtimeOnly`
- Run configs use `runs { configureEach { ... } }` DSL instead of `minecraft { runs { ... } }`
- Data generation: arguments set in `runs.data { arguments.addAll ... }` (was separate `GatherDataEvent`)

### build.gradle Template (NeoForge 1.21.1)

```groovy
plugins {
    id 'java-library'
    id 'maven-publish'
    id 'net.neoforged.gradle.userdev' version '7.1.25'
}

java.toolchain.languageVersion = JavaLanguageVersion.of(21)

dependencies {
    implementation "net.neoforged:neoforge:${neo_version}"
}

runs {
    configureEach {
        systemProperty 'forge.logging.markers', 'REGISTRIES'
        systemProperty 'forge.logging.console.level', 'debug'
        workingDirectory project.layout.projectDirectory.dir('run').dir(name)
        modSource project.sourceSets.main
    }
    client {
        systemProperty 'neoforge.enabledGameTestNamespaces', project.mod_id
    }
    server {
        systemProperty 'neoforge.enabledGameTestNamespaces', project.mod_id
        argument '--nogui'
    }
    data {
        arguments.addAll '--mod', project.mod_id, '--all',
            '--output', file('src/generated/resources/').getAbsolutePath(),
            '--existing', file('src/main/resources/').getAbsolutePath()
    }
}
```

### gradle.properties (NeoForge 1.21.1)

Key properties:
```
minecraft_version=1.21.1
neo_version=21.1.XX  (latest NeoForge build for 1.21.1)
loader_version_range=[1,)
```

### settings.gradle

```groovy
pluginManagement {
    repositories {
        gradlePluginPortal()
        maven { url = 'https://maven.neoforged.net/releases' }
    }
}
plugins {
    id 'org.gradle.toolchains.foojay-resolver-convention' version '1.0.0'
}
```

### META-INF/neoforge.mods.toml

The mod metadata file changes from `mods.toml` to `neoforge.mods.toml`. Key differences:
- No `modLoader`/`loaderVersion`/`license` sections (moved to gradle.properties or build.gradle)
- `[[mods]]` entries use same format
- `[[dependencies.${modId}]]` entries use same format with added `side` field
- `${...}` substitution via `ProcessResources` expansion similar to Forge
- Access transformers via `[[accessTransformers]]` array of tables

### Dependency Migration

| Current (Forge 1.20.1) | Target (NeoForge 1.21.1) | Source |
|---|---|---|
| `net.minecraftforge:forge:47.1.47` | `net.neoforged:neoforge:21.1.X` | NeoForge Maven |
| SlashBlade 1.4.46 | `mods.flammpfeil.slashblade:SlashBlade_Resharped:2.0.2-1.21.1` | MMMaven |
| MMLib 1.5.25 | `maven.modrinth:mmlib:1.2.14-1.21.1` | Modrinth Maven |
| EnergyBlade 1.0.1 | `cn.mmf.energyblade:energyblade:1.0.3-1.21.1` | MMMaven |
| TofuCraft curse:5350643 | `maven.modrinth:tofucraftreload:1.21.1-12.20.3.0` | Modrinth Maven |
| Botania (removed) | N/A | N/A |

### Mod Entry Point (SlashBladeAddon.java)

NeoForge `@Mod` annotation works the same way. The class constructor needs updates:
- `FMLJavaModLoadingContext.get().getModEventBus()` → constructor parameter `IEventBus modBus`
- `MinecraftForge.EVENT_BUS.register()` → `NeoForge.EVENT_BUS.register()`
- `RegistryObject<T>` → `DeferredHolder<T, T>` (if SlashBlade API uses this)

### pack.mcmeta

- 1.20.1: `pack_format: 15`
- 1.21.1: `pack_format: 34` (pack version bumped significantly)

### Java Version

- NeoForge 1.21.1 requires Java 21
- Source/target level changes from 17 to 21
- toolchain: `JavaLanguageVersion.of(21)`

### Maven Repositories

Need to add:
- `https://maven.neoforged.net/releases` (NeoForge, replaces `https://maven.minecraftforge.net`)
- `https://api.modrinth.com/maven` (Modrinth — for MMLib, TofuCraft)

Remove:
- `https://maven.minecraftforge.net` (replaced by NeoForge)
- `https://repo.spongepowered.org/repository/maven-public` (no mixins used)
- `https://maven.kosmx.dev` — keep for Player Animation Lib

### Potential Issues

1. **SlashBlade API changes**: `RegistryObject<T>` → `DeferredHolder<T, T>` may break registry files
2. **Botania removal**: Botania compat code must be removed or conditionally skipped (already decided: remove fully)
3. **TofuCraft energy API**: May have changed in 1.21.1 — needs verification
4. **Conditional recipes**: `ConditionalRecipe` from Forge may not exist in NeoForge — may need `neoforge:conditions`
5. **No `fg.deobf`**: All deobfuscation handled by NeoGradle automatically
