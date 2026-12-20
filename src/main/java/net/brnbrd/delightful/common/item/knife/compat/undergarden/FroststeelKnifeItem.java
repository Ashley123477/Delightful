package net.brnbrd.delightful.common.item.knife.compat.undergarden;

import java.util.List;

import net.brnbrd.delightful.common.item.DelightfulTiers;
import net.brnbrd.delightful.common.item.knife.DKnifeItem;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

public class FroststeelKnifeItem extends DKnifeItem {
	public FroststeelKnifeItem(Properties properties) {
		super(DelightfulItemTags.ingot("froststeel"), DelightfulTiers.FROSTSTEEL.material(), properties, Modid.UG);
		NeoForge.EVENT_BUS.addListener(this::onHurt);
	}

	@Override
	public Modid[] getConflicts() {
		return new Modid[]{Modid.UGD};
	}

	@Override
	public List<Component> getTools() {
		return List.of(Component.translatable("tooltip.froststeel_sword").withStyle(ChatFormatting.AQUA));
	}

	private void onHurt(LivingIncomingDamageEvent e) {
		if (
			this.enabled() &&
			e.getSource().getEntity() instanceof Player player &&
			player.getMainHandItem().is(this)
		) {
			e.getEntity().addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 600, 1));
		}
	}
}
