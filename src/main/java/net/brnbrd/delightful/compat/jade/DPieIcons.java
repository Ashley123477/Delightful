package net.brnbrd.delightful.compat.jade;

import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.block.DPieBlock;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.Element;
import snownee.jade.api.ui.JadeUI;

public enum DPieIcons implements IBlockComponentProvider {
	INSTANCE;

	@Override
	public @Nullable Element getIcon(BlockAccessor accessor, IPluginConfig config, Element currentIcon) {
		if (accessor.getBlock() instanceof DPieBlock pie) {
			return JadeUI.item(pie.getStack());
		}
		return currentIcon;
	}

	@Override
	public void appendTooltip(ITooltip iTooltip, BlockAccessor blockAccessor, IPluginConfig iPluginConfig) {}

	@Override
	public Identifier getUid() {
		return Util.delight("pie_icons");
	}
}
