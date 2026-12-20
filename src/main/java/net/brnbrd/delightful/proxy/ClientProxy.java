package net.brnbrd.delightful.proxy;

import java.util.function.Supplier;
import net.brnbrd.delightful.common.fluid.DFluidType;
import net.brnbrd.delightful.common.fluid.DelightfulFluids;
import net.brnbrd.delightful.compat.brewinandchewin.AgedRoeFluidType;
import net.brnbrd.delightful.compat.brewinandchewin.CaviarFluidType;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.fluid.FluidTintSource;
import net.neoforged.neoforge.fluids.FluidType;
import net.brnbrd.delightful.compat.AppleSkinEventHandler;
import net.brnbrd.delightful.compat.Modid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.common.NeoForge;

public class ClientProxy extends CommonProxy {
	@Override
	public void start(IEventBus modBus) {
		super.start(modBus);
		modBus.register(this);
	}

	@SubscribeEvent
	public void registerFluidModels(RegisterFluidModelsEvent e) {
		tinted(e, DelightfulFluids.MATCHA_LATTE_TYPE, DelightfulFluids.MATCHA_LATTE, DelightfulFluids.FLOWING_MATCHA_LATTE);
		tinted(e, DelightfulFluids.ENDER_NECTAR_TYPE, DelightfulFluids.ENDER_NECTAR, DelightfulFluids.FLOWING_ENDER_NECTAR);
		tinted(e, DelightfulFluids.AZALEA_TEA_TYPE, DelightfulFluids.AZALEA_TEA, DelightfulFluids.FLOWING_AZALEA_TEA);
		tinted(e, DelightfulFluids.LAVENDER_TEA_TYPE, DelightfulFluids.LAVENDER_TEA, DelightfulFluids.FLOWING_LAVENDER_TEA);
		tinted(e, DelightfulFluids.PRICKLY_PEAR_JUICE_TYPE, DelightfulFluids.PRICKLY_PEAR_JUICE, DelightfulFluids.FLOWING_PRICKLY_PEAR_JUICE);
		tinted(e, DelightfulFluids.LONG_PRICKLY_PEAR_JUICE_TYPE, DelightfulFluids.LONG_PRICKLY_PEAR_JUICE, DelightfulFluids.FLOWING_LONG_PRICKLY_PEAR_JUICE);
		tinted(e, DelightfulFluids.EGGNOG_TYPE, DelightfulFluids.EGGNOG, DelightfulFluids.FLOWING_EGGNOG);
		e.register(new FluidModel.Unbaked(new Material(AgedRoeFluidType.AGED_ROE_STILL_TEXTURE), new Material(AgedRoeFluidType.AGED_ROE_FLOWING_TEXTURE), null, (FluidTintSource) null),
			DelightfulFluids.AGED_ROE, DelightfulFluids.FLOWING_AGED_ROE);
		e.register(new FluidModel.Unbaked(new Material(CaviarFluidType.CAVIAR_STILL_TEXTURE), new Material(CaviarFluidType.CAVIAR_FLOWING_TEXTURE), null, (FluidTintSource) null),
			DelightfulFluids.CAVIAR, DelightfulFluids.FLOWING_CAVIAR);
	}

	private static void tinted(RegisterFluidModelsEvent e, Supplier<FluidType> type, Supplier<? extends Fluid> still, Supplier<? extends Fluid> flowing) {
		int tint = ((DFluidType) type.get()).tint();
		FluidTintSource source = state -> tint;
		e.register(new FluidModel.Unbaked(new Material(Identifier.withDefaultNamespace("block/water_still")), new Material(Identifier.withDefaultNamespace("block/water_flow")), null, source), still, flowing);
	}

	@SubscribeEvent
	public void setupClient(FMLClientSetupEvent e) {
		if (Modid.AS.loaded()) {
			NeoForge.EVENT_BUS.register(new AppleSkinEventHandler());
		}
	}
}
