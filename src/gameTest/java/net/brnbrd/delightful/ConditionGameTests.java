package net.brnbrd.delightful;

import com.google.gson.JsonParser;
import com.google.gson.JsonParseException;
import com.mojang.serialization.JsonOps;
import net.brnbrd.delightful.common.crafting.ModCondition;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import java.util.Map;
import java.util.Set;

@GameTestHolder(Delightful.MODID)
@PrefixGameTestTemplate(false)
public class ConditionGameTests {
    private static final String[] FLAGS = {"bent_recipes", "more_mud_blocks", "apple_crate", "charcoal_block", "gunpowder_sack"};

    private static String guarded(String mod, String nested) {
        return "{\"type\":\"delightful:mod_condition\",\"modid\":\"" + mod + "\",\"condition\":" + nested + "}";
    }

    private static ICondition decode(String json) {
        return ICondition.CODEC.parse(JsonOps.INSTANCE, JsonParser.parseString(json)).getOrThrow();
    }

    private static String not(String json) {
        return "{\"type\":\"neoforge:not\",\"value\":" + json + "}";
    }

    @GameTest(template = "empty")
    public static void optionalCodecGuard(GameTestHelper helper) {
        String foreign = guarded("delightful_missing_test_mod", "{\"type\":\"missing:codec\"}");
        helper.assertTrue(!decode(foreign).test(ICondition.IContext.EMPTY), "Absent mod must skip unregistered codec");
        helper.assertTrue(decode(not(foreign)).test(ICondition.IContext.EMPTY), "Absent-mod NOT semantics changed");
        String quark = guarded("quark", "{\"type\":\"zeta:flag\",\"flag\":\"bent_recipes\"}");
        if (!ModList.get().isLoaded("quark")) {
            helper.assertTrue(!decode(quark).test(ICondition.IContext.EMPTY), "Quark absent must not need Zeta codec");
            helper.assertTrue(helper.getLevel().getRecipeManager().byKey(Util.rl("quark", "cookie")).isEmpty(), "Quark override loaded without Quark");
        }
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void unsupportedAndMalformed(GameTestHelper helper) {
        for (String nested : new String[]{"{\"type\":\"missing:codec\"}", "{}", "false", "{\"type\":\"neoforge:not\"}", "{\"type\":\"delightful:condition_test_throw\",\"value\":\"bad\"}"}) {
            String condition = guarded("minecraft", nested);
            for (String json : new String[]{condition, not(condition), "{\"type\":\"neoforge:or\",\"values\":[{\"type\":\"neoforge:true\"}," + condition + "]}"}) {
                var result = ICondition.CODEC.parse(JsonOps.INSTANCE, JsonParser.parseString(json));
                helper.assertTrue(result.error().isPresent(), "Malformed nested condition silently accepted: " + json);
                helper.assertTrue(result.error().orElseThrow().message().contains("mod 'minecraft'"), "Missing owner diagnostic");
            }
            try {
                new ModCondition("minecraft", JsonParser.parseString(nested)).test(ICondition.IContext.EMPTY);
                throw new AssertionError("Direct malformed condition accepted");
            } catch (JsonParseException expected) {
                helper.assertTrue(expected.getMessage().contains(nested), "Missing nested-data diagnostic");
            }
        }
        for (String path : new String[]{"unsupported", "unsupported_negated", "malformed", "evaluation_error"}) {
            helper.assertTrue(helper.getLevel().getRecipeManager().byKey(Util.delight("condition_test/" + path)).isEmpty(), "Invalid recipe loaded: " + path);
        }
        helper.assertTrue(helper.getLevel().getRecipeManager().byKey(Util.delight("condition_test/valid")).isPresent(), "Valid recipe lost during reload");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void legacyOptionalConditions(GameTestHelper helper) {
        for (String flag : new String[]{"pancake", "soap", "altimeter"}) {
            var condition = decode(guarded("supplementaries", "{\"type\":\"supplementaries:flag\",\"flag\":\"" + flag + "\"}"));
            helper.assertTrue(condition.test(ICondition.IContext.EMPTY) == ModList.get().isLoaded("supplementaries"), "Supplementaries flag/default mismatch: " + flag);
        }
        for (String mod : new String[]{"snowyspirit", "peculiars"}) {
            String nested = mod.equals("snowyspirit") ? "{\"type\":\"snowyspirit:flag\",\"flag\":\"eggnog\"}" : "{\"type\":\"peculiars:config\",\"value\":\"enable_atmospheric_food\"}";
            if (!ModList.get().isLoaded(mod)) helper.assertTrue(!decode(guarded(mod, nested)).test(ICondition.IContext.EMPTY), "Legacy absent-mod guard lost: " + mod);
        }
        helper.succeed();
    }

    @GameTest(template = "empty")
    @SuppressWarnings("unchecked")
    public static void installedQuarkFlags(GameTestHelper helper) throws Exception {
        if (!ModList.get().isLoaded("quark")) { helper.succeed(); return; }
        Class<?> configClass = Class.forName("org.violetmoon.zeta.config.ConfigManager");
        Set<?> configs = (Set<?>) configClass.getField("EVIL_CONFIG_STORAGE_THAT_I_NEED").get(null);
        for (String flag : FLAGS) {
            Object manager = null;
            for (Object config : configs) {
                Object candidate = configClass.getMethod("getConfigFlagManager").invoke(config);
                if ((boolean) candidate.getClass().getMethod("isValidFlag", String.class).invoke(candidate, flag)) { manager = candidate; break; }
            }
            helper.assertTrue(manager != null, "Installed Quark/Zeta does not define flag: " + flag);
            // Test the real Zeta evaluator in both states; restore its in-memory state
            // immediately. Never write Quark config or change its implementation.
            var field = manager.getClass().getDeclaredField("flags");
            field.setAccessible(true);
            Map<String, Boolean> flags = (Map<String, Boolean>) field.get(manager);
            Boolean original = flags.get(flag);
            String json = guarded("quark", "{\"type\":\"zeta:flag\",\"flag\":\"" + flag + "\"}");
            try {
                for (boolean state : new boolean[]{false, true}) {
                    flags.put(flag, state);
                    helper.assertTrue(decode(json).test(ICondition.IContext.EMPTY) == state, "Flag state lost: " + flag);
                    helper.assertTrue(decode(not(json)).test(ICondition.IContext.EMPTY) != state, "Negated flag state lost: " + flag);
                }
            } finally { flags.put(flag, original); }
        }
        for (String path : new String[]{"cookie", "building/crafting/mud_pillar", "building/crafting/mud_pillar_variant_1", "building/stonecutting/mud_pillar_stonecutter", "building/stonecutting/mud_pillar_stonecutter_variant_1"}) {
            var resource = helper.getLevel().getServer().getResourceManager().getResourceOrThrow(Util.rl("quark", "recipe/" + path + ".json"));
            try (var reader = resource.openAsReader()) {
                var json = JsonParser.parseReader(reader).getAsJsonObject();
                var conditions = ICondition.LIST_CODEC.parse(JsonOps.INSTANCE, json.get("neoforge:conditions")).getOrThrow();
                boolean expected = conditions.stream().allMatch(c -> c.test(ICondition.IContext.EMPTY));
                helper.assertTrue(helper.getLevel().getRecipeManager().byKey(Util.rl("quark", path)).isPresent() == expected, "Recipe loading disagrees with flag/item guards: " + path);
            }
        }
        helper.succeed();
    }
}
