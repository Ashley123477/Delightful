package net.brnbrd.delightful.common.item.knife;

import java.util.Collections;
import java.util.List;
import java.util.Locale;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.brnbrd.delightful.Delightful;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.item.IConfigured;
import net.brnbrd.delightful.compat.Modid;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.util.Lazy;
import org.apache.commons.lang3.text.WordUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.item.KnifeItem;

public class DKnifeItem extends KnifeItem implements IConfigured {
	@Nullable private final TagKey<Item> tag;
	@NotNull private final Modid[] modid;

	public DKnifeItem(@Nullable TagKey<Item> tag, Tier tier, Properties properties) {
		super(tier, properties.attributes(DiggerItem.createAttributes(tier, 0.5F, -2F)));
		this.tag = tag;
		this.modid = Util.EMPTY;
	}

	public DKnifeItem(@Nullable TagKey<Item> tag, Tier tier, Properties properties, @NotNull Modid... modid) {
		super(tier, properties.attributes(DiggerItem.createAttributes(tier, 0.5F, -2F)));
		this.tag = tag;
		this.modid = modid;
	}

	public DKnifeItem(Tier tier, Properties properties) {
		super(tier, properties.attributes(DiggerItem.createAttributes(tier, 0.5F, -2F)));
		this.tag = null;
		this.modid = Util.EMPTY;
	}

	@Override
	public @Nullable TagKey<Item> getDependencyTag() {
		return this.tag;
	}

	@Override
	public Modid[] getModid() {
		return this.modid;
	}

	public List<Component> getTools() {
		return Collections.emptyList();
	}

	@Override
	public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext level, @NotNull List<Component> comps, @NotNull TooltipFlag pIsAdvanced) {
		if (this.enabledText(comps)) {
			if (!this.getTools().isEmpty()) {
				comps.addAll(this.getTools());
			}
		}
		super.appendHoverText(stack, level, comps, pIsAdvanced);
	}

	@Override
	public boolean isValidRepairItem(@NotNull ItemStack pToRepair, @NotNull ItemStack pRepair) {
		return this.enabled() && super.isValidRepairItem(pToRepair, pRepair);
	}

	public Ingredient getRod() {
		return Ingredient.of(Tags.Items.RODS_WOODEN);
	}

	public @NotNull ItemStack getCreativeItem(HolderLookup.Provider lookup) {
		return new ItemStack(this);
	}

	public @Nullable RecipeType<?> getRecipeType() {
		return RecipeType.CRAFTING;
	}

	@Nullable
	public Lazy<Multimap<Holder<Attribute>, AttributeModifier>> getModifiers(EquipmentSlot slot, ItemStack stack) {
		return null;
	}

	public Multimap<Holder<Attribute>, AttributeModifier> getAttributeModifiers(EquipmentSlot slot, ItemStack stack) {
		Multimap<Holder<Attribute>, AttributeModifier> mods = getDefaultAttributeModifiers(slot);
		Lazy<Multimap<Holder<Attribute>, AttributeModifier>> additional = this.getModifiers(slot, stack);
		if (this.enabled() && slot == EquipmentSlot.MAINHAND && additional != null) {
			ImmutableMultimap.Builder<Holder<Attribute>, AttributeModifier> builder = ImmutableMultimap.builder();
			if (!mods.isEmpty()) {
				builder.putAll(mods);
			}
			builder.putAll(additional.get());
			return builder.build();
		}
		return mods;
	}

	public Multimap<Holder<Attribute>, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
		var builder = ImmutableMultimap.<Holder<Attribute>, AttributeModifier>builder();
		getBaseAttributeModifiers().forEach(slot, builder::put);
		return builder.build();
	}

	public ItemAttributeModifiers getBaseAttributeModifiers() {
		return components().getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
	}

	@Override
	public ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack) {
		var builder = ItemAttributeModifiers.builder();
		getAttributeModifiers(EquipmentSlot.MAINHAND, stack).forEach((attribute, modifier) ->
			builder.add(attribute, modifier, EquipmentSlotGroup.MAINHAND));
		return builder.build();
	}

	public String getTranslation() {
		return WordUtils.capitalizeFully(
			this.getDescriptionId()
				.toLowerCase(Locale.ROOT)
				.replace("item." + Delightful.MODID.toLowerCase(Locale.ROOT) + ".", Util.EMPTY_STR)
				.replace("_", " ")
		);
	}
}
