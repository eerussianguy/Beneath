package com.eerussianguy.beneath.providers;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import com.eerussianguy.beneath.Accessors;
import com.eerussianguy.beneath.Beneath;
import com.eerussianguy.beneath.common.blocks.BeneathBlocks;
import com.eerussianguy.beneath.common.blocks.Stem;
import com.google.common.base.Preconditions;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.PackType;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagBuilder;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.DecorationBlockHolder;
import net.dries007.tfc.common.blocks.wood.Wood;
import net.dries007.tfc.util.registry.IdHolder;

import static com.eerussianguy.beneath.common.blocks.BeneathBlockTags.*;

public class BuiltinBlockTags extends TagsProvider<Block> implements Accessors
{
    private final ExistingFileHelper.IResourceType resourceType;

    public BuiltinBlockTags(GatherDataEvent event, CompletableFuture<HolderLookup.Provider> lookup)
    {
        super(event.getGenerator().getPackOutput(), Registries.BLOCK, lookup, Beneath.MOD_ID, event.getExistingFileHelper());
        this.resourceType = new ExistingFileHelper.ResourceType(PackType.SERVER_DATA, ".json", Registries.tagsDirPath(registryKey));
    }

    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        tag(BREAKS_SLOWLY).add(Blocks.NETHERRACK, Blocks.SOUL_SAND, Blocks.SOUL_SOIL, Blocks.MAGMA_BLOCK, Blocks.WARPED_NYLIUM, Blocks.CRIMSON_NYLIUM);
        tag(EVENT_REPLACEABLE).add(Blocks.NETHERRACK, Blocks.SOUL_SAND, Blocks.SOUL_SOIL, Blocks.MAGMA_BLOCK, Blocks.WARPED_NYLIUM, Blocks.CRIMSON_NYLIUM, Blocks.BLACKSTONE)
            .addTags(BlockTags.BASE_STONE_OVERWORLD, BlockTags.DIRT, TFCTags.Blocks.GRASS);
        tag(HELLFORGE_INSULATION).add(BeneathBlocks.HELLBRICKS);
        tag(NETHER_BUSH_PLANTABLE_ON)
            .addTag(BlockTags.BASE_STONE_NETHER)
            .add(Blocks.SOUL_SOIL, Blocks.SOUL_SAND, BeneathBlocks.SOUL_FARMLAND.get(), BeneathBlocks.SOUL_CLAY.get(), Blocks.CRIMSON_NYLIUM, Blocks.WARPED_NYLIUM);
        tag(MUSHROOMS).add(BeneathBlocks.MUSHROOMS);
        tag(NETHER_BRICKS).add(Blocks.NETHER_BRICKS, Blocks.RED_NETHER_BRICKS);
        tag(NETHER_BRICK_DECOR)
            .add(Blocks.NETHER_BRICK_FENCE, Blocks.NETHER_BRICK_SLAB, Blocks.NETHER_BRICK_STAIRS, Blocks.NETHER_BRICK_WALL)
            .add(Blocks.RED_NETHER_BRICK_SLAB, Blocks.RED_NETHER_BRICK_STAIRS, Blocks.RED_NETHER_BRICK_WALL);
        tag(BLACKSTONE).add(Blocks.BLACKSTONE, Blocks.POLISHED_BLACKSTONE, Blocks.CHISELED_POLISHED_BLACKSTONE, Blocks.POLISHED_BLACKSTONE_BRICKS, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS, Blocks.GILDED_BLACKSTONE);
        tag(BLACKSTONE_DECOR).add(Blocks.BLACKSTONE_SLAB, Blocks.BLACKSTONE_STAIRS, Blocks.BLACKSTONE_WALL, Blocks.POLISHED_BLACKSTONE_SLAB, Blocks.POLISHED_BLACKSTONE_STAIRS, Blocks.POLISHED_BLACKSTONE_WALL, Blocks.POLISHED_BLACKSTONE_BRICK_SLAB, Blocks.POLISHED_BLACKSTONE_BRICK_STAIRS, Blocks.POLISHED_BLACKSTONE_BRICK_WALL);

