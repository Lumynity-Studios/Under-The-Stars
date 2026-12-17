### Notes
- IF CORE LIBS HAS A UTIL FOR IT, USE IT
- ALWAYS USE MINECRAFT'S CLASSES WHEN AND AS MUCH POSSIBLE SO OPTIMIZATION MODS CAN TAKE THE WHEEL AFTER
- Keep TODO updated

# TODO
- Finish Datagen
  - Biome provider
  - Feature provider
  - Structure provider (redo structures first)
  - Loot table provider
- Replace int timer in mallows on sticks with proper nbt data so it's per-item, not per-item-instance (ItemUtil)
- Add animations and particles to mallows on sticks for cooking (stick arm out and rotate item over campfire, ease adjust by distance from it)
  - Add burn particles to always appear when holding a burnt marshmallow
- Set proper and balanced food values for all the food items
- Add custom sky shader (better stars, constellations, comets/falling stars, slightly rotated sun and moon)
  - Add client config for custom sky shader
- [IMPORTANT] Use BluSpring's DataFixerAPI (when finished) to properly port mod id, item ids, advancement ids, and structure ids from 1.2 to 1.3
- Write changelog

# TODO for artists
- Create missing textures, finish the unfinished and rework existing