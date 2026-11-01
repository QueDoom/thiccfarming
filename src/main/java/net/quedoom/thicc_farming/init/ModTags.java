package net.quedoom.thicc_farming.init;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.quedoom.quet.init.QueTTag;
import net.quedoom.thicc_farming.ThiccFarming;

public class ModTags {
    private static final QueTTag BUILDER = QueTTag.builder(ThiccFarming.MOD_ID);

    public static class Items {
        private static final QueTTag.QTItemTags Q = BUILDER.item();

        public static final TagKey<Item> CLEAVERS = Q.create("cleavers");
        public static final TagKey<Item> ITEMS_TO_THICKABLE_CROPS = Q.create("items_to_thickable_crops");
    }

    public static class Blocks {
        private static final QueTTag.QTBlockTags Q = BUILDER.block();

        public static final TagKey<Block> THICKABLE_CROPS = Q.create("thickable_crops");
        public static final TagKey<Block> THICK_CROPS = Q.create("thick_crops");
        public static final TagKey<Block> THICK_CROP_FOLIAGE = Q.create("thick_crop_foliage");
    }
}