        tag(TFCTags.Blocks.AQUEDUCTS).add(BeneathBlocks.BLACKSTONE_AQUEDUCT);
        tag(TFCTags.Blocks.BREAKS_WHEN_ISOLATED).add(Blocks.BASALT, Blocks.BLACKSTONE, Blocks.NETHERRACK, BeneathBlocks.CRACKRACK.get(), Blocks.CRIMSON_NYLIUM, Blocks.WARPED_NYLIUM);
        tag(TFCTags.Blocks.TREE_GROWS_ON).add(Blocks.CRIMSON_NYLIUM, Blocks.WARPED_NYLIUM, Blocks.NETHERRACK);
        tag(TFCTags.Blocks.PROSPECTABLE).add2(BeneathBlocks.GRADED_ORES).add(BeneathBlocks.MINERALS).add(Blocks.NETHER_QUARTZ_ORE);
        tag(TFCTags.Blocks.CAN_BE_SNOW_PILED).add(BeneathBlocks.BLACKSTONE_PEBBLE, BeneathBlocks.NETHER_PEBBLE);
        tag(TFCTags.Blocks.CAN_TRIGGER_COLLAPSE).addTags(NETHER_BRICKS, NETHER_BRICK_DECOR, BLACKSTONE, BLACKSTONE_DECOR)
            .add(BeneathBlocks.CRACKRACK)
            .add(Blocks.GLOWSTONE, Blocks.BASALT, Blocks.BLACKSTONE, Blocks.GILDED_BLACKSTONE);
        tag(TFCTags.Blocks.CAN_START_COLLAPSE).addTags(NETHER_BRICKS, BLACKSTONE)
            .add(BeneathBlocks.CRACKRACK)
            .add(Blocks.GLOWSTONE, Blocks.BASALT, Blocks.BLACKSTONE, Blocks.GILDED_BLACKSTONE);
        tag(TFCTags.Blocks.CAN_COLLAPSE)
            .add(BeneathBlocks.HAUNTED_SPIKE, BeneathBlocks.GLOWSTONE_SPIKE)
            .add(BeneathBlocks.CRACKRACK)
            .add(Blocks.GLOWSTONE, Blocks.BASALT, Blocks.BLACKSTONE, Blocks.GILDED_BLACKSTONE);
        tag(TFCTags.Blocks.CAN_LANDSLIDE)
            .add(BeneathBlocks.COBBLERACK, BeneathBlocks.FUNGAL_COBBLERACK, BeneathBlocks.SOUL_CLAY, BeneathBlocks.SOUL_FARMLAND);

        tag(BlockTags.STONE_BRICKS).add(BeneathBlocks.HELLBRICKS);
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .add(BeneathBlocks.BLACKSTONE_AQUEDUCT, BeneathBlocks.COBBLERACK, BeneathBlocks.FUNGAL_COBBLERACK, BeneathBlocks.HELLBRICKS)
            .add2(BeneathBlocks.GRADED_ORES).add(BeneathBlocks.MINERALS).add(BeneathBlocks.SLIMED_NETHERRACK)
            .add(BeneathBlocks.GLOWSTONE_SPIKE, BeneathBlocks.HAUNTED_SPIKE, BeneathBlocks.CRACKRACK)
            .add(BeneathBlocks.GLOWSTONE_ROPE_ANCHOR, BeneathBlocks.HAUNTED_ROPE_ANCHOR);
        tag(BlockTags.MINEABLE_WITH_SHOVEL)
            .add(BeneathBlocks.CURSECOAL_PILE, BeneathBlocks.HELLFORGE, BeneathBlocks.SOUL_FARMLAND, BeneathBlocks.SOUL_CLAY, BeneathBlocks.SULFUR);
        tag(BlockTags.MINEABLE_WITH_HOE)
            .add(BeneathBlocks.WARPED_THATCH, BeneathBlocks.CRIMSON_THATCH).add(BeneathBlocks.CROPS)
            .add(BeneathBlocks.MUSHROOMS);
        tag(BlockTags.BASE_STONE_NETHER).add(BeneathBlocks.CRACKRACK);
        tag(BlockTags.FEATURES_CANNOT_REPLACE).addOnly2(BeneathBlocks.WOODS, type -> type == Wood.BlockType.CHEST || type == Wood.BlockType.TRAPPED_CHEST);
        tag(BlockTags.LAVA_POOL_STONE_CANNOT_REPLACE).addOnly2(BeneathBlocks.WOODS, type -> type == Wood.BlockType.CHEST || type == Wood.BlockType.TRAPPED_CHEST);

        tag(Tags.Blocks.COBBLESTONES).add(BeneathBlocks.COBBLERACK);
        tag(Tags.Blocks.COBBLESTONES_MOSSY).add(BeneathBlocks.FUNGAL_COBBLERACK);

