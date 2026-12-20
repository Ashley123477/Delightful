package net.brnbrd.delightful.common.item.food;

import net.brnbrd.delightful.Util;
import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
import java.util.List;

import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.compat.UnusualEndCompat;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class ChorusMuffinItem extends CompatConsumableItem {
	public ChorusMuffinItem(Properties properties) {
		super(properties, true, false, Modid.UE);
	}

	@SuppressWarnings("NoTranslation")
	@Override
	public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltipOut, @NotNull TooltipFlag isAdvanced) {
		List<Component> comps = Util.tooltipList(tooltipOut);
		if (this.enabled()) {
			comps.add(Component.translatable("lore.unusualend.clear_infection").withStyle(ChatFormatting.BLUE));
		}
		super.appendHoverText(stack, level, display, tooltipOut, isAdvanced);
	}

	@Override
	public void affectConsumer(@NotNull ItemStack stack, @NotNull Level level, @NotNull LivingEntity consumer) {
		super.affectConsumer(stack, level, consumer);
		if (this.enabled()) {
			Holder<MobEffect> infection = UnusualEndCompat.getEnderInfection();
			if (consumer.hasEffect(infection)) {
				consumer.removeEffect(infection);
			}
		}
	}
}
