# Changelog

## 4.1.0 — 2026-12-17

> Note: version 4.0.0 was an unreleased development build and was skipped. This is the first
> public release since 3.0.0.

### Added

- **Hilsa fish** — new aquatic mob spawning in oceans, rivers, and mangrove swamps, with Raw
  Hilsa and Cooked Hilsa (furnace, smoker, and campfire recipes), a Hilsa Spawn Egg, and loot
  drops including a chance to drop Cooked Hilsa when killed by fire or a smelting-enchanted tool
- **Hilsa in fishing loot** — Raw Hilsa can now be caught while fishing
- **Wild Chai Crop** — mature tea bushes now spawn naturally in jungle, sparse jungle, and
  bamboo jungle biomes
- **Proper Milk Tea drinking animation** — first-person tilt (via Farmer's Delight's
  `DrinkableItem`) plus a custom third-person arm pose, since vanilla has no third-person
  drinking pose in 1.21.1
- **JEI info pages** (optional dependency) explaining non-recipe sources: masala trade,
  wild tea, and Hilsa fishing/hunting

### Changed

- **Chai fluid removed** — the placeable "Chai" liquid from 3.0.0 is gone. Tea is now brewed
  as the Milk Tea item in a cooking pot (Milk Bottle + Chai Leaves in a Tea Cup), and drinking
  it returns the Tea Cup
- **Clay Cup smelts into Tea Cup** — shape a Clay Cup with a clay ball, then smelt it
- **Tea crop grows as a shrub** — Chai Seeds can be planted on grass/dirt as well as farmland
  (farmland still grows it fastest)
- **Farmer's Delight requirement relaxed** to version 1.2.9 or newer (its actual mod version)
- **Crop and item textures restyled** — tea stages 2–3 redesigned as identifiable bushes
  (dark outline, pale plucking tips, russet buds, white flowers at maturity), and item
  textures toned down to the vanilla/Farmer's Delight palette

### Fixed

- Cup / Tea Cup / Milk Tea recipes referenced items that didn't exist (`kacchi:cup`,
  `kacchi:chai_cup`), so the whole tea chain was uncraftable since 3.0.0
- Missing "Clay Cup" translation (showed as a raw translation key)
- Chai Crop rendered **black** in-game — modded blocks default to solid rendering; added
  `minecraft:cutout` render type to the crop models
- Milk Tea played the eating animation — now uses the drinking animation in both views

### Removed

- Placeable Chai fluid and the Chai Bucket item

## 3.0.0 — 2026-03-24

- Added the Chai crop, seeds, and leaves, and a placeable Chai fluid (removed again in 4.1.0,
  see above)

## 2.0.0 — 2025-05-24

First Forge 1.20.1 release — see the legacy repository for details:
https://github.com/Hasnat4763/Farmers_Delight_Kacchi
