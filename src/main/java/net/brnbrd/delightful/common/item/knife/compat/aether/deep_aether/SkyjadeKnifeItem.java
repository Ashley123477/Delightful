package net.brnbrd.delightful.common.item.knife.compat.aether.deep_aether;

import io.github.razordevs.deep_aether.DeepAetherConfig;
import io.github.razordevs.deep_aether.init.DATiers;
import io.github.razordevs.deep_aether.item.gear.skyjade.SkyjadeWeapon;
import net.brnbrd.delightful.common.item.knife.compat.aether.AetherKnifeItem;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.jetbrains.annotations.NotNull;

public class SkyjadeKnifeItem extends AetherKnifeItem implements SkyjadeWeapon {
	public SkyjadeKnifeItem(Properties properties) {
		super(DelightfulItemTags.GEMS_SKYJADE, DATiers.SKYJADE, properties, Modid.DA);
	}

	@Override
	public ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack) {
		var modifiers = super.getDefaultAttributeModifiers(stack);
		if (!this.enabled()) return modifiers;
		var entry = this.increaseDamage(modifiers, stack);
		return modifiers.withModifierAdded(entry.attribute(), entry.modifier(), entry.slot());
	}

	@Override
	public boolean isEnchantable(@NotNull ItemStack itemStack) {
		return this.enabled() && DeepAetherConfig.SERVER.skyjade_enchant.get();
	}

	@Override
	public boolean isBookEnchantable(ItemStack stack, ItemStack book) {
		return this.enabled() && DeepAetherConfig.SERVER.skyjade_enchant.get();
	}
}
