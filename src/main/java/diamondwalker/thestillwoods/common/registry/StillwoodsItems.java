package diamondwalker.thestillwoods.common.registry;

import diamondwalker.thestillwoods.TheStillwoods;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class StillwoodsItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TheStillwoods.MODID);

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
