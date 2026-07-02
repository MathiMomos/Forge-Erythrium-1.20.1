package net.mathimomos.erythrium.item;

import net.mathimomos.erythrium.Erythrium;
import net.mathimomos.erythrium.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Erythrium.MOD_ID);

    public static final RegistryObject<CreativeModeTab> ERYTHRIUM_TAB = CREATIVE_MODE_TABS.register("erythrium_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.ERYTHRIUM.get()))
                    .title(Component.translatable("erythrium.erythrium_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.ERYTHRIUM.get());
                        pOutput.accept(ModItems.ERYTHRIUM_TESSERA.get());

                        pOutput.accept(ModItems.ERYTHRIUM_SWORD.get());
                        pOutput.accept(ModItems.ERYTHRIUM_PICKAXE.get());
                        pOutput.accept(ModItems.ERYTHRIUM_AXE.get());
                        pOutput.accept(ModItems.ERYTHRIUM_SHOVEL.get());
                        pOutput.accept(ModItems.ERYTHRIUM_HOE.get());

                        pOutput.accept(ModItems.GLITTERMEAT.get());

                        pOutput.accept(ModItems.ERYTHRIUM_CROWN.get());
                        pOutput.accept(ModItems.ERYTHRIUM_CHESTPLATE.get());
                        pOutput.accept(ModItems.ERYTHRIUM_LEGGINGS.get());
                        pOutput.accept(ModItems.ERYTHRIUM_BOOTS.get());

                        pOutput.accept(ModItems.ERYTHRIUM_UPGRADE_SMITHING_TEMPLATE.get());

                        pOutput.accept(ModItems.TOMATHI.get());
                        pOutput.accept(ModItems.OINKBALLS.get());
                        pOutput.accept(ModItems.GUST_MUSIC_DISC.get());

                        pOutput.accept(ModItems.TOMATHI_SPAWN_EGG.get());
                        pOutput.accept(ModItems.LONG_TOMATHI_SPAWN_EGG.get());
                        pOutput.accept(ModItems.GREEN_TOMATHI_SPAWN_EGG.get());
                        pOutput.accept(ModItems.HEAVY_TOMATHI_SPAWN_EGG.get());

                        pOutput.accept(ModBlocks.ERYTHRIUM_ORE.get());
                        pOutput.accept(ModBlocks.DEEPSLATE_ERYTHRIUM_ORE.get());

                        pOutput.accept(ModBlocks.ERYTHRIUM_BLOCK.get());
                        pOutput.accept(ModBlocks.ERYTHRIUM_TESSERA_BLOCK.get());

                        pOutput.accept(ModBlocks.ERYTHRIUM_TILES_BLOCK.get());
                        pOutput.accept(ModBlocks.REDDISH_DEEPSLATE_BLOCK.get());
                        pOutput.accept(ModBlocks.REDDISH_DEEPSLATE_TILES_BLOCK.get());
                        pOutput.accept(ModBlocks.CHISELED_ERYTHRIUM_BLOCK.get());

                        pOutput.accept(ModBlocks.TOMATHI_BLOCK.get());

                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
