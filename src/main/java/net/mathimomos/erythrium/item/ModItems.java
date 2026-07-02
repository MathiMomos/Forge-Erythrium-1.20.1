package net.mathimomos.erythrium.item;

import net.mathimomos.erythrium.Erythrium;
import net.mathimomos.erythrium.entity.ModEntities;
import net.mathimomos.erythrium.sound.ModSounds;
import net.mathimomos.erythrium.util.ModToolTiers;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Erythrium.MOD_ID);

    public static final RegistryObject<Item> ERYTHRIUM = ITEMS.register("erythrium",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ERYTHRIUM_TESSERA = ITEMS.register("erythrium_tessera",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ERYTHRIUM_SWORD = ITEMS.register("erythrium_sword",
            () -> new SwordItem(ModToolTiers.ERYTHRIUM, 6, -2.4F, new Item.Properties()));
    public static final RegistryObject<Item> ERYTHRIUM_PICKAXE = ITEMS.register("erythrium_pickaxe",
            () -> new PickaxeItem(ModToolTiers.ERYTHRIUM, 4, -2.8F, new Item.Properties()));
    public static final RegistryObject<Item> ERYTHRIUM_AXE = ITEMS.register("erythrium_axe",
            () -> new AxeItem(ModToolTiers.ERYTHRIUM, 8, -3F, new Item.Properties()));
    public static final RegistryObject<Item> ERYTHRIUM_SHOVEL = ITEMS.register("erythrium_shovel",
            () -> new ShovelItem(ModToolTiers.ERYTHRIUM, 4.5f, -3F, new Item.Properties()));
    public static final RegistryObject<Item> ERYTHRIUM_HOE = ITEMS.register("erythrium_hoe",
            () -> new HoeItem(ModToolTiers.ERYTHRIUM, 0, 0F, new Item.Properties()));

    public static final RegistryObject<Item> TOMATHI = ITEMS.register("tomathi",
            () -> new Item(new Item.Properties().food(ModFoods.TOMATHI)));
    public static final RegistryObject<Item> GLITTERMEAT = ITEMS.register("glittermeat",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(ModFoods.GLITTERMEAT)));
    public static final RegistryObject<Item> OINKBALLS = ITEMS.register("oinkballs",
            () -> new Item(new Item.Properties().food(ModFoods.OINKBALLS)));

    public static final RegistryObject<Item> ERYTHRIUM_CROWN = ITEMS.register("erythrium_crown",
            () -> new ArmorItem(ModArmorMaterials.ERYTHRIUM, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> ERYTHRIUM_CHESTPLATE = ITEMS.register("erythrium_chestplate",
                () -> new ArmorItem(ModArmorMaterials.ERYTHRIUM, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> ERYTHRIUM_LEGGINGS = ITEMS.register("erythrium_leggings",
                () -> new ArmorItem(ModArmorMaterials.ERYTHRIUM, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> ERYTHRIUM_BOOTS = ITEMS.register("erythrium_boots",
                () -> new ArmorItem(ModArmorMaterials.ERYTHRIUM, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> ERYTHRIUM_UPGRADE_SMITHING_TEMPLATE = ITEMS.register("erythrium_upgrade_smithing_template",
                () -> new SmithingTemplateItem(
                        Component.translatable("item.erythrium_upgrade_smithing_template.aplies_to"),
                        Component.translatable("item.erythrium_upgrade_smithing_template.ingredients"),
                        Component.translatable("item.erythrium_upgrade_smithing_template.upgrade_description"),
                        Component.translatable("item.erythrium_upgrade_smithing_template.base_slot_description"),
                        Component.translatable("item.erythrium_upgrade_smithing_template.additions_slot_description"),
                        List.of(new ResourceLocation("item/empty_armor_slot_helmet"),
                                new ResourceLocation("item/empty_armor_slot_chestplate"),
                                new ResourceLocation("item/empty_armor_slot_leggings"),
                                new ResourceLocation("item/empty_armor_slot_boots")),
                        List.of(new ResourceLocation(Erythrium.MOD_ID,"item/empty_slot_erythrium"))
                        ));

    public static final RegistryObject<Item> TOMATHI_SPAWN_EGG = ITEMS.register("tomathi_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.TOMATHI_BASE, 0xD63347, 0x09B167, new Item.Properties()));

    public static final RegistryObject<Item> LONG_TOMATHI_SPAWN_EGG = ITEMS.register("long_tomathi_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.TOMATHI_LONG, 0xD63347, 0x09B167, new Item.Properties()));

    public static final RegistryObject<Item> GREEN_TOMATHI_SPAWN_EGG = ITEMS.register("green_tomathi_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.TOMATHI_GREEN, 0x86B838, 0x09B167, new Item.Properties()));

    public static final RegistryObject<Item> HEAVY_TOMATHI_SPAWN_EGG = ITEMS.register("heavy_tomathi_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.TOMATHI_BIG, 0x09B167, 0xD63347, new Item.Properties()));

    public static final RegistryObject<Item> GUST_MUSIC_DISC = ITEMS.register("music_disc_gust",
            () -> new RecordItem(2, ModSounds.GUST, new Item.Properties().stacksTo(1), 1740));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
