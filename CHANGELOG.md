# Changelog

## 1.21.1-3.8.7

- Fix Ironwood and Steeleaf knives being crafted without their enchantments, and the Fermented Ender Nectar tooltip showing a raw key.
- Mini melons now grow into melons on dirt; bone meal spreads wild salmonberries instead of picking them.
- Fix the Forgotten knife's Undergarden bonuses, the Pearlescent knife requiring Deeper Darker instead of Unusual End, Onyx knife repairs, and Roe Roll showing when it can't be crafted.
- Rose Rock Candy can be fed to your own pets. Food effects, furnace fuel and juice bottling now run server-side only and don't use up items in creative mode.
- Add the missing Sturgeon Roe name, remove duplicate venison cutting recipes, and stop two recipe overrides from logging errors.
- Support Botania Revived. It uses the same `botania` mod id as Botania but different class packages, which crashed the game while registering the Botania knives. If neither Botania API is found, the knives are disabled instead of crashing. Add a `-PbotaniaRevivedTest` game-test profile.

## 1.21.1-3.8.6

- Stop importing all villager-plantable crops into the food seed tag. Hearth and Harvest grapes retain their plantability and produce juice instead of qualifying for seed oil.
- Preserve existing genuine seed entries and add seed-tag and Hearth and Harvest basin regression tests.

- Preserve Farmer's Delight's original hamburger, mutton wrap, stuffed potato and chocolate pie ingredients, including cabbage, steak and bottled milk.
- Keep the original bread, ice and cocoa recipes available alongside optional bun, tortilla, ice-cube and chocolate-bar recipes.
- Add dependency-based recipe and tag regression checks, complete cooking-pot tests, and a separate substitution test profile.

- Clarify in JEI that cantaloupe seeds need sand directly beside water, with the water touching the sand at the same height.

## 1.21.1-3.8.5

- Update to NeoForge 21.1.257.
- Fix Atmospheric currants not being accepted by the currant muffin recipe.
- Expand compatibility bridges to all 53 referenced fruit subgroups, accepting both `c:foods/<fruit>` and `c:foods/fruit/<fruit>` tags, plus Croptopia's `c:fruits/<fruit>` tags.
- Add regression checks for fruit tag coverage and Atmospheric's currant muffin ingredients.

## 1.21.1-3.8.4

- Migrate integration recipes to current Farmer's Delight dough, grain, berry, bacon, egg, pasta, onion and tomato tags. Correct venison tag namespaces and Brewin' and Chewin' pizza topping tags.
- Publish nut and corn dough in the current food subgroups, accept modern flour and optional fruit tags, and add runtime ingredient compatibility checks.
- Fix Cook's Collection's pizza recipe referencing a nonexistent Farmer's Delight dough item.

## 1.21.1-3.8.3

- Fix Quark recipe conditions preventing world loading by replacing `quark:flag` with `zeta:flag`. Preserve flag behavior and optional-mod guards.
- Reject invalid nested conditions with useful recipe errors instead of aborting world loading or enabling recipes accidentally.
- Fix Supplementaries pancake recipe conditions.
- Update to NeoForge 21.1.255 and add regression tests.
