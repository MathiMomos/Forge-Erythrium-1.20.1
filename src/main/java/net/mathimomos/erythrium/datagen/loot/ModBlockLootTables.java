package net.mathimomos.erythrium.datagen.loot;

import net.mathimomos.erythrium.block.ModBlocks;
import net.mathimomos.erythrium.item.ModItems;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

public class ModBlockLootTables extends BlockLootSubProvider {
    public ModBlockLootTables() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        this.dropSelf(ModBlocks.ERYTHRIUM_BLOCK.get());
        this.dropSelf(ModBlocks.ERYTHRIUM_TESSERA_BLOCK.get());
        this.dropSelf(ModBlocks.CHISELED_ERYTHRIUM_BLOCK.get());
        this.dropSelf(ModBlocks.ERYTHRIUM_TILES_BLOCK.get());
        this.dropSelf(ModBlocks.REDDISH_DEEPSLATE_BLOCK.get());
        this.dropSelf(ModBlocks.REDDISH_DEEPSLATE_TILES_BLOCK.get());

        this.add(ModBlocks.ERYTHRIUM_ORE.get(),
                block -> createOreDrop(ModBlocks.ERYTHRIUM_ORE.get(), ModItems.ERYTHRIUM.get()));
        this.add(ModBlocks.DEEPSLATE_ERYTHRIUM_ORE.get(),
                block -> createOreDrop(ModBlocks.DEEPSLATE_ERYTHRIUM_ORE.get(), ModItems.ERYTHRIUM.get()));

        this.dropSelf(ModBlocks.TOMATHI_BLOCK.get());
    }

    protected LootTable.Builder createMoreThanOneOreDrops(Block pBlock, Item pItem, float min, float max) {
        return createSilkTouchDispatchTable(pBlock,
                this.applyExplosionDecay(pBlock,
                LootItem.lootTableItem(pItem)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max)))
                        .apply(ApplyBonusCount.addOreBonusCount(Enchantments.BLOCK_FORTUNE))));
    }


    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }
}
