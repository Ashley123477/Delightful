package net.brnbrd.delightful.common.item.knife;

import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import vectorwing.farmersdelight.common.tag.ModTags;
import java.util.ArrayList;
import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.HolderGetter;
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
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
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

	public DKnifeItem(@Nullable TagKey<Item> tag, ToolMaterial tier, Properties properties) {
		super(knifeProperties(tier, properties));
		this.tag = tag;
		this.modid = Util.EMPTY;
	}

	public DKnifeItem(@Nullable TagKey<Item> tag, ToolMaterial tier, Properties properties, @NotNull Modid... modid) {
		super(knifeProperties(tier, properties));
		this.tag = tag;
		this.modid = modid;
	}

	public DKnifeItem(ToolMaterial tier, Properties properties) {
		super(knifeProperties(tier, properties));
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

	// Same as Farmer's Delight knives
	public static Properties knifeProperties(ToolMaterial material, Properties properties) {
		HolderGetter<Block> blocks = BuiltInRegistries.acquireBootstrapRegistrationLookup(BuiltInRegistries.BLOCK);
		properties
			.durability(material.durability())
			.enchantable(material.enchantmentValue())
			.attributes(KnifeItem.createAttributes(material, 0.5F, -2.0F))
			.component(DataComponents.TOOL, new Tool(
				List.of(
					Tool.Rule.deniesDrops(blocks.getOrThrow(material.incorrectBlocksForDrops())),
					Tool.Rule.minesAndDrops(blocks.getOrThrow(ModTags.Blocks.MINEABLE_WITH_KNIFE), material.speed())
				), 1.0F, 1, false))
			.component(DataComponents.WEAPON, new Weapon(0));
		if (material.repairItems() != DelightfulItemTags.NO_REPAIR) {
			properties.repairable(material.repairItems());
		}
		return properties;
	}

	@Override
	public void appendHoverText(@NotNull ItemStack stack, Item.TooltipContext context, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltip, @NotNull TooltipFlag flag) {
		List<Component> comps = new ArrayList<>();
		if (this.enabledText(comps)) {
			if (!this.getTools().isEmpty()) {
				comps.addAll(this.getTools());
			}
		}
		comps.forEach(tooltip);
		super.appendHoverText(stack, context, display, tooltip, flag);
	}

	public Ingredient getRod() {
		return Util.ingredient(Tags.Items.RODS_WOODEN);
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
