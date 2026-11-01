package net.quedoom.thicc_farming.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.advancements.*;
import net.minecraft.advancements.criterion.InventoryChangeTrigger;
import net.minecraft.advancements.criterion.ItemPredicate;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.advancements.packs.VanillaAdvancementProvider;
import net.minecraft.data.advancements.packs.VanillaHusbandryAdvancements;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.quedoom.quet.datagen.advancement.QTAdvancement;
import net.quedoom.quet.datagen.advancement.QTAdvancementHolderConsumer;
import net.quedoom.quet.datagen.advancement.QueTAdvancementProvider;
import net.quedoom.thicc_farming.ThiccFarming;
import net.quedoom.thicc_farming.init.ModItems;
import net.quedoom.thicc_farming.init.ModTags;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ThiccAdvancements extends QueTAdvancementProvider {
    public ThiccAdvancements(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    protected String namespace() {
        return ThiccFarming.MOD_ID;
    }

    @Override
    public void generateAdvancements(HolderLookup.Provider registryLookup, Consumer<AdvancementHolder> consumer, QTAdvancementHolderConsumer qtConsumer) {
        HolderGetter<Item> items = registryLookup.lookupOrThrow(Registries.ITEM);

        AdvancementHolder getCleaver = Advancement.Builder.advancement().parent(Identifier.withDefaultNamespace("husbandry/plant_seed")).display(
                ModItems.IRON_CLEAVER,
                ThiccFarming.translatable("advancementTitle", "get_cleaver"),
                ThiccFarming.translatable("advancementDescription", "get_cleaver"),
                null, AdvancementType.TASK, true, true, false
        ).addCriterion("have_cleaver", InventoryChangeTrigger.TriggerInstance.hasItems(
                ItemPredicate.Builder.item().of(items, ModTags.Items.CLEAVERS)))
                .save(consumer, "husbandry/get_cleaver");
        AdvancementHolder getNetheriteCleaver = Advancement.Builder.advancement().parent(Identifier.withDefaultNamespace("husbandry/obtain_netherite_hoe")).display(
                ModItems.NETHERITE_CLEAVER,
                ThiccFarming.translatable("advancementTitle", "get_netherite_cleaver"),
                ThiccFarming.translatable("advancementDescription", "get_netherite_cleaver"),
                null, AdvancementType.CHALLENGE, true, true, true
        ).addCriterion("have_netherite_cleaver", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.NETHERITE_CLEAVER))
                .save(consumer, "husbandry/get_netherite_cleaver");
    }
}
