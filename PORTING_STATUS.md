# XNet Legacy — engineering status

Target: Minecraft 1.7.10, Forge 10.13.4.1614. Java 7-compatible source target; legacy ForgeGradle runs on Java 8.

Implemented source milestone: mod entry point; registered cable/controller/connector; cable block without a TileEntity; persisted controller with eight channel slots; connector TileEntity; on-demand BFS cable traversal; basic vanilla sided-inventory movement; basic Forge fluid handler movement; reflective optional RF method bridge; seven logic-color flags with rudimentary redstone sensing.

Not implemented or not validated: authentic XNet cable rendering/resources/facades; GUIs, containers and networking; full filters and extraction/insert configuration; actual Round Robin scheduling; full priority arbitration; routers, wireless routers, antennas and remote/cross-dimensional channels; persistent world network IDs and chunk-aware caching; full logic sensors/operators; RF integration against real CoFH devices; controller power accounting; multiplayer, restart, chunk-unload and duplication/loss tests.

No successful build or Minecraft runtime test has been executed. This is an early implementation milestone, not a complete release.

Upstream reference: McJtyMods/XNet branch 1.20, release 1.20-6.1.10.
