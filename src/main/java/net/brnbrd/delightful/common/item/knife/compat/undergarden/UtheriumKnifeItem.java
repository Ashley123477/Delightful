package net.brnbrd.delightful.common.item.knife.compat.undergarden;

import java.util.List;

import net.brnbrd.delightful.common.item.DelightfulTiers;
import net.brnbrd.delightful.common.item.knife.DKnifeItem;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

public class UtheriumKnifeItem extends DKnifeItem {
	public UtheriumKnifeItem(Properties properties) {
		super(DelightfulItemTags.gem("utherium"), DelightfulTiers.UTHERIUM.material(), properties, Modid.UG);
		NeoForge.EVENT_BUS.addListener(this::onHurt);
	}

	@Override
	public Modid[] getConflicts() {
		return new Modid[]{Modid.UGD};
	}

	@Override
	public List<Component> getTools() {
		return List.of(Component.translatable("tooltip.utheric_sword").withStyle(ChatFormatting.RED));
	}

	void onHurt(LivingIncomingDamageEvent e) {
		if (
			this.enabled() &&
			e.getSource().getEntity() instanceof Player player &&
			player.getMainHandItem().is(this) &&
			e.getEntity().is(TagKey.create(Registries.ENTITY_TYPE, Modid.UG.rl("rotspawn")))
		) {
			e.setAmount(e.getAmount() * 1.5F);
		}
	}
}
