package net.brnbrd.delightful.compat.brewinandchewin;

import java.util.function.Consumer;

import net.brnbrd.delightful.Util;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.FluidType;

public class CaviarFluidType extends FluidType {
	public static final ResourceLocation CAVIAR_STILL_TEXTURE = Util.delight("block/caviar_still");
	public static final ResourceLocation CAVIAR_FLOWING_TEXTURE = Util.delight("block/caviar_flow");

	public CaviarFluidType() {
		super(Properties.create()
			.sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
			.sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
			.sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
		);
	}

	@Override
	public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
		consumer.accept(new IClientFluidTypeExtensions() {
			@Override
			public ResourceLocation getStillTexture() {
				return CAVIAR_STILL_TEXTURE;
			}

			@Override
			public ResourceLocation getFlowingTexture() {
				return CAVIAR_FLOWING_TEXTURE;
			}
		});
	}
}
