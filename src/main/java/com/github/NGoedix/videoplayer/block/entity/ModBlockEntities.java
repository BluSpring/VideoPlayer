package com.github.NGoedix.videoplayer.block.entity;

import com.github.NGoedix.videoplayer.Reference;
import com.github.NGoedix.videoplayer.block.ModBlocks;
import com.github.NGoedix.videoplayer.block.entity.custom.TVBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;


public class ModBlockEntities {
    public static final BlockEntityType<TVBlockEntity> TV_BLOCK_ENTITY = registerBlockEntity("radio_block_entity");
    public static final BlockEntityType<TVBlockEntity> RADIO_BLOCK_ENTITY = registerBlockEntity("tv_block_entity");
    // public static BlockEntityType<TVBlockEntity> HAND_RADIO_BLOCK_ENTITY;

    private static BlockEntityType<TVBlockEntity> registerBlockEntity(String name) {
        return Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, name),
            BlockEntityType.Builder.of(
                TVBlockEntity::new,
                ModBlocks.RADIO_BLOCK
            ).build()
        );
    }

    public static void registerAllBlockEntities() {
        // init
    }
}
