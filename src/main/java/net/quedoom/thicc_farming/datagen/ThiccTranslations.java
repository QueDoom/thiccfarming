package net.quedoom.thicc_farming.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.quedoom.quet.datagen.lang.QTTranslationBuilder;
import net.quedoom.quet.datagen.lang.QueTLanguageProvider;
import net.quedoom.thicc_farming.ThiccFarming;
import net.quedoom.thicc_farming.api.config.ThiccConfig;
import net.quedoom.thicc_farming.init.ModBlocks;
import net.quedoom.thicc_farming.init.ModItems;
import net.quedoom.thicc_farming.init.ModTags;

import java.util.concurrent.CompletableFuture;

public class ThiccTranslations extends QueTLanguageProvider {
    public ThiccTranslations(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, registryLookup);
    }

    @Override
    protected String getNamespace() {
        return ThiccFarming.MOD_ID;
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder, QTTranslationBuilder qtTranslationBuilder) {
        qtTranslationBuilder.auto(ModItems.WOODEN_CLEAVER);
        qtTranslationBuilder.auto(ModItems.STONE_CLEAVER);
        qtTranslationBuilder.auto(ModItems.COPPER_CLEAVER);
        qtTranslationBuilder.auto(ModItems.IRON_CLEAVER);
        qtTranslationBuilder.auto(ModItems.GOLDEN_CLEAVER);
        qtTranslationBuilder.auto(ModItems.DIAMOND_CLEAVER);
        qtTranslationBuilder.auto(ModItems.NETHERITE_CLEAVER);

        qtTranslationBuilder.auto(ModBlocks.THICK_APPLE);
        qtTranslationBuilder.auto(ModBlocks.THICK_BEETROOT);
        qtTranslationBuilder.auto(ModBlocks.THICK_BEETROOT_FOLIAGE);
        qtTranslationBuilder.auto(ModBlocks.THICK_CARROT);
        qtTranslationBuilder.auto(ModBlocks.THICK_CARROT_FOLIAGE);
        qtTranslationBuilder.auto(ModBlocks.THICK_POTATO);
        qtTranslationBuilder.auto(ModBlocks.THICK_POTATO_FOLIAGE);

        translationBuilder.add(ThiccFarming.translationString("advancementTitle", "get_cleaver"), "Cleaving!");
        translationBuilder.add(ThiccFarming.translationString("advancementDescription", "get_cleaver"), "Get a cleaver and start collecting crops!");
        translationBuilder.add(ThiccFarming.translationString("advancementTitle", "get_netherite_cleaver"), "Even More Serious");
        translationBuilder.add(ThiccFarming.translationString("advancementDescription", "get_netherite_cleaver"), "A Netherite Cleaver might find itself pretty useful actually.");

        qtTranslationBuilder.autoTranslatePrickleConfigs(ThiccConfig.class);

        translationBuilder.add(ThiccFarming.translationString("creativeModeTab", "thicc_crops"), "Thicc Crops");

        qtTranslationBuilder.auto(ModTags.Blocks.THICK_CROP_FOLIAGE);
        qtTranslationBuilder.auto(ModTags.Blocks.THICK_CROPS);
        qtTranslationBuilder.auto(ModTags.Blocks.THICKABLE_CROPS);

        qtTranslationBuilder.auto(ModTags.Items.CLEAVERS);
        qtTranslationBuilder.auto(ModTags.Items.ITEMS_TO_THICKABLE_CROPS);
    }
}
