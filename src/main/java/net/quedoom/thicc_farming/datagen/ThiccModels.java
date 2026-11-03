package net.quedoom.thicc_farming.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.world.level.block.Blocks;
import net.quedoom.quet.datagen.models.QTBlockModelGenerators;
import net.quedoom.quet.datagen.models.QTItemModelGenerators;
import net.quedoom.thicc_farming.ThiccFarming;
import net.quedoom.thicc_farming.init.ModBlocks;
import net.quedoom.thicc_farming.init.ModItems;
import net.quedoom.thicc_farming.util.ThiccFarmingModelsProvider;
import net.quedoom.thicc_farming.util.ThiccModelGenerators;

public class ThiccModels extends ThiccFarmingModelsProvider {
    public ThiccModels(FabricPackOutput output) {
        super(output);
    }

    @Override
    protected String namespace() {
        return ThiccFarming.MOD_ID;
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators, QTItemModelGenerators qtItemModelGenerators) {
        qtItemModelGenerators.generate(ModItems.WOODEN_CLEAVER, ModelTemplates.FLAT_HANDHELD_ITEM);
        qtItemModelGenerators.generate(ModItems.STONE_CLEAVER, ModelTemplates.FLAT_HANDHELD_ITEM);
        qtItemModelGenerators.generate(ModItems.COPPER_CLEAVER, ModelTemplates.FLAT_HANDHELD_ITEM);
        qtItemModelGenerators.generate(ModItems.IRON_CLEAVER, ModelTemplates.FLAT_HANDHELD_ITEM);
        qtItemModelGenerators.generate(ModItems.GOLDEN_CLEAVER, ModelTemplates.FLAT_HANDHELD_ITEM);
        qtItemModelGenerators.generate(ModItems.DIAMOND_CLEAVER, ModelTemplates.FLAT_HANDHELD_ITEM);
        qtItemModelGenerators.generate(ModItems.NETHERITE_CLEAVER, ModelTemplates.FLAT_HANDHELD_ITEM);
    }

    @Override
    protected void generateBlockStateModels(BlockModelGenerators vanilla, QTBlockModelGenerators queT, ThiccModelGenerators thiccF) {
        thiccF.thickCrop(ModBlocks.THICK_POTATO);
        thiccF.thickCropFoliage(ModBlocks.THICK_POTATO_FOLIAGE);
        thiccF.thickCropWithMultibleFaceTextures(ModBlocks.THICK_CARROT);
        thiccF.thickCropFoliage(ModBlocks.THICK_CARROT_FOLIAGE);
        thiccF.thickCrop(ModBlocks.THICK_BEETROOT);
        thiccF.thickCropFoliage(ModBlocks.THICK_BEETROOT_FOLIAGE);
        thiccF.thickCropWithoutItem(Blocks.MELON);
        thiccF.thickCropWithoutItem(Blocks.PUMPKIN);
        thiccF.rotatableThickCropWithFaceWithoutItem(Blocks.CARVED_PUMPKIN, Blocks.PUMPKIN);
        thiccF.thickApple(ModBlocks.THICK_APPLE);
    }
}