        // Woods
        tag(BlockTags.PLANKS).add(BeneathBlocks.WOODS, Wood.BlockType.PLANKS);
        tag(BlockTags.WOODEN_BUTTONS).add(BeneathBlocks.WOODS, Wood.BlockType.BUTTON);
        tag(BlockTags.WOODEN_DOORS).add(BeneathBlocks.WOODS, Wood.BlockType.DOOR);
        tag(BlockTags.WOODEN_STAIRS).add(BeneathBlocks.WOODS, Wood.BlockType.STAIRS);
        tag(BlockTags.WOODEN_SLABS).add(BeneathBlocks.WOODS, Wood.BlockType.SLAB);
        tag(BlockTags.WOODEN_FENCES)
            .add(BeneathBlocks.WOODS, Wood.BlockType.FENCE)
            .add(BeneathBlocks.WOODS, Wood.BlockType.LOG_FENCE);
        tag(BlockTags.WOODEN_PRESSURE_PLATES).add(BeneathBlocks.WOODS, Wood.BlockType.PRESSURE_PLATE);
        tag(BlockTags.WOODEN_TRAPDOORS).add(BeneathBlocks.WOODS, Wood.BlockType.TRAPDOOR);
        tag(BlockTags.SAPLINGS).add(BeneathBlocks.WOODS, Wood.BlockType.SAPLING);
        tag(BlockTags.FLOWER_POTS).add(BeneathBlocks.WOODS, Wood.BlockType.POTTED_SAPLING);
        tag(BlockTags.LOGS_THAT_BURN).addTags(CRIMSON_LOGS, WARPED_LOGS);
        tag(BlockTags.LEAVES).add(BeneathBlocks.WOODS, Wood.BlockType.LEAVES);
        tag(BlockTags.STANDING_SIGNS).add(BeneathBlocks.WOODS, Wood.BlockType.SIGN);
        tag(BlockTags.WALL_SIGNS).add(BeneathBlocks.WOODS, Wood.BlockType.WALL_SIGN);
        tag(BlockTags.CEILING_HANGING_SIGNS).add2(BeneathBlocks.CEILING_HANGING_SIGNS);
        tag(BlockTags.WALL_HANGING_SIGNS).add2(BeneathBlocks.WALL_HANGING_SIGNS);
        tag(BlockTags.FENCE_GATES).add(BeneathBlocks.WOODS, Wood.BlockType.FENCE_GATE);
        tag(BlockTags.MINEABLE_WITH_AXE)
            .addOnly2(BeneathBlocks.WOODS, k -> k != Wood.BlockType.LEAVES && k != Wood.BlockType.SAPLING && k != Wood.BlockType.POTTED_SAPLING && k != Wood.BlockType.FALLEN_LEAVES);
        tag(BlockTags.MINEABLE_WITH_HOE)
            .add(BeneathBlocks.WOODS, Wood.BlockType.LEAVES)
            .add(BeneathBlocks.WOODS, Wood.BlockType.FALLEN_LEAVES)
            .add(BeneathBlocks.WOODS, Wood.BlockType.SAPLING)
            .add2(BeneathBlocks.WALL_HANGING_SIGNS)
            .add2(BeneathBlocks.CEILING_HANGING_SIGNS);

        tag(Tags.Blocks.CHESTS_WOODEN)
            .add(BeneathBlocks.WOODS, Wood.BlockType.CHEST)
            .add(BeneathBlocks.WOODS, Wood.BlockType.TRAPPED_CHEST);
        tag(Tags.Blocks.CHESTS_TRAPPED).add(BeneathBlocks.WOODS, Wood.BlockType.TRAPPED_CHEST);
        tag(Tags.Blocks.FENCE_GATES_WOODEN).add(BeneathBlocks.WOODS, Wood.BlockType.FENCE_GATE);
        tag(Tags.Blocks.PLAYER_WORKSTATIONS_CRAFTING_TABLES).add(BeneathBlocks.WOODS, Wood.BlockType.WORKBENCH);

