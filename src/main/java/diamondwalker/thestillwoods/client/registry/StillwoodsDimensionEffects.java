package diamondwalker.thestillwoods.client.registry;

import diamondwalker.thestillwoods.TheStillwoods;
import diamondwalker.thestillwoods.client.rendering.level.StillwoodsSpecialEffects;
import diamondwalker.thestillwoods.common.registry.StillwoodsDimensions;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent;

@EventBusSubscriber
public class StillwoodsDimensionEffects {
    @SubscribeEvent
    public static void registerEffects(RegisterDimensionSpecialEffectsEvent event) {
        event.register(StillwoodsDimensions.STILLWOODS_DIMENSION_EFFECTS, new StillwoodsSpecialEffects());
    }
}
