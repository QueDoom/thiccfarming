package net.quedoom.thicc_farming.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Blocks;
import net.quedoom.quet.datagen.tag.QueTBlockTagProvider;
import net.quedoom.thicc_farming.init.ModBlocks;
import net.quedoom.thicc_farming.init.ModTags;

import java.util.concurrent.CompletableFuture;

public class ThiccBlockTags extends QueTBlockTagProvider {
    public ThiccBlockTags(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        valueLookupBuilder(ModTags.Blocks.THICK_CROP_FOLIAGE)
                .add(
                        ModBlocks.THICK_BEETROOT_FOLIAGE,
                        ModBlocks.THICK_CARROT_FOLIAGE,
                        ModBlocks.THICK_POTATO_FOLIAGE
                );
        valueLookupBuilder(ModTags.Blocks.THICK_CROPS)
                .add(
                        ModBlocks.THICK_BEETROOT,
                        ModBlocks.THICK_CARROT,
                        ModBlocks.THICK_BEETROOT,
                        ModBlocks.THICK_APPLE,
                        Blocks.PUMPKIN,
                        Blocks.CARVED_PUMPKIN,
                        Blocks.MELON
                );
        valueLookupBuilder(ModTags.Blocks.THICKABLE_CROPS)
                .add(
                        Blocks.POTATOES,
                        Blocks.CARROTS,
                        Blocks.BEETROOTS,
                        Blocks.MELON_STEM,
                        Blocks.PUMPKIN_STEM
                );
    }
}
