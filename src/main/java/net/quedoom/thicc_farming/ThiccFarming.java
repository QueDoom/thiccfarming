package net.quedoom.thicc_farming;

import net.fabricmc.api.ModInitializer;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import net.quedoom.quet.api.LoadedMods;
import net.quedoom.thicc_farming.api.config.ThiccConfig;
import net.quedoom.thicc_farming.api.config.ThiccConfigManager;
import net.quedoom.thicc_farming.init.ModBlocks;
import net.quedoom.thicc_farming.init.ModCreativeModeTabs;
import net.quedoom.thicc_farming.init.ModItems;
import net.quedoom.thicc_farming.init.ModStats;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ThiccFarming implements ModInitializer {
	public static final String MOD_ID = "thiccfarming";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static Identifier of(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public static Component translatable(String suffix, String prefix) {
		return Component.translatable(translationString(suffix, prefix));
	}

	public static String translationString(String prefix, String suffix) {
		return prefix + '.' + MOD_ID + '.' + suffix;
	}

	@Override
	public void onInitialize() {
		LoadedMods.set();
		ThiccConfigManager.init();

		ModBlocks.register();
		ModStats.registerStats();
		ModItems.register();

		ModCreativeModeTabs.register();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
