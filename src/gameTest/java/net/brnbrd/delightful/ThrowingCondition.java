package net.brnbrd.delightful;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

/** Test-only simulation of a foreign codec throwing during decode. */
@EventBusSubscriber(modid = Delightful.MODID, bus = EventBusSubscriber.Bus.MOD)
public record ThrowingCondition(String value) implements ICondition {
    private static final MapCodec<ThrowingCondition> CODEC = Codec.STRING.fieldOf("value").xmap(value -> {
        throw new IllegalStateException("Foreign decoder rejected " + value);
    }, ThrowingCondition::value);

    @SubscribeEvent
    public static void register(RegisterEvent event) {
        event.register(NeoForgeRegistries.Keys.CONDITION_CODECS, helper -> helper.register(Util.delight("condition_test_throw"), CODEC));
    }

    @Override public boolean test(IContext context) { return true; }
    @Override public MapCodec<? extends ICondition> codec() { return CODEC; }
}
