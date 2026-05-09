# Phase 3: Data And State — Research

## Current State

Most capability → Data Component migration was already completed in Phase 2. Specifically:

### Completed in Phase 2
- **TofuSlashBladeItem.java**: Uses `DataComponents.CUSTOM_DATA` with `CustomData.of(tag)` for TF energy persistence
- **TofuSlashBladeItem.java**: Uses `inst.get(DataComponents.CUSTOM_DATA)` and `inst.set(DataComponents.CUSTOM_DATA, ...)` for read/write
- **All entity/attack files**: `BladeStateAccess.of(stack)` replaces `stack.getCapability(ItemSlashBlade.BLADESTATE)` 
- **Rank system**: `entity.getData(CapX.ATYPE.get())` replaces `entity.getCapability(CapX.CAP)`

### Remaining For NeoForge Data Component Patterns
- `ItemStack.getTag()` → `ItemStack.get(DataComponents.CUSTOM_DATA)` or `ItemStack.getComponents()`
- `ItemStack.setTag(CompoundTag)` → `ItemStack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag))`
- `ItemStack.getOrCreateTag()` → `ItemStack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag()`
- `CompoundTag` persistence → `DataComponentMap` / `CustomData`

### Data Component Key Types in NeoForge 1.21.1
- `DataComponents.CUSTOM_DATA` — generic NBT storage on items
- `DataComponents.ENCHANTMENTS` — enchantment storage
- `DataComponents.ATTRIBUTE_MODIFIERS` — attribute modifiers
- `DataComponents.DAMAGE` — item damage
- `DataComponents.CONTAINER` — inventory contents
- Custom data components via `DeferredRegister<DataComponentType<?>>` (not needed for this mod)

### SlashBlade 2.x BladeState Persistence
SlashBlade 2.x uses `BladeStateAccess` for blade state, which handles its own persistence via data components. The mod only needs to use `BladeStateAccess.of(stack)` to read/write blade state — no custom data component registration needed.

### World Saved Data
This mod has **no world-level saved data** (no `SavedData` or `WorldSavedData` subclasses). DATA-03 is not applicable.
