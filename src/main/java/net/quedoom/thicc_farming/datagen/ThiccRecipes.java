package net.quedoom.thicc_farming.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.quedoom.quet.datagen.recipe.QueTRecipeProvider;
import net.quedoom.thicc_farming.ThiccFarming;
import net.quedoom.thicc_farming.init.ModItems;

import java.util.concurrent.CompletableFuture;

public class ThiccRecipes extends QueTRecipeProvider {
    public ThiccRecipes(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                cleaverRecipes(this, output, Items.COPPER_INGOT, Items.IRON_INGOT, Items.DIAMOND, Items.GOLD_INGOT);
            }
        };
    }

    private static void cleaverRecipes(RecipeProvider recipeProvider, RecipeOutput output, Item... items) {
        for (Item item : items) {
            Item cleaver = getItemFromIngot(item);
            if (cleaver == Items.AIR) continue;
            recipeProvider.shaped(RecipeCategory.TOOLS, cleaver)
                    .pattern("III")
                    .pattern("I S")
                    .pattern("  S")
                    .define('I', getTagFromIngot(item))
                    .define('S', ConventionalItemTags.WOODEN_RODS)
                    .unlockedBy(RecipeProvider.getHasName(item), recipeProvider.has(item))
                    .save(output);
        }
        recipeProvider.shaped(RecipeCategory.TOOLS, ModItems.WOODEN_CLEAVER)
                .pattern("III")
                .pattern("I S")
                .pattern("  S")
                .define('I', ItemTags.PLANKS)
                .define('S', ConventionalItemTags.WOODEN_RODS)
                .unlockedBy("has_planks", recipeProvider.has(ItemTags.PLANKS))
                .save(output);
        recipeProvider.shaped(RecipeCategory.TOOLS, ModItems.STONE_CLEAVER)
                .pattern("III")
                .pattern("I S")
                .pattern("  S")
                .define('I', ItemTags.STONE_CRAFTING_MATERIALS)
                .define('S', ConventionalItemTags.WOODEN_RODS)
                .unlockedBy("has_planks", recipeProvider.has(ItemTags.STONE_CRAFTING_MATERIALS))
                .save(output);
        recipeProvider.netheriteSmithing(ModItems.DIAMOND_CLEAVER, RecipeCategory.TOOLS, ModItems.NETHERITE_CLEAVER);
    }

    private static Item getItemFromIngot(Item ingot) {
        if (ingot == Items.COPPER_INGOT)    return ModItems.COPPER_CLEAVER;
        if (ingot == Items.IRON_INGOT)      return ModItems.IRON_CLEAVER;
        if (ingot == Items.GOLD_INGOT)      return ModItems.GOLDEN_CLEAVER;
        if (ingot == Items.DIAMOND)         return ModItems.DIAMOND_CLEAVER;
        return Items.AIR;
    }
    private static TagKey<Item> getTagFromIngot(Item ingot) {
        if (ingot == Items.COPPER_INGOT)    return ConventionalItemTags.COPPER_INGOTS;
        if (ingot == Items.IRON_INGOT)      return ConventionalItemTags.IRON_INGOTS;
        if (ingot == Items.GOLD_INGOT)      return ConventionalItemTags.GOLD_INGOTS;
        if (ingot == Items.DIAMOND)         return ConventionalItemTags.DIAMOND_GEMS;
        return null;
    }

    @Override
    public String getName() {
        return ThiccFarming.MOD_ID + " Recipes";
    }
}
