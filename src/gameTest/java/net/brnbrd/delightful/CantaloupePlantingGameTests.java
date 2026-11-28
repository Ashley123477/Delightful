package net.brnbrd.delightful;

import net.brnbrd.delightful.common.block.DelightfulBlocks;
import net.brnbrd.delightful.common.item.DelightfulItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(Delightful.MODID)
@PrefixGameTestTemplate(false)
public class CantaloupePlantingGameTests {
    @GameTest(template = "empty")
    public static void seedPlacementRequirements(GameTestHelper helper) {
        String expectedJar = System.getProperty("delightful.expectedReleaseJar");
        if (expectedJar != null) {
            String location = DelightfulBlocks.class.getProtectionDomain().getCodeSource().getLocation().toString();
            helper.assertTrue(location.contains(expectedJar), "Tests loaded development code instead of release JAR: " + location);
            Delightful.getLogger().info("Cantaloupe planting release code source: {}", location);
        }
        checkPlacement(helper, "dry sand", Blocks.SAND.defaultBlockState(), null, Blocks.AIR.defaultBlockState(), false);
        checkPlacement(helper, "dry red sand", Blocks.RED_SAND.defaultBlockState(), null, Blocks.AIR.defaultBlockState(), false);
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            checkPlacement(helper, "sand with water to " + direction, Blocks.SAND.defaultBlockState(),
                new BlockPos(2, 1, 2).relative(direction), Blocks.WATER.defaultBlockState(), true);
        }
        checkPlacement(helper, "red sand with water", Blocks.RED_SAND.defaultBlockState(),
            new BlockPos(3, 1, 2), Blocks.WATER.defaultBlockState(), true);
        checkPlacement(helper, "sand with diagonal water", Blocks.SAND.defaultBlockState(),
            new BlockPos(3, 1, 3), Blocks.WATER.defaultBlockState(), false);
        checkPlacement(helper, "sand with water at crop height", Blocks.SAND.defaultBlockState(),
            new BlockPos(3, 2, 2), Blocks.WATER.defaultBlockState(), false);
        checkPlacement(helper, "sand with frosted ice", Blocks.SAND.defaultBlockState(),
            new BlockPos(3, 1, 2), Blocks.FROSTED_ICE.defaultBlockState(), true);
        checkPlacement(helper, "farmland with water", Blocks.FARMLAND.defaultBlockState(),
            new BlockPos(3, 1, 2), Blocks.WATER.defaultBlockState(), false);
        checkPlacement(helper, "dirt with water", Blocks.DIRT.defaultBlockState(),
            new BlockPos(3, 1, 2), Blocks.WATER.defaultBlockState(), false);
        helper.succeed();
    }

    private static void checkPlacement(GameTestHelper helper, String description, BlockState soil,
            BlockPos neighbor, BlockState neighborState, boolean expected) {
        BlockPos soilPos = new BlockPos(2, 1, 2);
        BlockPos cropPos = soilPos.above();
        // Keep sand supported and isolate each arrangement from earlier cases.
        for (int x = 1; x <= 3; x++) {
            for (int z = 1; z <= 3; z++) {
                helper.setBlock(new BlockPos(x, 0, z), Blocks.STONE);
                helper.setBlock(new BlockPos(x, 1, z), Blocks.AIR);
                helper.setBlock(new BlockPos(x, 2, z), Blocks.AIR);
            }
        }
        helper.setBlock(soilPos, soil);
        if (neighbor != null) helper.setBlock(neighbor, neighborState);
        var level = helper.getLevel();
        var crop = DelightfulBlocks.CANTALOUPE_PLANT.get().defaultBlockState();
        helper.assertTrue(crop.canSurvive(level, helper.absolutePos(cropPos)) == expected,
            description + ": unexpected survival result");

        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        GameType.SURVIVAL.updatePlayerAbilities(player.getAbilities());
        var seeds = new ItemStack(DelightfulItems.CANTALOUPE_SEEDS.get(), 2);
        player.setItemInHand(InteractionHand.MAIN_HAND, seeds);
        BlockPos absoluteSoil = helper.absolutePos(soilPos);
        var hit = new BlockHitResult(Vec3.atCenterOf(absoluteSoil).add(0, 0.5, 0), Direction.UP, absoluteSoil, false);
        var result = seeds.useOn(new UseOnContext(player, InteractionHand.MAIN_HAND, hit));
        helper.assertTrue(result.consumesAction() == expected, description + ": unexpected seed use result " + result);
        helper.assertTrue(helper.getBlockState(cropPos).is(DelightfulBlocks.CANTALOUPE_PLANT.get()) == expected,
            description + ": unexpected placed block");
        helper.assertTrue(seeds.getCount() == (expected ? 1 : 2), description + ": incorrect seed consumption");
        Delightful.getLogger().info("Cantaloupe planting investigation: {} -> {}", description, result);
    }
}
