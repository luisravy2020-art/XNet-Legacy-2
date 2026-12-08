# XNet Legacy — engineering status

## Target
Minecraft 1.7.10, Forge 10.13.4.1614. Source/target compatibility is set to Java 7; the legacy ForgeGradle toolchain requires Java 8.

## Implemented source milestone
- Forge mod entry point and block/TileEntity registrations.
- Four metadata cable variants, with no TileEntity per cable.
- Controller TileEntity with NBT persistence and eight channel configuration slots.
- Connector TileEntity with persisted facing, enable state, priority, transfer limit and extract/insert mode.
- On-demand breadth-first traversal of cable blocks from a controller.
- Basic vanilla IInventory and ISidedInventory item movement.
- Basic Forge IFluidHandler movement with simulated fill/drain and remainder rollback.
- Optional reflective CoFH RF bridge using simulated extraction and insertion.
- Seven logic-color flags and a rudimentary adjacent-redstone sensor.
- Sneak-right-click a connector to cycle its mode; ordinary right-click cycles its facing.

## Not implemented or not validated
- Authentic XNet cable geometry, connector models, original textures, facades, particles and sounds.
- Controller/connector GUIs, containers, packet synchronization, filter editors and copy/paste.
- Full item/fluid filters, per-channel extraction/insertion rules and advanced connector upgrades.
- Round Robin is only a persisted setting; the fair rotating destination scheduler is not implemented.
- Priority sorting is basic and does not reproduce the original arbitration rules.
- Routers, wireless routers, antennas, remote channels and cross-dimensional routing.
- Persistent world-level network IDs, chunk-aware topology cache/invalidation and multi-controller arbitration.
- Full logic sensor suite, logic operators, conditions, pulse mode and server/client synchronization.
- RF behavior has not been tested against actual CoFH machines; controller energy accounting is not connected to channel processing.
- Multiplayer, restart, chunk-unload, partial-transfer and item/fluid/energy conservation tests.

## Build and test status
Legacy ForgeGradle build files and a GitHub Actions build workflow are committed. The GitHub Actions query has not returned a run for the latest commits, so compilation remains unverified. No Minecraft runtime test has been executed. No installable JAR has been produced.

This is an early engineering milestone, not a feature-complete or release-ready XNet backport.

## Upstream
Reference: McJtyMods/XNet branch 1.20, release metadata 1.20-6.1.10. Modern upstream source is not binary-compatible with Forge 1.7.10.
