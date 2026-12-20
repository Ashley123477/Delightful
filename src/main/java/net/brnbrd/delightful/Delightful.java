package net.brnbrd.delightful;

import net.brnbrd.delightful.common.DelightfulConfig;
import net.brnbrd.delightful.proxy.ClientProxy;
import net.brnbrd.delightful.proxy.CommonProxy;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(Delightful.MODID)
public class Delightful {
	public static final String MODID = "delightful";
	private static final Logger LOGGER = LogManager.getLogger();
	public static Delightful instance;
	public static CommonProxy proxy;

	public Delightful(IEventBus modBus, ModContainer container) {
		instance = this;
		proxy = FMLEnvironment.getDist() == Dist.CLIENT ? new ClientProxy() : new CommonProxy();
		proxy.start(modBus);
		container.registerConfig(ModConfig.Type.COMMON, DelightfulConfig.SPEC);
	}

	public static Logger getLogger() {
		return LOGGER;
	}
}
