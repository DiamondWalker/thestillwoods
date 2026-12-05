package diamondwalker.thestillwoods.common.registry;

import diamondwalker.thestillwoods.TheStillwoods;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class StillwoodsBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(TheStillwoods.MODID);

    public static final DeferredBlock<Block> STILLWOODS_GRASS = BLOCKS.registerSimpleBlock("stillwoods_grass", BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(1.5F, 6.0F));
    public static final DeferredBlock<Block> STILLWOODS_DIRT = BLOCKS.registerSimpleBlock("stillwoods_dirt", BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(1.5F, 6.0F));
    public static final DeferredBlock<Block> STILLWOODS_STONE = BLOCKS.registerSimpleBlock("stillwoods_stone", BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(1.5F, 6.0F));

    public static final DeferredItem<BlockItem> STILLWOODS_GRASS_ITEM = StillwoodsItems.ITEMS.registerSimpleBlockItem("stillwoods_grass", STILLWOODS_GRASS);
    public static final DeferredItem<BlockItem> STILLWOODS_DIRT_ITEM = StillwoodsItems.ITEMS.registerSimpleBlockItem("stillwoods_dirt", STILLWOODS_DIRT);
    public static final DeferredItem<BlockItem> STILLWOODS_STONE_ITEM = StillwoodsItems.ITEMS.registerSimpleBlockItem("stillwoods_stone", STILLWOODS_STONE);

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
