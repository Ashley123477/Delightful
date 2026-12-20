package net.brnbrd.delightful.common.mixin;

import net.brnbrd.delightful.common.DelightfulConfig;
import net.brnbrd.delightful.common.events.PieEvents;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vectorwing.farmersdelight.common.tag.ModTags;

// Whole pies can't be eaten, only placed and sliced
@Mixin(Item.class)
public class PieFoodPropertiesMixin {
	@Inject(method = "use", at = @At("HEAD"), cancellable = true)
	private void stopEatingPie(Level level, Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
		ItemStack stack = player.getItemInHand(hand);
		if (stack.is(ModTags.Items.PIES) && DelightfulConfig.PIE_EDIBLE_MIXIN.get()
			&& (!stack.is(DelightfulItemTags.COMPAT_PIES) || PieEvents.isCompatPie(stack))) {
			cir.setReturnValue(InteractionResult.PASS);
		}
	}
}
