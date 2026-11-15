package net.quedoom.thicc_farming.mixin;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.quedoom.thicc_farming.block.thicc_crops.ThickableBeetrootBlock;
import net.quedoom.thicc_farming.block.thicc_crops.ThickableCarrotBlock;
import net.quedoom.thicc_farming.block.thicc_crops.ThickablePotatoBlock;
import net.quedoom.thicc_farming.block.thicc_farming.EighthsDrinkableBlock;
import net.quedoom.thicc_farming.block.thicc_farming.RotateableEighthsEatableBlock;
import net.quedoom.thicc_farming.block.thicc_farming.ShearableEightsEatableBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Function;

@Mixin(Blocks.class)
public class RegisterBlockMixin {
    @Inject(
            method = "register(Lnet/minecraft/resources/ResourceKey;Ljava/util/function/Function;Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)Lnet/minecraft/world/level/block/Block;",
            at = @At(value = "HEAD"),
            cancellable = true)

    private static void register(ResourceKey<Block> id, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties, CallbackInfoReturnable<Block> cir) {
        String name = id.toString();
        String path = id.identifier().getPath();

        reRegister(name.contains("potatoes"), id, cir, ThickablePotatoBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY));
        reRegister(name.contains("carrots"), id, cir, ThickableCarrotBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY));
        reRegister(name.contains("beetroots"), id, cir, ThickableBeetrootBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY));

        if ((name.contains("melon") || name.contains("pumpkin")) && !name.contains("stem")) {
            if (name.contains("pumpkin")) {
                if (name.contains("carved")) {
                    // carved pumpkin
                    BlockBehaviour.Properties customProperty = properties.noOcclusion().strength(-1);
                    Function<BlockBehaviour.Properties, Block> newFactory = RotateableEighthsEatableBlock::new;
                    Block block = newFactory.apply(customProperty.setId(id));
                    cir.setReturnValue(Registry.register(BuiltInRegistries.BLOCK, id, block));
                } else {
                    // pumpkin
                    BlockBehaviour.Properties customProperty = properties.noOcclusion().strength(-1);
                    Function<BlockBehaviour.Properties, Block> newFactory = p -> new ShearableEightsEatableBlock("minecraft:pumpkin_seeds", Blocks.CARVED_PUMPKIN, p);
                    Block block = newFactory.apply(customProperty.setId(id));
                    cir.setReturnValue(Registry.register(BuiltInRegistries.BLOCK, id, block));
                }
            } else {
                // melon
                BlockBehaviour.Properties customProperty = properties.noOcclusion().strength(-1);
                Function<BlockBehaviour.Properties, Block> newFactory = p -> new EighthsDrinkableBlock("minecraft:melon_slice",1, 0, 3, 0.5f, p);
                Block block = newFactory.apply(customProperty.setId(id));
                cir.setReturnValue(Registry.register(BuiltInRegistries.BLOCK, id, block));
            }
        }

    }

    @Unique
    private static String string(String string) {
        return "ResourceKey[minecraft:item / minecraft:" + string + "]";
    }

    @Unique
    private static void reRegister(boolean shouldReRegisterForThisBlock, ResourceKey<Block> key, CallbackInfoReturnable<Block> cir, Function<BlockBehaviour.Properties, Block> newFactory, BlockBehaviour.Properties properties) {
        if (shouldReRegisterForThisBlock) {
            Block block = newFactory.apply(properties.setId(key));
            cir.setReturnValue(Registry.register(BuiltInRegistries.BLOCK, key, block));
        }
    }
}