package net.brnbrd.delightful.common.item.knife.compat.unusualend;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.item.DelightfulTiers;
import net.brnbrd.delightful.common.item.knife.DKnifeItem;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.common.util.Lazy;
import org.jetbrains.annotations.Nullable;

public class PearlescentKnifeItem extends DKnifeItem {
	private final Lazy<Multimap<Holder<Attribute>, AttributeModifier>> defaultModifiers;

	public PearlescentKnifeItem(Properties properties) {
		super(DelightfulItemTags.INGOTS_PEARLESCENT, DelightfulTiers.PEARLESCENT.material(), properties, Modid.UE);
		this.defaultModifiers = Lazy.of(() -> {
			ImmutableMultimap.Builder<Holder<Attribute>, AttributeModifier> builder = ImmutableMultimap.builder();
			builder.put(Attributes.BLOCK_INTERACTION_RANGE, new AttributeModifier(Util.delight("block_reach"), 1.5D, AttributeModifier.Operation.ADD_VALUE));
			builder.put(Attributes.ENTITY_INTERACTION_RANGE, new AttributeModifier(Util.delight("entity_reach"), 0.5D, AttributeModifier.Operation.ADD_VALUE));
			return builder.build();
		});
	}

	@Override
	public @Nullable Lazy<Multimap<Holder<Attribute>, AttributeModifier>> getModifiers(EquipmentSlot slot, ItemStack stack) {
		return defaultModifiers;
	}

	@Override
	public @Nullable RecipeType<?> getRecipeType() {
		return RecipeType.SMITHING;
	}
}
