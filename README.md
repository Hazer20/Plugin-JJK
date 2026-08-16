# BreweryFragments

Production-targeted Paper plugin for **Minecraft Java 1.21.11**, **Paper 1.21.11**, **Paper API 1.21.11-R0.1-SNAPSHOT**, and **Java 21**.

## Requirements

- Paper 1.21.11.
- Java 21 runtime.
- BreweryX **3.6.5** is the recommended stable BreweryX release for Paper 1.21.11. It is a release build after the 3.6.3 1.21.11 support release and before the 3.7.0 line that adds Minecraft 26.1 support.
- BreweryRecipes **2.0.0 / master verified 2026-08-16**. Its current build targets Paper API `1.21.11-R0.1-SNAPSHOT`, Java 21, and exposes Kotlin classes used by this plugin (`BreweryRecipes`, `BrewingIntegration`, and `BreweryRecipe`).

## Verified upstream notes

- Paper Maven repository: `https://repo.papermc.io/repository/maven-public/`.
- Paper dependency: `io.papermc.paper:paper-api:1.21.11-R0.1-SNAPSHOT`.
- `plugin.yml` uses `api-version: '1.21'`, matching Paper's 1.21.x plugin descriptor format.
- BreweryX 3.6.5 source sets `version = "3.6.5"`, Java toolchain 21, run-paper `minecraftVersion("1.21.11")`, and publishes game versions through `1.21.11`.
- BreweryX 3.7.0 also lists 1.21.11 but its release notes include Minecraft 26.1 support, so this project pins documentation to 3.6.5 as the safer 1.21.11 production line.
- BreweryRecipes 2.0.0 source uses Paper API `1.21.11-R0.1-SNAPSHOT`, `apiVersion = "1.21"`, and `BreweryRecipe.lootItem(ItemStack)` creates the real completed recipe item by writing `brewery_recipes:recipe` PDC.

## Installation

1. Install Paper 1.21.11 with Java 21.
2. Install BreweryX 3.6.5.
3. Install BreweryRecipes 2.0.0 or the verified compatible 1.21.11 build.
4. Put `BreweryFragments.jar` into `plugins/`.
5. Start the server and review startup logs for BreweryX, BreweryRecipes, and BreweryFragments.

## Fragment mechanics

- Any real Bukkit/Paper `Mob` whose death is credited to a `Player` drops exactly one configured fragment by default.
- Players, armor stands, items, projectiles, display entities, interaction entities, and other technical non-`Mob` entities are not eligible.
- Fragment validation uses only `PersistentDataContainer` key `breweryfragments:item_type` with value `recipe_fragment`; display name, lore, and custom model data are ignored.

## Crafting

```text
F F F
F B F
F F F
```

- `F`: BreweryFragments fragment.
- `B`: configured bottle material, default `GLASS_BOTTLE`.
- Result: a real BreweryRecipes completed recipe item created via `BreweryRecipe.lootItem(new ItemStack(Material.PAPER))`.
- The preview is a harmless placeholder; the random recipe is selected during `CraftItemEvent`, not during preview updates.

## BreweryRecipes integration

BreweryFragments depends on BreweryRecipes because the core feature is creating a completed recipe that BreweryRecipes can redeem. The integration uses BreweryRecipes classes directly, not reflection:

- Recipe registry: `BreweryRecipes.Companion.getBrewingIntegration().allRecipes()`.
- Recipe lookup: `getRecipe(id)`.
- Discovery state: `BreweryRecipes.Companion.getRecipeViewManager().contains(playerUuid, recipeId)`.
- Physical completed recipe: `BreweryRecipe.lootItem(ItemStack)`.

Reflection used: **NO**.

## Config

See `src/main/resources/config.yml` for all defaults. Important sections:

- `fragment`: item material/name/lore/required count.
- `drops`: enable flag, player-kill requirement, amount.
- `crafting`: bottle material.
- `recipes.prefer-undiscovered-recipes`: when true, random selection prefers recipes not yet in the BreweryRecipes recipe-view cache for that player, then falls back to duplicates.
- `recipes.blacklist` and `recipes.whitelist`: recipe ids are matched case-insensitively against the current BreweryX/BreweryRecipes recipe registry.

## Commands

- `/breweryfragments reload` — reload config.
- `/breweryfragments give <player> <amount>` — give fragments.
- `/breweryfragments recipe <player> [recipeId]` — give a BreweryRecipes-compatible completed recipe; random if no id is supplied.
- Alias: `/bfrag`.

## Permissions

- `breweryfragments.admin`
- `breweryfragments.admin.reload`
- `breweryfragments.admin.give`
- `breweryfragments.admin.recipe`

## Troubleshooting

- `Unknown BreweryRecipes recipe`: the recipe was removed or blocked; reload BreweryX/BreweryRecipes and verify whitelist/blacklist.
- Empty recipe pool: remove restrictive whitelist/blacklist entries or ensure BreweryX custom recipes loaded successfully.
- Fake paper accepted: it should not be; only items with `breweryfragments:item_type=recipe_fragment` are accepted.
- Build dependency failures locally: run GitHub Actions or use a network that can access PaperMC/BreweryTeam/Modrinth Maven repositories.

## Build from source

If Gradle is installed locally, build with:

```bash
gradle clean build
```

The text wrapper scripts (`gradlew`, `gradlew.bat`) and `gradle-wrapper.properties` are kept for developer convenience, but `gradle/wrapper/gradle-wrapper.jar` is intentionally not stored in this repository because Codex Web patches cannot include binary files. GitHub Actions therefore uses `gradle/actions/setup-gradle@v4` to install Gradle `8.14.4` and runs `gradle clean build --no-daemon` directly.

CI builds on push and pull requests with Java 21 and uploads the built JAR artifact.
