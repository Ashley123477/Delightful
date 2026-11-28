package net.brnbrd.delightful;

import java.util.List;
import java.util.function.Consumer;
import net.brnbrd.delightful.common.block.DelightfulBlocks;
import net.brnbrd.delightful.common.block.SlicedMiniMelonBlock;
import net.brnbrd.delightful.common.DelightfulConfig;
import net.brnbrd.delightful.common.item.DelightfulItems;
import net.brnbrd.delightful.common.item.knife.Knives;
import net.minecraft.advancements.critereon.BlockPredicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AdventureModePredicate;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.neoforge.common.CommonHooks;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.entity.player.UseItemOnBlockEvent;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(Delightful.MODID)
@PrefixGameTestTemplate(false)
public class GameplayRegressionTests {
    @GameTest(template = "empty")
    public static void cantaloupeBottleInteraction(GameTestHelper helper) {
        boolean juicing = DelightfulConfig.MELON_JUICING.get();
        try {
            DelightfulConfig.MELON_JUICING.set(true);
            var cantaloupe = (SlicedMiniMelonBlock) DelightfulBlocks.SLICED_CANTALOUPE.get();
            helper.assertTrue(cantaloupe.getJuiceItem().isEmpty(), "Cantaloupe unexpectedly supplies juice");
            BlockPos pos = new BlockPos(2, 2, 2);
            Player player = helper.makeMockPlayer(GameType.SURVIVAL);
            player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.GLASS_BOTTLE, 2));
            helper.setBlock(pos, cantaloupe);
            var before = helper.getBlockState(pos);
            helper.useBlock(pos, player);
            helper.assertTrue(helper.getBlockState(pos).equals(before), "Bottle changed cantaloupe at full hunger");
            player.getFoodData().setFoodLevel(10);
            helper.useBlock(pos, player);
            helper.assertTrue(helper.getBlockState(pos).getValue(SlicedMiniMelonBlock.BITES) == 2,
                "Cantaloupe lost normal eating interaction");
            helper.assertTrue(player.getItemInHand(InteractionHand.MAIN_HAND).getCount() == 2, "Cantaloupe consumed a bottle");
        } finally {
            DelightfulConfig.MELON_JUICING.set(juicing);
        }
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void miniMelonBottling(GameTestHelper helper) {
        boolean juicing = DelightfulConfig.MELON_JUICING.get();
        try {
            DelightfulConfig.MELON_JUICING.set(true);
            var melon = (SlicedMiniMelonBlock) DelightfulBlocks.SLICED_MINI_MELON.get();
            var juice = melon.getJuiceItem().getItem();
            BlockPos pos = new BlockPos(2, 2, 2);
            Player player = helper.makeMockPlayer(GameType.SURVIVAL);
            ItemStack bottles = new ItemStack(Items.GLASS_BOTTLE, 2);
            player.setItemInHand(InteractionHand.MAIN_HAND, bottles);
            helper.setBlock(pos, melon);
            helper.useBlock(pos, player);
            helper.assertTrue(helper.getBlockState(pos).isAir(), "Fresh mini melon was not juiced");
            helper.assertTrue(bottles.getCount() == 1 && player.getInventory().countItem(juice) == 1,
                "Bottling should consume one bottle and give one juice");
            for (int bites = 2; bites <= SlicedMiniMelonBlock.MAX_BITES; bites++) {
                helper.setBlock(pos, melon.defaultBlockState().setValue(SlicedMiniMelonBlock.BITES, bites));
                var before = helper.getBlockState(pos);
                helper.useBlock(pos, player);
                helper.assertTrue(helper.getBlockState(pos).equals(before) && bottles.getCount() == 1
                    && player.getInventory().countItem(juice) == 1, "Partly eaten melon yielded juice");
            }
            helper.setBlock(pos, melon);
            DelightfulConfig.MELON_JUICING.set(false);
            helper.useBlock(pos, player);
            helper.assertTrue(helper.getBlockState(pos).equals(melon.defaultBlockState()) && bottles.getCount() == 1
                && player.getInventory().countItem(juice) == 1, "Disabled juicing still yielded juice");
        } finally {
            DelightfulConfig.MELON_JUICING.set(juicing);
        }
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void iceCreamConsumption(GameTestHelper helper) {
        for (var item : List.of(DelightfulItems.MATCHA_ICE_CREAM.get(), DelightfulItems.SALMONBERRY_ICE_CREAM.get(),
                DelightfulItems.SOURCE_BERRY_ICE_CREAM.get())) {
            for (GameType mode : List.of(GameType.SURVIVAL, GameType.CREATIVE)) {
                Player player = helper.makeMockPlayer(mode);
                mode.updatePlayerAbilities(player.getAbilities());
                player.getFoodData().setFoodLevel(10);
                player.getFoodData().setSaturation(0);
                ItemStack stack = new ItemStack(item);
                var food = stack.getFoodProperties(player);
                ItemStack result = stack.finishUsingItem(helper.getLevel(), player);
                helper.assertTrue(player.getFoodData().getFoodLevel() == 10 + food.nutrition(), "Ice cream lost nutrition: " + item);
                helper.assertTrue(player.getFoodData().getSaturationLevel() > 0, "Ice cream lost saturation");
                helper.assertTrue(player.getTicksFrozen() == 200, "Ice cream lost freezing");
                for (var effect : food.effects()) {
                    if (effect.probability() == 1) helper.assertTrue(player.hasEffect(effect.effect().getEffect()), "Ice cream lost food effect");
                }
                helper.assertTrue(mode == GameType.CREATIVE ? result.is(item) && result.getCount() == 1
                    : result.is(Items.BOWL) && result.getCount() == 1 && stack.isEmpty(), "Incorrect ice cream remainder");
                helper.assertTrue(player.getInventory().countItem(Items.BOWL) == 0, "Ice cream gave an extra bowl");
            }
        }
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void slicingPermissions(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 2, 2);
        for (GameType mode : List.of(GameType.SURVIVAL, GameType.CREATIVE, GameType.ADVENTURE, GameType.SPECTATOR)) {
            helper.setBlock(pos, Blocks.MELON);
            Player player = helper.makeMockPlayer(mode);
            mode.updatePlayerAbilities(player.getAbilities());
            ItemStack knife = new ItemStack(Knives.BONE.get());
            player.setItemInHand(InteractionHand.MAIN_HAND, knife);
            helper.useBlock(pos, player);
            boolean allowed = mode == GameType.SURVIVAL || mode == GameType.CREATIVE;
            helper.assertTrue(helper.getBlockState(pos).is(allowed ? DelightfulBlocks.SLICED_MELON.get() : Blocks.MELON),
                "Slicing permission failure: " + mode);
            if (!allowed) helper.assertTrue(knife.getDamageValue() == 0, "Denied slicing damaged knife");
        }
        helper.setBlock(pos, Blocks.MELON);
        Player adventure = helper.makeMockPlayer(GameType.ADVENTURE);
        GameType.ADVENTURE.updatePlayerAbilities(adventure.getAbilities());
        ItemStack allowedKnife = new ItemStack(Knives.BONE.get());
        allowedKnife.set(DataComponents.CAN_BREAK, new AdventureModePredicate(List.of(BlockPredicate.Builder.block().of(Blocks.MELON).build()), true));
        adventure.setItemInHand(InteractionHand.MAIN_HAND, allowedKnife);
        helper.useBlock(pos, adventure);
        helper.assertTrue(helper.getBlockState(pos).is(DelightfulBlocks.SLICED_MELON.get()), "Adventure CanBreak permission ignored");
        allowedKnife.remove(DataComponents.CAN_BREAK);
        for (var block : List.of(DelightfulBlocks.SLICED_MELON.get(), DelightfulBlocks.SLICED_PUMPKIN.get(),
                DelightfulBlocks.SLICED_MINI_MELON.get(), DelightfulBlocks.SLICED_CANTALOUPE.get(),
                DelightfulBlocks.MINI_MELON.get(), DelightfulBlocks.CANTALOUPE.get())) {
            helper.setBlock(pos, block);
            var before = helper.getBlockState(pos);
            int damage = allowedKnife.getDamageValue();
            helper.useBlock(pos, adventure);
            helper.assertTrue(helper.getBlockState(pos).equals(before) && allowedKnife.getDamageValue() == damage,
                "Adventure player sliced existing block: " + block);
        }
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void slicingProtection(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 2, 2);
        BlockPos absolute = helper.absolutePos(pos);
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        GameType.SURVIVAL.updatePlayerAbilities(player.getAbilities());
        ItemStack knife = new ItemStack(Knives.BONE.get());
        player.setItemInHand(InteractionHand.MAIN_HAND, knife);
        helper.setBlock(pos, Blocks.MELON);
        Consumer<PlayerInteractEvent.RightClickBlock> denyClick = event -> {
            if (event.getEntity() == player) event.setCanceled(true);
        };
        Consumer<UseItemOnBlockEvent> denyUse = event -> {
            if (event.getPlayer() == player) event.cancelWithResult(ItemInteractionResult.FAIL);
        };
        NeoForge.EVENT_BUS.addListener(EventPriority.NORMAL, denyClick);
        NeoForge.EVENT_BUS.addListener(EventPriority.NORMAL, denyUse);
        try {
            var hit = new BlockHitResult(Vec3.atCenterOf(absolute), Direction.UP, absolute, false);
            var click = CommonHooks.onRightClickBlock(player, InteractionHand.MAIN_HAND, absolute, hit);
            helper.assertTrue(click.isCanceled() && helper.getBlockState(pos).is(Blocks.MELON), "Cancelled right click changed block");
            helper.useBlock(pos, player);
            helper.assertTrue(helper.getBlockState(pos).is(Blocks.MELON) && knife.getDamageValue() == 0, "Cancelled block use sliced melon");
            helper.assertItemEntityNotPresent(Items.MELON_SLICE);
        } finally {
            NeoForge.EVENT_BUS.unregister(denyClick);
            NeoForge.EVENT_BUS.unregister(denyUse);
        }
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void fireKnifeMeleeOnly(GameTestHelper helper) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Knives.FIERY.get()));
        var target = helper.spawn(EntityType.PIG, new BlockPos(2, 2, 2));
        var arrow = EntityType.ARROW.create(helper.getLevel());
        target.hurt(helper.getLevel().damageSources().arrow(arrow, player), 1);
        helper.assertTrue(!target.isOnFire(), "Projectile hit triggered fire knife");
        target.invulnerableTime = 0;
        target.hurt(helper.getLevel().damageSources().thorns(player), 1);
        helper.assertTrue(!target.isOnFire(), "Thorns triggered fire knife");
        Consumer<LivingIncomingDamageEvent> denyDamage = event -> {
            if (event.getEntity() == target) event.setCanceled(true);
        };
        NeoForge.EVENT_BUS.addListener(denyDamage);
        try {
            target.invulnerableTime = 0;
            target.hurt(helper.getLevel().damageSources().playerAttack(player), 1);
            helper.assertTrue(!target.isOnFire(), "Cancelled damage triggered fire knife");
        } finally {
            NeoForge.EVENT_BUS.unregister(denyDamage);
        }
        target.invulnerableTime = 0;
        target.hurt(helper.getLevel().damageSources().playerAttack(player), 1);
        helper.assertTrue(target.isOnFire() && target.getRemainingFireTicks() == 300, "Melee knife hit lost fire effect");
        target.clearFire();
        target.invulnerableTime = 0;
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Knives.BONE.get()));
        target.hurt(helper.getLevel().damageSources().playerAttack(player), 1);
        helper.assertTrue(!target.isOnFire(), "Ordinary knife ignited target");
        helper.succeed();
    }
}
