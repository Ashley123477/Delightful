package net.brnbrd.delightful;

import java.util.function.Consumer;
import net.minecraft.world.InteractionResult;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Supplier;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.brnbrd.delightful.common.DelightfulConfig;
import net.brnbrd.delightful.common.item.DelightfulItems;
import net.brnbrd.delightful.common.item.IConfigured;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.compat.Mods;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;


import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.pattern.BlockInWorld;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.FarmersDelight;

public class Util {
	public static final String EMPTY_STR = "";
	public static final Modid[] EMPTY = new Modid[]{};
	public static final String MC = "minecraft";
	public static final String LOADER = "neoforge";
	public static final String COMMON = "c";
	public static final UUID BLOCK_REACH = UUID.fromString("C18598A9-F66A-44E7-9CE1-99B1EE178678");
	public static final UUID ENTITY_REACH = UUID.fromString("61F992E6-276F-4D2B-88A7-823CB64BA459");

	public static List<Component> tooltipList(Consumer<Component> tooltip) {
		return new java.util.AbstractList<>() {
			private int size;

			@Override
			public void add(int index, Component line) {
				tooltip.accept(line);
				this.size++;
			}

			@Override
			public Component get(int index) {
				throw new UnsupportedOperationException();
			}

			@Override
			public int size() {
				return this.size;
			}
		};
	}

	public static Identifier rl(@NotNull String modid, @NotNull String path) {
		return Identifier.fromNamespaceAndPath(modid, path);
	}

	public static Identifier rl(@NotNull Modid modid, @NotNull String path) {
		return rl(modid.get(), path);
	}

	public static Identifier rl(@NotNull String separated) {
		return Identifier.parse(separated);
	}

	public static Identifier rl(ItemLike itemLike) {
		if (itemLike instanceof Item item) {
			Registry<Item> reg = BuiltInRegistries.ITEM;
			if (reg.containsKey(BuiltInRegistries.ITEM.getKey(item))) return reg.getKey(item);
		} else if (itemLike instanceof Block block) {
			Registry<Block> reg = BuiltInRegistries.BLOCK;
			if (reg.containsKey(BuiltInRegistries.BLOCK.getKey(block))) return reg.getKey(block);
		}
		throw new IllegalArgumentException("Unregistered item: " + itemLike);
	}

	public static Identifier rl(ItemStack stack) {
		return rl(stack.getItem());
	}

	public static Identifier delight(String path) {
		return rl(Delightful.MODID, path);
	}

	public static TagKey<Item> it(String id, String path) {
		return ItemTags.create(rl(id, path));
	}

	public static TagKey<EntityType<?>> et(Modid modid, String path) {
		return TagKey.create(Registries.ENTITY_TYPE, rl(modid, path));
	}

	public static TagKey<EntityType<?>> et(String id, String path) {
		return TagKey.create(Registries.ENTITY_TYPE, rl(id, path));
	}

	// Returns true if tag is empty or null
	public static boolean tagEmpty(@Nullable TagKey<Item> tag) {
		if (tag == null) {
			return true;
		}
		return BuiltInRegistries.ITEM.get(tag).map(set -> set.size() == 0).orElse(true);
	}

	// Returns true if tag has an entry or is null
	public static boolean tagPopulated(@Nullable TagKey<Item> tag) {
		if (tag == null) {
			return true;
		}
		return BuiltInRegistries.ITEM.get(tag).map(set -> set.size() > 0).orElse(false);
	}

	public static String tagName(TagKey<?> tagKey) {
		return tagKey.location().toString();
	}

	public static MutableComponent tagComponent(TagKey<?> tagKey) {
		return Component.literal(tagName(tagKey));
	}

	public static ObjectArrayList<ItemStack> with(ObjectArrayList<ItemStack> before, ItemStack addition) {
		before.add(addition);
		return before.clone();
	}

	public static ObjectArrayList<ItemStack> with(ObjectArrayList<ItemStack> before, Item addition, int count) {
		return (count < 1) ? before : with(before, new ItemStack(addition, count));
	}

	public static ObjectArrayList<ItemStack> with(ObjectArrayList<ItemStack> before, Item addition, RandomSource rand, int min, int max) {
		if (max < min) {
			return before;
		}
		return with(before, addition, (max == min) ? min : rand.nextIntBetweenInclusive(min, max));
	}

	public static ObjectArrayList<ItemStack> with(ObjectArrayList<ItemStack> before, Item addition) {
		return with(before, addition, 1);
	}

	public static boolean itemExists(final Identifier location) {
		final String modid = location.getNamespace();
		return (
			(modid.equals(Delightful.MODID) || Mods.stringLoaded(modid)) &&
			BuiltInRegistries.ITEM.containsKey(location)
		);
	}

