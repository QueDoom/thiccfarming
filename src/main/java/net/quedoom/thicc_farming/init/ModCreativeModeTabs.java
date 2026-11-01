package net.quedoom.thicc_farming.init;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.quedoom.quet.init.QueTCreativeTab;
import net.quedoom.thicc_farming.ThiccFarming;

public class ModCreativeModeTabs {
    private static final QueTCreativeTab Q = new QueTCreativeTab(ThiccFarming.MOD_ID);

    public static final ResourceKey<CreativeModeTab> THICC_CROPS_KEY = Q.create("thicc_crops");

    public static final CreativeModeTab THICC_CROPS = Q.register(ModBlocks.THICK_POTATO.asItem(), "thicc_crops", (parameters, output) -> {
       output.accept(ModBlocks.THICK_APPLE);
       output.accept(ModBlocks.THICK_BEETROOT);
       output.accept(ModBlocks.THICK_CARROT);
       output.accept(ModBlocks.THICK_POTATO);
       output.accept(Blocks.MELON);
       output.accept(Blocks.PUMPKIN);
       output.accept(Blocks.CARVED_PUMPKIN);

       output.accept(ModItems.WOODEN_CLEAVER);
       output.accept(ModItems.STONE_CLEAVER);
       output.accept(ModItems.COPPER_CLEAVER);
       output.accept(ModItems.IRON_CLEAVER);
       output.accept(ModItems.GOLDEN_CLEAVER);
       output.accept(ModItems.DIAMOND_CLEAVER);
       output.accept(ModItems.NETHERITE_CLEAVER);
    });

    public static void register() {
        QueTCreativeTab.connectEntries(THICC_CROPS, THICC_CROPS_KEY);
    }
}
