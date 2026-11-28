package net.brnbrd.delightful.common.crafting;

import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.ExtraCodecs;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.conditions.ICondition;

public record ModCondition(String modid, JsonElement condition) implements ICondition {
	public static final MapCodec<ModCondition> CODEC = RecordCodecBuilder.<ModCondition>mapCodec(instance -> instance.group(
		Codec.STRING.fieldOf("modid").forGetter(ModCondition::modid),
		ExtraCodecs.JSON.fieldOf("condition").forGetter(ModCondition::condition)
	).apply(instance, ModCondition::new)).flatXmap(ModCondition::validate, DataResult::success);

	private DataResult<ModCondition> validate() {
		// Keep foreign codecs lazy when their owning mod is absent. Decode errors must
		// remain errors (including beneath NOT/OR), never a boolean fallback.
		return ModList.get().isLoaded(modid) ? decode().map(ignored -> this) : DataResult.success(this);
	}

	private DataResult<ICondition> decode() {
		try {
			return ICondition.CODEC.parse(JsonOps.INSTANCE, condition).mapError(this::diagnostic);
		} catch (RuntimeException error) {
			return DataResult.error(() -> diagnostic(error.toString()));
		}
	}

	private String diagnostic(String error) {
		return "delightful:mod_condition for mod '" + modid + "', nested condition " + condition + ": " + error;
	}

	@Override
	public boolean test(IContext context) {
		// Absent mods may have unregistered condition codecs.
		if (!ModList.get().isLoaded(modid)) return false;
		try {
			return decode().getOrThrow(JsonParseException::new).test(context);
		} catch (RuntimeException error) {
			// RecipeManager reports JsonParseException with the resource ID and skips
			// that recipe. An IllegalStateException here instead aborts the reload.
			throw new JsonParseException("Failed to evaluate delightful:mod_condition for mod '"
				+ modid + "', nested condition " + condition + ": " + error.getMessage(), error);
		}
	}

	@Override
	public MapCodec<? extends ICondition> codec() {
		return CODEC;
	}
}
