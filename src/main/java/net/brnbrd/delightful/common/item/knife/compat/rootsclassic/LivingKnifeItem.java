package net.brnbrd.delightful.common.item.knife.compat.rootsclassic;

import org.jetbrains.annotations.Nullable;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.server.level.ServerLevel;
import net.brnbrd.delightful.common.item.DelightfulTiers;
import net.brnbrd.delightful.common.item.knife.DKnifeItem;
import net.brnbrd.delightful.compat.Modid;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class LivingKnifeItem extends DKnifeItem {
	public LivingKnifeItem(Properties properties) {
		super(null, DelightfulTiers.LIVING.material(), properties, Modid.RC);
	}

	@Override
	public void inventoryTick(@NotNull ItemStack stack, @NotNull ServerLevel levelAccessor, @NotNull Entity entity, @Nullable EquipmentSlot slot) {
		if (
			stack.isDamaged() &&
			levelAccessor.getRandom().nextInt(80) == 0
		) {
			stack.setDamageValue(stack.getDamageValue() - 1);
		}
	}
}
