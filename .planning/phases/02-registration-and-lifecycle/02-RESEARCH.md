# Phase 2: Registration And Lifecycle — Research

## Key API Changes (Forge → NeoForge 1.21.1)

### DeferredRegister

**Forge:**
```java
public static final DeferredRegister<SlashArts> SLASH_ARTS = DeferredRegister.create(SlashArts.REGISTRY_KEY, MODID);
public static final RegistryObject<SlashArts> RAPID_BLISTERING = SLASH_ARTS.register("rapid_blistering", () -> new RapidBlisteringSwords());
```

**NeoForge:**
```java
public static final DeferredRegister<SlashArts> SLASH_ARTS = DeferredRegister.create(SlashArts.REGISTRY_KEY, MODID);
public static final DeferredHolder<SlashArts, SlashArts> RAPID_BLISTERING = SLASH_ARTS.register("rapid_blistering", () -> new RapidBlisteringSwords());
```

Key: `RegistryObject<T>` → `DeferredHolder<REG, T extends REG>`. In NeoForge, `DeferredHolder<R, T extends R>` extends both `Supplier<T>` and `Holder<T>`. The `R` parameter is the registry type.

### Entity Registration

**Forge (via RegisterEvent):**
```java
@SubscribeEvent
public static void register(RegisterEvent event) {
    event.register(ForgeRegistries.Keys.ENTITY_TYPES, helper -> {
        helper.register(prefix("blistering_swords"), BlisteringSwordsEntity::new);
    });
}
```

**NeoForge (via DeferredRegister):**
```java
public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPES, MODID);
public static final DeferredHolder<EntityType<?>, EntityType<BlisteringSwordsEntity>> BLISTERING_SWORDS = ENTITY_TYPES.register("blistering_swords", () -> EntityType.Builder.<BlisteringSwordsEntity>of(BlisteringSwordsEntity::new, MobCategory.MISC).sized(0.5f, 0.5f).build(prefix("blistering_swords").toString()));
```

### Event Bus Subscriptions

**Forge:**
```java
@Mod.EventBusSubscriber(modid = MODID) // nested in @Mod
MinecraftForge.EVENT_BUS.register(this);
MinecraftForge.EVENT_BUS.register(SomeClass.class);
```

**NeoForge:**
```java
@EventBusSubscriber(modid = MODID) // separate annotation at net.neoforged.fml.common.EventBusSubscriber
NeoForge.EVENT_BUS.register(this);
NeoForge.EVENT_BUS.register(SomeClass.class);
```

`@EventBusSubscriber` is now at `net.neoforged.fml.common.EventBusSubscriber` (was `net.minecraftforge.fml.common.Mod.EventBusSubscriber`). An optional `bus` parameter: `bus = Bus.MOD` for mod bus, default `Bus.GAME` for game bus.

### Mod Constructor

**Forge:**
```java
public SlashBladeAddon() {
    IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
    ...
}
```

**NeoForge:**
```java
public SlashBladeAddon(IEventBus modBus) {
    ...
}
```

### Capability → Data Component / Attachment

**Forge (Capabilities):**
```java
capability(ItemSlashBlade.BLADESTATE).orElse(...)
ConcentrationRankCapabilityProvider.RANK_POINT
SimpleBladeStateCapabilityProvider
ICapabilityProvider
```

**NeoForge (Data Components / Attachments):**
SlashBlade 2.x has replaced capabilities with its own system. Need to check:
- `BladeStateAccess` replaces `ItemSlashBlade.BLADESTATE` capability
- `AttachmentType` replaces `Capability<?>` for rank points
- `DataComponentMap` replaces `ICapabilityProvider` for items

### Creative Tab

**Forge:**
```java
@SubscribeEvent
public static void buildContents(BuildCreativeModeTabContentsEvent event) {
    if (event.getTabKey() == CreativeModeTabs.COMBAT) ...
}
```

**NeoForge:** Same event but import path may differ. The event is fired on mod bus in NeoForge.

### Conditional Recipes

**Forge:**
```java
ConditionalRecipe.builder()
    .addCondition(...)
    .addRecipe(...)
    .build()
```

**NeoForge:** Use `neoforge:conditions` with IR cementFactory. The `ConditionalRecipe` class may not exist. Need to use `RecipeProvider` with condition wrappers.

### Model Events

**Forge:**
```java
ModelEvent.BakingCompleted
```

**NeoForge:**
`ModelEvent.BakingCompleted` may be at a different package. Check `net.neoforged.neoforge.client.event.ModelEvent`.

### Tags

**Forge:**
```java
Tags.Items.GUNPOWDER
```

**NeoForge:**
In 1.21, `Tags.Items` still exists (it's a Vanilla class). The API may have changed — check if `Tags.Items.GUNPOWDER` is still valid or if it's now `ItemTags.GUNPOWDER`.

### Vanilla 1.21 Changes

- `FinishedRecipe` → `RecipeOutput` or `Consumer<FinishedRecipe>` → `RecipeOutput` in some recipe APIs
- `PotionUtils` — some methods may have been removed/changed
- `Enchantments.SHARPNESS` → `ResourceKey<Enchantment>` (already fixed in Phase 1)
- `EnchantmentDefinition` constructor may require `Holder<Enchantment>` instead of `ResourceLocation`

## SlashBlade 2.x API Changes (from docs/mods/SLASHBLADE.md)

- `SBItems` class may have been restructured — items found elsewhere
- `BladeStateAccess` replaces capability-based `ItemSlashBlade.BLADESTATE`
- `ConcentrationRankCapabilityProvider.RANK_POINT` → `AttachmentType` pattern
- `SimpleBladeStateCapabilityProvider` — may not exist in 2.x
- `RegistryObject<T>` → `DeferredHolder<T, T>` (used by SlashBlade's registries)
