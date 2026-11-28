package net.brnbrd.delightful;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.AccessibilityOnboardingScreen;
import net.minecraft.client.gui.screens.TitleScreen;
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

@EventBusSubscriber(modid = Delightful.MODID, value = Dist.CLIENT)
public class ConditionClientSmoke {
    private static boolean started;
    private static int worldTicks;
    private static long deadline;

    @SubscribeEvent
    public static void tick(ClientTickEvent.Post event) {
        if (!Boolean.getBoolean("delightful.conditionClient")) return;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.getOverlay() == null && minecraft.screen instanceof AccessibilityOnboardingScreen) minecraft.setScreen(new TitleScreen());
        if (!started && minecraft.getOverlay() == null && minecraft.screen instanceof TitleScreen) {
            started = true;
            deadline = System.currentTimeMillis() + 180_000;
            String name = "condition-smoke-" + System.currentTimeMillis();
            Delightful.getLogger().info("Creating isolated single-player test world {}", name);
            minecraft.createWorldOpenFlows().createFreshLevel(name,
                new LevelSettings(name, GameType.CREATIVE, false, Difficulty.PEACEFUL, true, new GameRules(), WorldDataConfiguration.DEFAULT),
                new WorldOptions(48640L, false, false), WorldPresets::createNormalWorldDimensions, new TitleScreen());
        }
        if (started && minecraft.level != null && minecraft.player != null && ++worldTicks >= 40) {
            var server = minecraft.getSingleplayerServer();
            if (server == null) throw new AssertionError("Integrated server missing");
            server.execute(() -> {
                var recipes = server.getRecipeManager();
                for (String path : new String[]{"condition_test/valid", "smelting/cactus_steak", "cutting/cantaloupe", "cutting/salmonberry_pie"}) {
                    if (recipes.byKey(Util.delight(path)).isEmpty()) throw new AssertionError("Missing integrated-server recipe " + path);
                }
                for (String path : new String[]{"unsupported", "unsupported_negated", "malformed", "evaluation_error"}) {
                    if (recipes.byKey(Util.delight("condition_test/" + path)).isPresent()) throw new AssertionError("Malformed recipe enabled: " + path);
                }
                Delightful.getLogger().info("Isolated single-player world and recipe loading passed");
                minecraft.execute(minecraft::stop);
            });
            worldTicks = Integer.MIN_VALUE;
            deadline = Long.MAX_VALUE;
        }
        if (started && System.currentTimeMillis() > deadline) throw new AssertionError("Single-player condition smoke timed out; screen=" + minecraft.screen);
    }
}
