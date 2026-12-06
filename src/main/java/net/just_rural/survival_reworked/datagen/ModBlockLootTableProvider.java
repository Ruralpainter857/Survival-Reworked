package net.just_rural.survival_reworked.datagen;

import net.just_rural.survival_reworked.registries.BlockRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    protected ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() { // Don't touch this. It works. Somehow.
        //dropSelf(BlockRegistry.ASPHALTE_BLOCK.get());



        /*this.add(ModBlocks.ROSE.get(), block -> this.applyExplosionDecay(
                block, LootTable.lootTable().withPool(LootPool.lootPool().when(
                                LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.ROSE.get()))
                        .add(LootItem.lootTableItem(ModItems.ROSE_SEEDS))
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 1.0F))))));*/
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return BlockRegistry.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }


}

