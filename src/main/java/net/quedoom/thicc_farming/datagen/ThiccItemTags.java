package net.quedoom.thicc_farming.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Items;
import net.quedoom.quet.datagen.tag.QueTItemTagProvider;
import net.quedoom.quet.init.ModRegistrator;
import net.quedoom.thicc_farming.ThiccFarming;
import net.quedoom.thicc_farming.init.ModItems;
import net.quedoom.thicc_farming.init.ModTags;

import java.util.concurrent.CompletableFuture;

public class ThiccItemTags extends QueTItemTagProvider {
    public ThiccItemTags(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected ModRegistrator getRegistrator() {
        return new ModRegistrator(ThiccFarming.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        valueLookupBuilder(ModTags.Items.CLEAVERS)
                .add(
                        ModItems.WOODEN_CLEAVER,
                        ModItems.STONE_CLEAVER,
                        ModItems.COPPER_CLEAVER,
                        ModItems.IRON_CLEAVER,
                        ModItems.GOLDEN_CLEAVER,
                        ModItems.DIAMOND_CLEAVER,
                        ModItems.NETHERITE_CLEAVER
                );
        valueLookupBuilder(ModTags.Items.ITEMS_TO_THICKABLE_CROPS)
                .add(
                        Items.POTATO,
                        Items.CARROT,
                        Items.BEETROOT
                );
    }
}
