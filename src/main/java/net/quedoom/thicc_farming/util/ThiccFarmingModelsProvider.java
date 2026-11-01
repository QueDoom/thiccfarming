package net.quedoom.thicc_farming.util;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.quedoom.quet.datagen.models.QTBlockModelGenerators;
import net.quedoom.quet.datagen.models.QTItemModelGenerators;
import net.quedoom.quet.datagen.models.QueTModelProvider;

public abstract class ThiccFarmingModelsProvider extends QueTModelProvider {
    public ThiccFarmingModelsProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators, QTBlockModelGenerators qtBlockModelGenerators) {
        generateBlockStateModels(blockModelGenerators, qtBlockModelGenerators, new ThiccModelGenerators(blockModelGenerators, qtBlockModelGenerators));
    }

    protected abstract void generateBlockStateModels(BlockModelGenerators vanilla, QTBlockModelGenerators queT, ThiccModelGenerators thiccF);
}
