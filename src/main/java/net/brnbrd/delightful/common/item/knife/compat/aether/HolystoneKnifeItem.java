package net.brnbrd.delightful.common.item.knife.compat.aether;

import net.brnbrd.delightful.common.item.DelightfulTiers;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.data.tags.DelightfulEntityTags;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class HolystoneKnifeItem extends AetherKnifeItem {
	public HolystoneKnifeItem(Properties properties) {
		super(DelightfulItemTags.HOLYSTONE, DelightfulTiers.HOLYSTONE.material(), properties);
	}

	@Override
	public void hurtEnemy(@NotNull ItemStack stack, @NotNull LivingEntity target, @NotNull LivingEntity attacker) {
		if (!(attacker instanceof Player player) || player.getAttackStrengthScale(1F) == 1F) {
			if (!target.getType().builtInRegistryHolder().is(DelightfulEntityTags.NO_AMBROSIUM_DROPS) && target.level().getRandom().nextInt(25) == 0) {
				if (Modid.AE.loaded()) {
					Item ambrosium = Modid.AE.item("ambrosium_shard");
					if (ambrosium != null && target.level() instanceof net.minecraft.server.level.ServerLevel serverLevel) {
						target.spawnAtLocation(serverLevel, ambrosium);
					}
				}
			}
		}
		super.hurtEnemy(stack, target, attacker);
	}
}