        makeStandardLogTag(Stem.CRIMSON, CRIMSON_LOGS);
        makeStandardLogTag(Stem.WARPED, WARPED_LOGS);
        tag(TFCTags.Blocks.FALLEN_LEAVES).add(BeneathBlocks.WOODS, Wood.BlockType.FALLEN_LEAVES);
        tag(TFCTags.Blocks.WORKBENCHES).add(BeneathBlocks.WOODS, Wood.BlockType.WORKBENCH);
        tag(TFCTags.Blocks.SUPPORT_BEAMS)
            .add(BeneathBlocks.WOODS, Wood.BlockType.HORIZONTAL_SUPPORT)
            .add(BeneathBlocks.WOODS, Wood.BlockType.VERTICAL_SUPPORT);
        tag(TFCTags.Blocks.CAN_BE_SNOW_PILED).add(BeneathBlocks.WOODS, Wood.BlockType.TWIG);
        tag(TFCTags.Blocks.CLOCK_READABLE).add(BeneathBlocks.WOODS, Wood.BlockType.BARREL);
    }

    private void makeStandardLogTag(Stem logType, TagKey<Block> blockTag)
    {
        tag(blockTag)
            .add(logType.getBlock(Wood.BlockType.LOG).get())
            .add(logType.getBlock(Wood.BlockType.WOOD).get())
            .add(logType.getBlock(Wood.BlockType.STRIPPED_LOG).get())
            .add(logType.getBlock(Wood.BlockType.STRIPPED_WOOD).get());
    }

    @Override
    protected BlockTagAppender tag(TagKey<Block> tag)
    {
        return new BlockTagAppender(getOrCreateRawBuilder(tag));
    }

    @Override
    protected TagBuilder getOrCreateRawBuilder(TagKey<Block> tag)
    {
        if (existingFileHelper != null) existingFileHelper.trackGenerated(tag.location(), resourceType);
        return this.builders.computeIfAbsent(tag.location(), key -> new TagBuilder()
        {
            @Override
            public TagBuilder add(TagEntry entry)
            {
                Preconditions.checkArgument(!entry.getId().equals(BuiltInRegistries.BLOCK.getDefaultKey()), "Adding air to block tag");
                return super.add(entry);
            }
        });
    }

    @SuppressWarnings("UnusedReturnValue")
    static class BlockTagAppender extends TagAppender<Block> implements Accessors
    {
        BlockTagAppender(TagBuilder builder)
        {
            super(builder);
        }

        BlockTagAppender add(Block... blocks)
        {
            for (Block block : blocks) add(key(block));
            return this;
        }

        BlockTagAppender add(Stream<? extends Supplier<? extends Block>> blocks)
        {
            blocks.forEach(b -> add(key(b.get())));
            return this;
        }

        @SafeVarargs
        final <T extends IdHolder<? extends Block>> BlockTagAppender add(T... blocks)
        {
            return add(Arrays.stream(blocks));
        }

        /**
         * Adds every TFC-added block matching the given predicate
         */
        BlockTagAppender addEveryBeneath(Predicate<Block> predicate)
        {
            return add(BeneathBlocks.BLOCKS.getEntries().stream().filter(e -> predicate.test(e.get())));
        }

        BlockTagAppender add(Map<?, ? extends IdHolder<? extends Block>> blocks)
        {
            blocks.values().forEach(this::add);
            return this;
        }

        BlockTagAppender add2(Map<?, ? extends Map<?, ? extends IdHolder<? extends Block>>> blocks)
        {
            blocks.values().forEach(m -> m.values().forEach(this::add));
            return this;
        }

        <V> BlockTagAppender add2(Map<?, ? extends Map<?, V>> blocks, Function<V, ? extends IdHolder<? extends Block>> ap)
        {
            blocks.values().forEach(m -> m.values().forEach(v -> add(ap.apply(v))));
            return this;
        }

        BlockTagAppender add3(Map<?, ? extends Map<?, ? extends Map<?, ? extends IdHolder<? extends Block>>>> blocks)
        {
            blocks.values().forEach(m1 -> m1.values().forEach(m2 -> m2.values().forEach(this::add)));
            return this;
        }

        BlockTagAppender addAll(Map<?, DecorationBlockHolder> blocks)
        {
            blocks.values().forEach(h -> add(h.slab(), h.stair(), h.wall()));
            return this;
        }

        BlockTagAppender addAll(DecorationBlockHolder blocks)
        {
            add(blocks.slab(), blocks.stair(), blocks.wall());
            return this;
        }

        BlockTagAppender addAll2(Map<?, ? extends Map<?, DecorationBlockHolder>> blocks)
        {
            blocks.values().forEach(m -> m.values().forEach(h -> add(h.slab(), h.stair(), h.wall())));
            return this;
        }

        <T1, T2, V extends IdHolder<? extends Block>> BlockTagAppender add(Map<T1, Map<T2, V>> blocks, T2 key)
        {
            return add(pivot(blocks, key));
        }

        <T, V extends IdHolder<? extends Block>> BlockTagAppender addOnly(Map<T, V> blocks, Predicate<T> key)
        {
            blocks.forEach((k, v) -> {if (key.test(k)) add(v);});
            return this;
        }

        <T1, T2, V extends IdHolder<? extends Block>> BlockTagAppender addOnly2(Map<T1, Map<T2, V>> blocks, Predicate<T2> key)
        {
            blocks.values().forEach(m -> addOnly(m, key));
            return this;
        }

        @SafeVarargs
        @SuppressWarnings("unchecked")
        final <K> BlockTagAppender addTags(Function<K, TagKey<Block>> apply, K... values)
        {
            return addTags(Arrays.stream(values).map(apply).toArray(TagKey[]::new));
        }

        @Override
        public BlockTagAppender addTag(TagKey<Block> tag)
        {
            return (BlockTagAppender) super.addTag(tag);
        }

        @Override
        @SafeVarargs
        public final BlockTagAppender addTags(TagKey<Block>... values)
        {
            return (BlockTagAppender) super.addTags(values);
        }

        BlockTagAppender remove(Block... blocks)
        {
            for (Block block : blocks) remove(key(block));
            return this;
        }

        private ResourceKey<Block> key(Block block)
        {
            return BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow();
        }
    }
}
