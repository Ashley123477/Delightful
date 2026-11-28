package net.brnbrd.delightful;

import java.util.List;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.runtime.IJeiRuntime;
import net.brnbrd.delightful.common.item.DelightfulItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.AccessibilityOnboardingScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@JeiPlugin
@EventBusSubscriber(modid = Delightful.MODID, value = Dist.CLIENT)
public class LatestBuildJeiSmoke implements IModPlugin {
    private static IJeiRuntime runtime;
    private static boolean started;
    private static boolean shown;
    private static long deadline;

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath("delightful", "latest_build_jei_investigation");
    }

    @Override
    public void onRuntimeAvailable(IJeiRuntime available) {
        runtime = available;
    }

    @SubscribeEvent
    public static void tick(ClientTickEvent.Post event) {
        if (!Boolean.getBoolean("delightful.latestBuildClient")) return;
        var minecraft = Minecraft.getInstance();
        if (minecraft.getOverlay() == null && minecraft.screen instanceof AccessibilityOnboardingScreen) {
            minecraft.setScreen(new TitleScreen());
        }
        if (!started && minecraft.getOverlay() == null && minecraft.screen instanceof TitleScreen) {
            started = true;
            deadline = System.currentTimeMillis() + 180_000;
            String name = "cantaloupe-release-check-" + System.currentTimeMillis();
            minecraft.createWorldOpenFlows().createFreshLevel(name,
                new LevelSettings(name, GameType.CREATIVE, false, Difficulty.PEACEFUL, true,
                    new GameRules(), WorldDataConfiguration.DEFAULT),
                new WorldOptions(48640L, false, false), WorldPresets::createNormalWorldDimensions, new TitleScreen());
        }
        if (!shown && minecraft.level != null && minecraft.player != null && runtime != null && minecraft.getOverlay() == null) {
            String location = DelightfulItems.class.getProtectionDomain().getCodeSource().getLocation().toString();
            if (!location.contains(System.getProperty("delightful.expectedReleaseJar"))) {
                throw new AssertionError("Client loaded development code: " + location);
            }
            var manager = runtime.getRecipeManager();
            var pages = manager.createRecipeLookup(RecipeTypes.INFORMATION).get()
                .filter(recipe -> recipe.getIngredients().stream().anyMatch(ingredient -> ingredient.getItemStack()
                    .map(stack -> stack.is(DelightfulItems.CANTALOUPE_SEEDS.get())).orElse(false)))
                .toList();
            if (pages.isEmpty()) throw new AssertionError("Cantaloupe seed JEI information page is missing");
            for (var page : pages) {
                String text = String.join(" ", page.getDescription().stream().map(line -> line.getString()).toList())
                    .replaceAll("\\s+", " ").trim();
                if (!text.equals("Cantaloupe Seeds will sprout when planted in sand.")) {
                    throw new AssertionError("Unexpected released JEI information: " + text);
                }
                Delightful.getLogger().info("LATEST_BUILD_JEI_INFO text={}", text);
            }
            Delightful.getLogger().info("LATEST_BUILD_JEI_CODE_SOURCE {}", location);
            runtime.getRecipesGui().showRecipes(manager.getRecipeCategory(RecipeTypes.INFORMATION), pages, List.of());
            shown = true;
            deadline = System.currentTimeMillis() + 120_000;
            Delightful.getLogger().info("LATEST_BUILD_JEI_SCREEN_READY");
        }
        if (started && System.currentTimeMillis() > deadline) {
            if (!shown) throw new AssertionError("JEI release check timed out: " + minecraft.screen);
            Delightful.getLogger().info("LATEST_BUILD_JEI_CHECK_PASSED");
            minecraft.stop();
        }
    }
}
