# Remiges

Handcrafted feather wings for Minecraft 1.21.1, on Fabric and NeoForge.

Remiges (singular *remex*) are the primary and secondary flight feathers that make up a bird's wing surface — the layer that actually produces thrust. The mod follows that idea: wings are not a stat stick, they are a piece of equipment you put together by hand and then operate in the air.

- **Feather Loom** — a single block, hands-on steps, no 3x3 grid and no GUI dials. Place material, hold right-click with a tool, get feedback and a result. Modeled after the tactile loop of Farmer's Delight.
- **Crafting Table** — one-to-one recipes for looks only (dye / accent feather). No stats.
- **Flight layer** — a single 0..1 *feather-layer state* drives lift, drag, wing spread, fluff density and flap pitch. Holding flap pushes it up, folding pushes it down, releasing eases it back to neutral. Hover is native, not an unlock. No HUD, no stamina ring, no maintenance tax.
- **Treatments** — honeycomb (waterproofing), ender pearl (short blink), phantom membrane (repair). Applied at the loom, override each other, never stack.

## Structure

```
common/    shared logic + shared assets (assets/remiges, data/remiges)
fabric/    Fabric entrypoints + fabric.mod.json
neoforge/  NeoForge entrypoints + META-INF/neoforge.mods.toml
```

Keep `common/` free of loader APIs. Put loader-specific registration, events and slot integration in the platform modules.

## Build

Requires JDK 21.

```
./gradlew build
./gradlew :fabric:runClient
./gradlew :neoforge:runClient
./gradlew :neoforge:runServer
```

Jars land in `fabric/build/libs/` and `neoforge/build/libs/`.

## Status

Template scaffold only. Registration, the loom block entity, the feather-layer state and flight injection are not implemented yet.

### TODO (maintainer)

- [ ] Add repository URL to `fabric.mod.json` `contact` and to the mod pages
- [ ] Restore `icon` in `fabric.mod.json` once `assets/remiges/icon.png` exists
- [ ] Enable `[[mixins]]` / `remiges.mixins.json` entries only when a mixin is actually added

## License

MIT — see [LICENSE](LICENSE).
