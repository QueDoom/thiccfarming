package net.quedoom.thicc_farming.init;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.quedoom.quet.QueT;
import net.quedoom.quet.init.QueTBlock;
import net.quedoom.quet.init.QueTItem;
import net.quedoom.thicc_farming.ThiccFarming;
import net.quedoom.thicc_farming.item.CleaverItem;

public class ModItems {
    private static final QueTItem Q = new QueTItem(ThiccFarming.MOD_ID);

    public static final Item WOODEN_CLEAVER = Q.register(Q.create("wooden_cleaver"), p -> new CleaverItem(ToolMaterial.WOOD, 1.0F, -3.0F, p));
    public static final Item STONE_CLEAVER = Q.register(Q.create("stone_cleaver"), p -> new CleaverItem(ToolMaterial.STONE, 0.0F, -2.0F, p));
    public static final Item COPPER_CLEAVER = Q.register(Q.create("copper_cleaver"), p -> new CleaverItem(ToolMaterial.COPPER, 0.0F, -2.0F, p));
    public static final Item IRON_CLEAVER = Q.register(Q.create("iron_cleaver"), p -> new CleaverItem(ToolMaterial.IRON, -1.0F, -1.0F, p));
    public static final Item GOLDEN_CLEAVER = Q.register(Q.create("golden_cleaver"), p -> new CleaverItem(ToolMaterial.GOLD, 1.0F, -3.0F, p));
    public static final Item DIAMOND_CLEAVER = Q.register(Q.create("diamond_cleaver"), p -> new CleaverItem(ToolMaterial.DIAMOND, -2.0F, 0.0F, p));
    public static final Item NETHERITE_CLEAVER = Q.register(Q.create("netherite_cleaver"), p -> new CleaverItem(ToolMaterial.NETHERITE, -3.0F, 0.0F, p));

    public static void register() { }
}
