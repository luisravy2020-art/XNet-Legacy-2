# XNet Legacy — engineering status

## Target and toolchain
- Minecraft Java Edition 1.7.10.
- Forge 10.13.4.1614.
- Java source/target compatibility 1.7; build runtime Java 8.
- Legacy ForgeGradle 1.2.11 / Gradle 4.4.1.
- Mod ID: `xnetlegacy`; mod version: `4.0.1-1.7.10`.

## Implemented
- Forge mod entry point and registration of cable, connector and controller blocks.
- Blocks are registered through `GameRegistry.registerBlock`; Forge 1.7.10 creates the corresponding ItemBlock entries for Creative inventory use.
- Four cable metadata variants. Cable blocks do not require TileEntities.
- Legacy cube block rendering and generated PNG block textures for controller, connector and four cable variants.
- Controller TileEntity with eight channel configuration slots and NBT read/write persistence.
- Controller GUI opened from the controller block, registered through Forge's `IGuiHandler`.
- Slotless server Container receives GUI actions through the vanilla window-click packet path.
- GUI actions: select next channel, cycle channel type, toggle channel enabled state, increase/decrease rate and reset rate to 64.
- Controller TileEntity description packet sends NBT state to the client after server-side GUI changes.
- Connector TileEntity with persisted facing, enabled state, priority, transfer limit and extract/insert/both mode.
- On-demand breadth-first traversal of cable blocks from a controller.
- Item transfer between adjacent inventories, with a shared network-wide maximum of 64 moved items per controller processing cycle across all enabled item channels.
- Item transfer checks inventory identity, stack item/NBT equality, slot validity, inventory stack limits, sided slot exposure, `canExtractItem` and `canInsertItem`.
- Ordinary non-sided `IInventory` implementations remain supported by enumerating their normal slots.
- Basic Forge `IFluidHandler` transfer with simulated fill/drain and remainder rollback.
- Optional reflective CoFH RF bridge using simulated extraction and insertion.
- Seven logic-color flags and a rudimentary adjacent-redstone sensor.
- Sneak-right-click a connector to cycle its mode; ordinary right-click cycles its facing.

## Known implementation limits
- The controller GUI currently cycles four channel operation types (items, fluids, energy and logic). The REDSTONE constant exists but is not included in the GUI's type cycle.
- GUI channel selection is sequential; there is no direct eight-button channel selector.
- The generated PNGs are placeholder procedural textures, not original XNet artwork. Cable rendering is a simple legacy block rendering implementation, not the upstream cable geometry.
- Controller GUI synchronization uses TileEntity description NBT packets; multiplayer behavior has not been runtime-tested.
- Round Robin is persisted but a fair rotating destination scheduler is not implemented.
- Priority sorting is basic and does not reproduce upstream arbitration rules.
- Full item/fluid filters, per-channel extraction/insertion rules, connector upgrades, filter editors and copy/paste are not implemented.
- Routers, wireless routers, antennas, remote channels and cross-dimensional routing are not implemented.
- Persistent world-level network IDs, chunk-aware topology cache/invalidation and multi-controller arbitration are not implemented.
- Full logic sensor suite, logic operators, conditions and pulse mode are not implemented.
- RF behavior has not been tested against actual CoFH machines; controller energy accounting is not connected to channel processing.

## Build verification
- GitHub Actions run #44 succeeded for commit `dee102745980349e1d69b5fc08323cf0eec59426`.
- The run completed workspace preparation, Java compilation, generated textures, resource processing, JAR packaging, reobfuscation, assembly, build and artifact upload.
- Uploaded artifact: `XNet-Legacy-1.7.10`.
- The ZIP was downloaded and inspected. It contains `XNet-Legacy-4.0.1-1.7.10.jar`, controller and GUI classes, channel/network classes, `mcmod.info` and six PNG block textures.
- A follow-up change to sided-inventory slot handling is in progress; its build result must be recorded separately after GitHub Actions completes.

## Runtime validation status
No Minecraft runtime test has been performed by the development process. Block rendering, Creative inventory visibility, GUI interaction, NBT persistence after world reload, item movement, sided-inventory behavior, transfer limits, multiplayer synchronization, chunk unload/reload and item conservation still require in-game testing.

## Upstream reference
Reference: McJtyMods/XNet branch 1.20, release metadata 1.20-6.1.10. Modern upstream source is not binary-compatible with Forge 1.7.10.
