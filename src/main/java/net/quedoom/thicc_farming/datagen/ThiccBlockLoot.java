package net.quedoom.thicc_farming.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.quedoom.quet.datagen.QueTBlockStateLootProvider;

import java.util.concurrent.CompletableFuture;

public class ThiccBlockLoot extends QueTBlockStateLootProvider {
    protected ThiccBlockLoot(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {

    }
}
