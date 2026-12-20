package net.brnbrd.delightful.common.item;

import java.util.Locale;

import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.data.tags.DelightfulItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;

public enum DelightfulTiers {
	BONE(1, 190, 5F, 1.5F, 9, Tags.Items.BONES),
	AMETHYST(2, 44, 15F, 0.5F, 1, Tags.Items.GEMS_AMETHYST),
	EMERALD(2, 250, 14F, 3.5F, 24, Tags.Items.GEMS_EMERALD),
	COPPER(2, 150, 5F, 1.5F, 14, DelightfulItemTags.ingot("copper")),
	TIN(1, 120, 13F, 1.5F, 18, DelightfulItemTags.ingot("tin")),
	STEEL(2, 484, 6.5F, 2.5F, 16, DelightfulItemTags.ingot("steel")),
	SILVER(2, 484, 6F, 2F, 16, DelightfulItemTags.ingot("silver")),
	BRASS(2, 484, 6F, 2.5F, 16, DelightfulItemTags.ingot("brass")),
	ENDERITE(5, 2401, 10F, 5F, 15, DelightfulItemTags.ingot("enderite")),
	OBSIDIAN_INFUSED_ENDERITE(5, 2771, 11F, 6F, 15, DelightfulItemTags.ingot("obsidian_infused_enderite")),
	ALUMINUM(2, 220, 6F, 2F, 22, DelightfulItemTags.ingot("aluminum")),
	BRONZE(2, 375, 3F, 2F, 10, DelightfulItemTags.ingot("bronze")),
	OSMIUM(3, 1024, 4F, 4F, 14, DelightfulItemTags.ingot("osmium")),
	REFINED_GLOWSTONE(2, 384, 15F, 2F, 20, DelightfulItemTags.ingot("refined_glowstone")),
	REFINED_OBSIDIAN(6, 4096, 12F, 8F, 18, DelightfulItemTags.ingot("refined_obsidian")),
	LAPIS_LAZULI(1, 128, 4F, 1F, 32, DelightfulItemTags.gem("lapis")),
	LARGE_AMETHYST(4, 2625, 12F, 4F, 35, DelightfulItemTags.gem("large_amethyst")),
	BLACK_OPAL(5, 5250, 16F, 5F, 15, DelightfulItemTags.gem("black_opal")),
	NETHERITE_OPAL(6, 6300, 16F, 6F, 20, DelightfulItemTags.gem("black_opal")),
	CONSTANTAN(2, 250, 5.5F, 2F, 10, DelightfulItemTags.ingot("constantan")),
	ELECTRUM(2, 96, 13F, 2F, 28, DelightfulItemTags.ingot("electrum")),
	INVAR(2, 300, 7F, 2.5F, 13, DelightfulItemTags.ingot("invar")),
	LEAD(1, 130, 12F, 1.5F, 16, DelightfulItemTags.ingot("lead")),
	NICKEL(2, 225, 7F, 2.5F, 12, DelightfulItemTags.ingot("nickel")),
	IRONWOOD(2, 512, 6.5F, 2, 25, DelightfulItemTags.ingot("ironwood")),
	FIERY(4, 1024, 9F, 4, 10, DelightfulItemTags.ingot("fiery")),
	STEELEAF(3, 131, 8F, 3, 9, DelightfulItemTags.ingot("steeleaf")),
	KNIGHTMETAL(3, 512, 8F, 3, 8, DelightfulItemTags.ingot("knightmetal")),
	LIVING(2, 192, 6F, 2F, 18, DelightfulItemTags.NO_REPAIR),
	DRACO_ARCANUS(4, 2661, 12F, 7F, 20, DelightfulItemTags.DRAGON_SCALE),
	MYTHRIL(2, 800, 8F, 3F, 12, DelightfulItemTags.ingot("mythril")),
	ADAMANTIUM(2, 1150, 14F, 3F, 3, DelightfulItemTags.ingot("adamantium")),
	ONYX(4, 3280, 10F, 5F, 15, DelightfulItemTags.gem("onyx")),
	THYRIUM(3, 2000, 22F, 6F, 28, DelightfulItemTags.ingot("thyrium")),
	SINISITE(5, 4100, 18F, 8F, 11, DelightfulItemTags.ingot("sinisite")),
	PEARLESCENT(3, 1024, 8F, 3F, 16, DelightfulItemTags.INGOTS_PEARLESCENT),
	ALLTHEMODIUM(5, 15000, 10, 11F, 85, DelightfulItemTags.PLATES_ALLTHEMODIUM),
	WARDEN(4, 2464, 11F, 7F, 21, DelightfulItemTags.REINFORCED_ECHO_SHARD),
	RESONARIUM(3, 1193, 8, 3, 15, DelightfulItemTags.RESONARIUM),
	ZINC(2, 250, 7F, 2F, 11, DelightfulItemTags.ingot("zinc")),
	GILDED_QUARTZ(3, 1644, 9F, 4F, 14, DelightfulItemTags.POLISHED_ROSE_QUARTZ),
	EXPERIENCE(2, 270, 7F, 1.5F, 800, DelightfulItemTags.NO_REPAIR),
	KIWANO(2, 250, 6F, 2F, 14, DelightfulItemTags.KIWANO_PEEL),
	LEAF(1, 16, 20F, 4F, 14, DelightfulItemTags.SHARP_LEAF),
	BLAZING(3, 450, 12F, 2.5F, 2, Tags.Items.INGOTS_GOLD),
	ADAMANTITE(4, 0, 8F, 3.5F, 15, DelightfulItemTags.ingot("adamantite")),
	ROSE_GOLD(2, 900, 9F, 2F, 17, Tags.Items.INGOTS_COPPER),
	GILDED_NETHERITE(4, 2031, 10F, 4F, 20, Tags.Items.INGOTS_NETHERITE),
	SOUL_STEEL(3, 200, 9F, 3.5F, 25, DelightfulItemTags.NO_REPAIR),
	NECRONIUM(3, 956, 7F, 2F, 2, DelightfulItemTags.ingot("necronium")),
	CLOGGRUM(2, 286, 6F, 3F, 8, DelightfulItemTags.ingot("cloggrum")),
	FROSTSTEEL(2, 575, 7F, 2F, 20, DelightfulItemTags.ingot("froststeel")),
	UTHERIUM(3, 1279, 8.5F, 3.5F, 17, DelightfulItemTags.gem("utherium")),
	FORGOTTEN(4, 1876, 8F, 3F, 2, DelightfulItemTags.ingot("forgotten_metal")),
	SKYROOT(0, 59, 2F, 0F, 15, Modid.AE.it("skyroot_repairing")),
	HOLYSTONE(1, 131, 4F, 1F, 5, Modid.AE.it("holystone_repairing")),
	ZANITE(2, 250, 6F, 2F, 14, Modid.AE.it("zanite_repairing")),
	GRAVITITE(3, 1561, 8F, 3F, 10, Modid.AE.it("gravitite_repairing")),
	PHOENIX(3, 1561, 8F, 4F, 12, DelightfulItemTags.NO_REPAIR),
	VERIDIUM(2, 750, 2.25F, 1F, 0, DelightfulItemTags.INGOTS_VERIDIUM),
	INFUSED_VERIDIUM(2, 750, 7F, 1F, 0, DelightfulItemTags.INGOTS_VERIDIUM),
	VALKYRUM(5, 2031, 9F, 4F, 15, Modid.AAE.it("valkyrum_repairing")),
	NETHER_QUARTZ(
			2,
			ToolMaterial.IRON.durability(),
			ToolMaterial.IRON.speed(),
			ToolMaterial.IRON.attackDamageBonus(),
			ToolMaterial.IRON.enchantmentValue(),
			Tags.Items.GEMS_QUARTZ),
	CERTUS_QUARTZ(
			2,
			ToolMaterial.IRON.durability(),
			ToolMaterial.IRON.speed(),
			ToolMaterial.IRON.attackDamageBonus(),
			ToolMaterial.IRON.enchantmentValue(),
			DelightfulItemTags.CERTUS_QUARTZ),
	FLUIX(
			2,
			ToolMaterial.IRON.durability() * 3,
			ToolMaterial.IRON.speed() * 1.2F,
			ToolMaterial.IRON.attackDamageBonus() * 1.2F,
			ToolMaterial.IRON.enchantmentValue(),
			DelightfulItemTags.common("gems/fluix"));

	private final ToolMaterial material;
	private final int level;

	DelightfulTiers(int level, int uses, float speed, float damage, int enchantmentValue, TagKey<Item> repairItems) {
		this.level = level;
		this.material = new ToolMaterial(incorrectFor(level), uses, speed, damage, enchantmentValue, repairItems);
	}

	public static ToolMaterial get(String name) {
		return valueOf(name.toUpperCase(Locale.ROOT)).material();
	}

	private static TagKey<Block> incorrectFor(int level) {
		return switch (level) {
			case 0 -> BlockTags.INCORRECT_FOR_WOODEN_TOOL;
			case 1 -> BlockTags.INCORRECT_FOR_STONE_TOOL;
			case 2 -> BlockTags.INCORRECT_FOR_IRON_TOOL;
			case 3 -> BlockTags.INCORRECT_FOR_DIAMOND_TOOL;
			default -> BlockTags.INCORRECT_FOR_NETHERITE_TOOL;
		};
	}

	public ToolMaterial material() {
		return this.material;
	}

	public int getLevel() {
		return this.level;
	}
}
