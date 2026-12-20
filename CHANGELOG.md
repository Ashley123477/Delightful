# Changelog

## 26.1.2-3.8.8 (2026-12-20)
- Ported to Minecraft 26.1.2 and NeoForge 26.1.2.130. Requires Java 25 and Farmer's Delight 26.1.2-1.3.4.
- Same content as 1.21.1-3.8.8. All item, block and recipe ids are unchanged.
- Food effects now use the consumable component, so they show and apply the same way as vanilla foods.
- Wandering trader trades are now a data pack (`data/delightful/villager_trade`) and can be changed or removed with data packs.
- Recipes, tags, loot tables, models and item definitions were converted to the 26.1 formats. Optional recipe conditions now use `neoforge:registered` in place of `neoforge:item_exists`.
- Integrations that are off until their mods have a 26.1.2 release: Botania (Vazkii's original; Botania Revived works), Deep Aether knives, Brewin' and Chewin' drinks and fluids, and Neapolitan milkshake cauldrons. Their items stay registered and recipes and tags stay in place, so nothing is lost from worlds.
- Works with JEI, Jade, AppleSkin, The Undergarden, Every Compat and Botania Revived on 26.1.2.
- Fixed the marshmallow stick cooking recipes not accepting slime balls (they named a tag that does not exist).
- Wild salmonberries and mini melons generate on grass, podzol, mud and moss again. In 26.1 the dirt tag no longer includes those blocks.

## 1.21.1-3.8.8 (2026-12-02)
- Fixed the Rose Gold Knife being impossible to craft with Additional Additions on 1.21.1, which no longer has Rose Gold Alloy or the Rose Gold Upgrade template. It is now crafted from an iron knife and a rose gold ingot, the same way Additional Additions makes its other rose gold tools.

## 1.21.1-3.8.7 (2026-11-23)
- Fixed a crash on startup when Botania Revived is installed. The Manasteel, Elementium and Terra knives now work with both Botania and Botania Revived.
- Fixed Ironwood and Steeleaf knives being crafted without their Backstabbing and Smite II enchantments.
- Fixed the Fermented Ender Nectar tooltip showing a raw translation key.
- Mini melons now grow into melons on dirt.
- Bone meal now spreads wild salmonberries instead of picking them.
- Fixed the Forgotten knife’s bonuses against Undergarden mobs and blocks not applying.
- Fixed the Pearlescent knife requiring Deeper Darker instead of Unusual End.
- Onyx knives can now be repaired with onyx.
- Roe Roll is now hidden when it can’t be crafted.
- Rose Rock Candy can now be fed to your own pets.
- Food effects, furnace fuel and melon juice bottling now run on the server only, and no longer use up items in creative mode.
- Added the missing Sturgeon Roe item name.
- Removed duplicate venison cutting recipes, and stopped two optional recipes from logging errors.

## 1.21.1-3.8.6 (2026-10-26)
- Fixed Hearth and Harvest grapes producing cooking oil instead of juice. Grapes remain plantable, and genuine seeds still produce oil.
- Fixed whole plantable crops, including carrots and potatoes, incorrectly entering the food seed tag.
- Restored cabbage and cabbage leaves in Farmer’s Delight hamburger and mutton wrap recipes, including bun and tortilla variants.
- Kept the original bread recipes available when optional buns or tortillas are installed.
- Restored steak and bottled milk compatibility in stuffed potatoes while retaining patty alternatives.
- Restored the original cocoa-based chocolate pie recipe alongside optional chocolate-bar recipes, and corrected their recipe-unlock conditions.
- Kept the original ice-based melon popsicle recipe available when ice-cube alternatives are installed.
- Clarified JEI’s cantaloupe planting instructions: seeds require sand directly beside water, with the water touching the sand at the same height. Updated the corresponding language entries.
- Added automated recipe, ingredient-tag, cooking-pot and stomping-basin regression tests.

## 1.21.1-3.8.5 (2026-10-10)
- Fix Atmospheric currants not being accepted by the currant muffin recipe.
- Expand compatibility bridges to all 53 referenced fruit subgroups, accepting both `c:foods/<fruit>` and `c:foods/fruit/<fruit>` tags, plus Croptopia’s `c:fruits/<fruit>` tags.
- Update to NeoForge 21.1.257.
- Add regression checks for fruit tag coverage and Atmospheric’s currant muffin ingredients.

## 1.21.1-3.8.4 (2026-10-09)
- Fixed missing dough, wheat, rice, berry, bacon, cooked egg, pasta, onion, and tomato tags across integration recipes.
- Updated nut and corn dough tags while preserving wheat-only recipe restrictions.
- Improved fruit compatibility with Neapolitan, Croptopia, and Upgrade Aquatic.
- Fixed Brewin’ and Chewin’ pizza topping tags, venison tag references, and calamari compatibility.
- Fixed Cook’s Collection’s pizza recipe referencing a nonexistent dough item.
- Added runtime ingredient compatibility checks.

## 1.21.1-3.8.3 (2026-10-05)
- Fix Quark recipe conditions preventing world loading by replacing `quark:flag` with `zeta:flag`. Preserve flag behavior and optional-mod guards.
- Reject invalid nested conditions with useful recipe errors instead of aborting world loading or enabling recipes accidentally.
- Fix Supplementaries pancake recipe conditions.
- Update to NeoForge 21.1.255 and add regression tests.

## 1.21.1-3.8.2 (2026-10-03)
Initial unofficial port of Delightful to Minecraft 1.21.1 using NeoForge.
- Ported Delightful from Minecraft 1.20.1 to 1.21.1.
- Migrated the project to NeoForge.
- Updated code and registrations for 1.21.1 APIs.
- Updated compatibility with Farmer’s Delight on 1.21.1.
- Updated recipes, tags, loot tables and datapack content where required.
- Updated item, block and entity registrations where necessary.
- Updated rendering and client-side code for current APIs.
- Updated data generation for 1.21.1.
- Preserved the original mod’s content, balance and behaviour wherever possible.
- Preserved existing Delightful IDs and namespaces where practical for compatibility.
- Fixed issues encountered during the porting process.

This is an unofficial community-maintained port of Delightful. The original mod was created by brnbrd and is distributed under the MIT License. Please report issues with the 1.21.1 port on this project’s issue tracker rather than the original Delightful project.