	public static boolean blockExists(Identifier location) {
		return Mods.stringLoaded(location.getNamespace()) && BuiltInRegistries.BLOCK.containsKey(location);
	}

	@Nullable
	public static Item item(Identifier rl) {
		return BuiltInRegistries.ITEM.getValue(rl);
	}

	@Nullable
	public static Item item(String modid, String path) {
		return item(rl(modid, path));
	}

	@Nullable
	public static Item item(Modid modid, String path) {
		return item(rl(modid, path));
	}

	@NotNull
	public static Item item(Identifier location, @NotNull Item backup) {
		if (itemExists(location)) {
			Item item = item(location);
			if (item != null) {
				return item;
			}
		}
		return backup;
	}

	@NotNull
	public static Item item(Identifier location, @NotNull Supplier<Item> backup) {
		return item(location, backup.get());
	}

	@NotNull
	public static ItemStack itemStack(Identifier location, @NotNull ItemStack backup) {
		if (itemExists(location)) {
			Item returnItem = item(location);
			if (returnItem != null) {
				return new ItemStack(returnItem);
			}
		}
		return backup;
	}

	public static boolean itemStackIs(ItemStack stack, Identifier location) {
		return itemExists(location) && stack.is(item(location));
	}

	@Nullable
	public static Block block(Modid modid, String path) {
		return block(rl(modid, path));
	}

	@Nullable
	public static Block block(String id, String path) {
		return block(rl(id, path));
	}

	@Nullable
	public static Block block(Identifier rl) {
		return BuiltInRegistries.BLOCK.getValue(rl);
	}

	public static boolean effectExists(Identifier effect) {
		return Mods.stringLoaded(effect.getNamespace()) && BuiltInRegistries.MOB_EFFECT.containsKey(effect);
	}

	@Nullable
	private static Holder<MobEffect> getBackup(@Nullable Holder<MobEffect>[] backup) {
		return (
			(backup != null && backup.length > 0) ?
			backup[0] :
			null
		);
	}

	@Nullable
	public static Holder<MobEffect> effect(Identifier effLocation, Holder<MobEffect>... backup) {
		return (
			effectExists(effLocation) ?
			BuiltInRegistries.MOB_EFFECT.get(effLocation).orElse(null) :
			getBackup(backup)
		);
	}

	@Nullable
	public static Holder<MobEffect> effect(String id, String name, Holder<MobEffect>... backup) {
		return effect(Util.rl(id, name), backup);
	}

	@Nullable
	public static Holder<MobEffect> effect(Modid modid, String name, Holder<MobEffect>... backup) {
		return (
			modid.loaded() ?
			effect(Util.rl(modid, name), backup) :
			getBackup(backup)
		);
	}

	// Will not add if effect is null
	public static void addEffect(LivingEntity entity, @Nullable Holder<MobEffect> effect, int duration, int amp) {
		if (effect != null) entity.addEffect(new MobEffectInstance(effect, duration, amp));
	}

	public static void addEffect(LivingEntity entity, String modid, String name, int duration, int amp, Holder<MobEffect>... backup) {
		Holder<MobEffect> me = effect(modid, name, backup);
		if (me != null) addEffect(entity, me, duration, amp);
	}

	public static void addEffects(@NotNull final LivingEntity entity, @NotNull List<MobEffectInstance> effects) {
		for (MobEffectInstance effect : effects) entity.addEffect(new MobEffectInstance(effect));
	}

	// Applies the effects without eating the item
	public static void applyConsumeEffects(@NotNull final Level level, @NotNull final ItemStack stack, @NotNull final LivingEntity entity) {
		Consumable consumable = stack.get(DataComponents.CONSUMABLE);
		if (consumable != null) {
			for (ConsumeEffect effect : consumable.onConsumeEffects()) {
				if (effect instanceof ApplyStatusEffectsConsumeEffect) effect.apply(level, stack, entity);
			}
		}
	}

	public static Ingredient ingredient(TagKey<Item> tag) {
		return Ingredient.of(itemTag(tag));
	}

	// Tags aren't loaded yet during registration
	public static HolderSet<Item> itemTag(TagKey<Item> tag) {
		try {
			return BuiltInRegistries.acquireBootstrapRegistrationLookup(BuiltInRegistries.ITEM).getOrThrow(tag);
		} catch (IllegalStateException frozen) {
			return BuiltInRegistries.ITEM.get(tag).map(set -> (HolderSet<Item>) set)
				.orElseGet(() -> HolderSet.emptyNamed(BuiltInRegistries.ITEM, tag));
		}
	}

	public static ItemStack getStack(@Nullable Supplier<? extends Item> r, int... count) { // Only considers first vararg entry
		if (r == null || r.get() == null) return ItemStack.EMPTY;
		return new ItemStack(Objects.requireNonNull(r.get()), count.length > 0 ? count[0] : 1);
	}

