# CONVENTIONS.md — Code Conventions

**Date:** 2026-05-09
**Focus:** quality
**Scope:** full repo

## Language & Style

- **Language:** All code and documentation is in English (class names, variables, comments) with Chinese commit messages
- **Java version:** 17 (LTS)
- **Naming conventions:**
  - Classes: PascalCase (`SlashBladeAddon`, `BlisteringSwordsEntity`)
  - Methods: camelCase (`commonSetup`, `onRegisterRenderers`)
  - Fields/constants: UPPER_CASE for static final (`MODID`, `REGISTRY_KEY`), camelCase for instance
  - Packages: all lowercase (`cn.mmf.slashblade_addon`, `specialattacks`)
  - JSON files: snake_case for data files (`slash_blade_tofu_diamond.json`)

## Code Organization

- **One class per file** — standard Java convention
- **File order:** package → imports → class → fields → constructor → methods → inner classes
- **Import style:** Wildcard imports are **not used**; all imports are explicit
- **Line endings:** platform-dependent (GitHub cross-platform repo)
- **Encoding:** UTF-8 (set in `build.gradle` line 220)

## Forge Modding Patterns

### Registry Pattern (DeferredRegister style)
```java
public static final DeferredRegister<SlashArts> SLASH_ARTS =
    DeferredRegister.create(SlashArts.REGISTRY_KEY, SlashBladeAddon.MODID);
public static final RegistryObject<SlashArts> FIRE_SPIRAL =
    SLASH_ARTS.register("fire_spiral", FireSpiral::new);
```
Used in: `SBASlashArtsRegistry`, `SBAComboStateRegistry`, `SBASpecialEffectsRegistry`

### Registry Pattern (RegisterEvent style — older Forge pattern)
```java
public static EntityType<BlisteringSwordsEntity> BlisteringSwords;
public static void register(RegisterEvent event) {
    event.register(ForgeRegistries.Keys.ENTITY_TYPES, helper -> {
        BlisteringSwords = helper.register(...);
    });
}
```
Used in: `SBAEntitiesRegistry`, `SBATofuCraftItems`

### Conditional Mod Loading
```java
if (ModList.get().isLoaded(BotaniaAPI.MODID)) {
    SBABotaniaCompat.COMBO_STATES.register(modEventBus);
}
```

### Event Subscription Styles

**Style 1: Manual registration in constructor**
```java
public SlashBladeAddon() {
    IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
    modEventBus.addListener(this::commonSetup);
    MinecraftForge.EVENT_BUS.register(this);
}
```

**Style 2: Static @EventBusSubscriber**
```java
@EventBusSubscriber(value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class SJAPClientHandler { ... }
```

### Null Safety

- **@Nullable** from `org.jetbrains.annotations` is used on method parameters that may be null:
  - `@Nullable Level level` — entity rendering context
  - `@Nullable ICapabilityProvider cap` — capability provider
  - `@Nullable MerchantOffer` — villager trade result
- **@NotNull** from `org.jetbrains.annotations` is used minimally (only in `TofuSlashBladeItem.java`)
- **@javax.annotation.Nullable** used once (same file)
- **Most methods lack null-safety annotations** — parameters/methods that could return null are not consistently annotated

### Error Handling

- **No try-catch blocks** in the entire codebase
- No custom exceptions
- No `throw` statements
- Error handling is done via:
  - `Optional` chaining (`.ifPresent()`, `.orElse()`)
  - `orElseThrow(NullPointerException::new)` (2 occurrences in `specialattacks/`)
  - `Objects.requireNonNull()` (implicit via method contracts)
  - Capability access via `LazyOptional`

### Logging

- Single logger declared in `SlashBladeAddon.java`: `public static final Logger LOGGER = LogUtils.getLogger();`
- **Logger is never used** — no `LOGGER.info()`, `LOGGER.warn()`, or `LOGGER.error()` calls anywhere

### Resource Location Pattern
```java
public static ResourceLocation prefix(String path) {
    return new ResourceLocation(MODID, path);
}
```
Helper method in the main mod class. Used extensively throughout the codebase.

## Data Generation Patterns

### RegistrySetBuilder
```java
RegistrySetBuilder builder = new RegistrySetBuilder()
    .add(SlashBladeDefinition.REGISTRY_KEY, SlashBladeAddonBuiltInRegistry::registerAll)
    .add(SBAEntityDropRegistry.REGISTRY_KEY, SBAEntityDropRegistry::registerAll);
```

### Recipe Pattern
```java
SlashBladeShapedRecipeBuilder.shapedRecipe(bladeKey, ...)
    .pattern("  A", " B ", "C  ")
    .define('A', ...)
    .define('B', ...)
    .unlockedBy("has_blade", ...)
    .save(consumer);
```

### Conditional Recipes
```java
ConditionalRecipe.builder()
    .addCondition(new ModLoadedCondition("tofucraft"))
    .addRecipe(...)
    .build(consumer, loc);
```

## Mixin

- Mixin is declared in `build.gradle` as an annotation processor (`org.spongepowered.mixin:0.8.5:processor`)
- **No actual Mixin classes exist** in this codebase — mixin capability is declared but unused

## Documentation Conventions

- **No Javadoc** on any Java class or method
- No inline code comments — zero `//` or `/* */` comments in source files
- No `TODO`, `FIXME`, `HACK`, `XXX`, or `BUG` comments anywhere in the codebase

## File Size Profile

| Size Range | Count | Files |
|------------|-------|-------|
| < 50 lines | 14 | Small utility classes (entity stubs, registries, effects) |
| 50-100 lines | 9 | Medium classes (attacks, event handlers) |
| 100-200 lines | 5 | Larger classes (BlisteringSwordsEntity, TofuSlashBladeItem, FireSpiral, etc.) |
| 200-400 lines | 2 | SlashBladeAddonRecipeProvider (341), BlisteringSwordsEntity (205) |
| 400+ lines | 1 | SlashBladeAddonBuiltInRegistry (625) |
