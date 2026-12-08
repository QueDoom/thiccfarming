package net.quedoom.thicc_farming.init;

import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.quedoom.quet.init.QueTBlock;
import net.quedoom.quet.init.QueTItem;
import net.quedoom.thicc_farming.ThiccFarming;
import net.quedoom.thicc_farming.block.thicc_farming.EighthsEatableBlock;
import net.quedoom.thicc_farming.block.thicc_farming.EighthsEatableBlockWithStem;
import net.quedoom.thicc_farming.block.thicc_farming.FallingEighthsEatableBlock;
import net.quedoom.thicc_farming.block.thicc_farming.ThickFoliageBlock;

import java.util.Optional;

public class ModBlocks {
    private static final QueTBlock Q = new QueTBlock(ThiccFarming.MOD_ID);

    public static final Block THICK_POTATO = Q.register("thick_potato", p -> new EighthsEatableBlockWithStem("minecraft:potato", 1, 0.15F, p), BlockBehaviour.Properties.ofFullCopy(Blocks.MELON).strength(-1f).noLootTable().noOcclusion());
    public static final Block THICK_POTATO_FOLIAGE = Q.register("thick_potato_foliage", p -> new ThickFoliageBlock(THICK_POTATO, Optional.of(Items.POTATO), p), thickFoliage(), false);
    public static final Block THICK_CARROT = Q.register("thick_carrot", p -> new EighthsEatableBlockWithStem("minecraft:carrot", p), BlockBehaviour.Properties.ofFullCopy(Blocks.MELON).strength(-1f).noLootTable().noOcclusion());
    public static final Block THICK_CARROT_FOLIAGE = Q.register("thick_carrot_foliage", p -> new ThickFoliageBlock(THICK_CARROT, Optional.of(Items.CARROT), p), thickFoliage(), false);
    public static final Block THICK_BEETROOT = Q.register("thick_beetroot", p -> new EighthsEatableBlockWithStem("minecraft:beetroot", 1, 0.05F, p), BlockBehaviour.Properties.ofFullCopy(Blocks.MELON).strength(-1f).noLootTable().noOcclusion());
    public static final Block THICK_BEETROOT_FOLIAGE = Q.register("thick_beetroot_foliage", p -> new ThickFoliageBlock(THICK_BEETROOT, Optional.of(Items.BEETROOT_SEEDS), p), thickFoliage(), false);
    public static final Block THICK_APPLE = Q.register("thick_apple", p -> new FallingEighthsEatableBlock("minecraft:apple", p), BlockBehaviour.Properties.ofFullCopy(Blocks.MELON).strength(-1f).noLootTable().noOcclusion());

    private static BlockBehaviour.Properties thickFoliage() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollision().strength(-1).noLootTable().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY);
    }
    public static void register() { }
}
