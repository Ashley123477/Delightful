package net.brnbrd.delightful.common.loot;

import java.util.ArrayList;
import java.util.function.Supplier;

import com.google.common.base.Suppliers;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.brnbrd.delightful.Util;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import org.apache.commons.compress.utils.Lists;
import org.jetbrains.annotations.NotNull;

public class ReplaceLootModifier extends LootModifier {
	public static final Supplier<MapCodec<ReplaceLootModifier>> CODEC = Suppliers.memoize(() ->
		RecordCodecBuilder.mapCodec(inst -> codecStart(inst).and(
				inst.group(
					Identifier.CODEC.fieldOf("removed_item").forGetter((m) -> m.removedItem),
					Identifier.CODEC.fieldOf("added_item").forGetter((m) -> m.addedItem)
				)
			)
			.apply(inst, ReplaceLootModifier::new)));
	private final Identifier removedItem;
	private final Identifier addedItem;

	/**
	 * Replaces all instances of the specified item with another.
	 */
	protected ReplaceLootModifier(LootItemCondition[] conditions, Identifier removedItem, Identifier addedItem) {
		this(conditions, IGlobalLootModifier.DEFAULT_PRIORITY, removedItem, addedItem);
	}

	protected ReplaceLootModifier(LootItemCondition[] conditions, int priority, Identifier removedItem, Identifier addedItem) {
		super(conditions, priority);
		this.removedItem = removedItem;
		this.addedItem = addedItem;
	}

	@Override
	protected @NotNull ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext lootContext) {
		if (Util.itemExists(this.removedItem) && Util.itemExists(this.addedItem)) {
			final Item removed = Util.item(this.removedItem);
			final Item added = Util.item(this.addedItem);
			if (removed != null && added != null) {
				final ArrayList<ItemStack> newLoot = Lists.newArrayList();
				var iterator = generatedLoot.iterator();
				while (iterator.hasNext()) {
					ItemStack item = iterator.next();
					if (item.is(removed)) {
						ItemStack replacement = new ItemStack(added, item.getCount());
						if (replacement.getCount() > replacement.getMaxStackSize()) {
							replacement.setCount(replacement.getMaxStackSize());
						}
						newLoot.add(replacement);
						iterator.remove();
					}
				}

				if (!newLoot.isEmpty()) generatedLoot.addAll(newLoot);
			}
		}
		return generatedLoot;
	}

	@Override
	public MapCodec<? extends IGlobalLootModifier> codec() {
		return CODEC.get();
	}
}
