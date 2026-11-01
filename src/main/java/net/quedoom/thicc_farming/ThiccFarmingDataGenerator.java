package net.quedoom.thicc_farming;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.quedoom.quet.datagen.QTRegistryBuilder;
import net.quedoom.quet.datagen.QueTDataGeneratorEntrypoint;
import net.quedoom.thicc_farming.datagen.*;

public class ThiccFarmingDataGenerator extends QueTDataGeneratorEntrypoint {
	@Override
	protected void doDatagen(FabricDataGenerator fabricDataGenerator, FabricDataGenerator.Pack pack) {
		pack.addProvider(ThiccAdvancements::new);
		pack.addProvider(ThiccModels::new);
		pack.addProvider(ThiccTranslations::new);
		pack.addProvider(ThiccBlockTags::new);
		pack.addProvider(ThiccItemTags::new);
		pack.addProvider(ThiccRecipes::new);
	}

	@Override
	protected void buildRegistry(QTRegistryBuilder qtRegistryBuilder) {

	}
}