	@Nullable
	public static EntityType<?> entity(Identifier rl) {
		return BuiltInRegistries.ENTITY_TYPE.getValue(rl);
	}

	public static String nameSpace(ItemLike itemLike) {
		return rl(itemLike).getNamespace();
	}

	public static String name(ItemLike itemLike) {
		return rl(itemLike).getPath();
	}

	public static String name(DeferredHolder<?, ?> reg) {
		return reg.getId().getPath();
	}

	public static String nameSpace(ItemStack stack) {
		return nameSpace(stack.getItem());
	}

	public static String name(ItemStack stack) {
		return name(stack.getItem());
	}

	// modid:item
	public static String id(ItemLike item) {
		return rl(item).toString();
	}

	public static Ingredient ing(Supplier<? extends ItemLike> i) {
		return Ingredient.of(i.get());
	}

	public static ItemStack enchant(ItemStack stack, HolderLookup.Provider lookup, ResourceKey<Enchantment> enchantment, int level) {
		return enchant(stack, lookup.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(enchantment), level);
	}

	public static ItemStack enchant(ItemStack stack, Holder<Enchantment> enchantment, int level) {
		ItemStack enchanted = stack.copy();
		enchanted.enchant(enchantment, level);
		return enchanted;
	}

	public static void drop(Level level, ItemStack stack, BlockPos pos, Direction dir) {
		RandomSource random = level.getRandom();
		ItemEntity dropItem = new ItemEntity(
			level,
			pos.getX() + 0.5D + dir.getStepX() * 0.65D,
			pos.getY() + 0.1D,
			pos.getZ() + 0.5D + dir.getStepZ() * 0.65D,
			stack
		);
		dropItem.setDeltaMovement(
			0.05D * dir.getStepX() + random.nextDouble() * 0.02D,
			0.05D,
			0.05D * dir.getStepZ() + random.nextDouble() * 0.02D
		);
		level.addFreshEntity(dropItem);
	}

	public static void dropOrGive(ItemStack stack, Level level, BlockPos pos, Direction direction, Player give) {
		if (stack == null || stack.isEmpty() || stack.getCount() < 1) return;
		if (DelightfulConfig.GIVE_SLICED_DIRECTLY.get()) {
			ItemHandlerHelper.giveItemToPlayer(give, stack, 0);
		} else {
			drop(level, stack, pos, direction);
		}
	}

	public static void dropOrGive(ItemStack stack, Level level, BlockPos pos, Player give) {
		dropOrGive(stack, level, pos, give.getDirection().getOpposite(), give);
	}

	public static boolean canSliceBlock(Level level, BlockPos pos, Player player, ItemStack knife) {
		return !player.isSpectator() && level.mayInteract(player, pos)
			&& (player.getAbilities().mayBuild
				|| knife.canBreakBlockInAdventureMode(new BlockInWorld(level, pos, false)));
	}

	public static boolean hasTagString(ItemStack stack, String key, String value) {
		if (stack.has(DataComponents.CUSTOM_DATA)) {
			CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
			return tag != null && tag.contains(key) && tag.getString(key).equals(value);
		}
		return false;
	}

	public static boolean configEnabled(String item) {
		return DelightfulConfig.CONFIG.verify(item);
	}

	public static boolean configEnabled(Item item) {
		return configEnabled(Util.name(item));
	}

	public static boolean enabled(Item item) {
		return (item instanceof IConfigured conf) ? conf.enabled() : configEnabled(item);
	}

	public static boolean enabled(Supplier<? extends Item> item) {
		return enabled(item.get());
	}

	public static boolean enabled(ItemStack stack) {
		return enabled(stack.getItem());
	}

	public static boolean enabled(String item) {
		return (
			DelightfulItems.ITEMS.getEntries().stream()
				.filter(reg -> reg.getId().getPath().equals(item))
				.map(Util::enabled)
				.findAny()
				.orElse(configEnabled(item))
		);
	}

	public static InteractionResult itemInteraction(InteractionResult result) {
		// PASS would skip the empty hand interaction
		return result == InteractionResult.PASS ? InteractionResult.TRY_WITH_EMPTY_HAND : result;
	}

	public static MutableComponent info(String key) {
		return Component.translatable("jei." + Delightful.MODID + ".info." + key);
	}

	public static MutableComponent tooltip(String key) {
		return Component.translatable("tooltip." + key);
	}

	public static MutableComponent fdTooltip(String key) {
		return tooltip(FarmersDelight.MODID + "." + key);
	}

	public static MutableComponent delightfulTooltip(String key) {
		return tooltip(Delightful.MODID + "." + key);
	}
}
