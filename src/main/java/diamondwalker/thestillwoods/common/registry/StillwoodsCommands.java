package diamondwalker.thestillwoods.common.registry;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import diamondwalker.thestillwoods.TheStillwoods;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber(modid = TheStillwoods.MODID)
public class StillwoodsCommands {
    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(buildCosmeticCommand());
    }

    private static LiteralArgumentBuilder<CommandSourceStack> buildCosmeticCommand() {
        return Commands.literal("teleportToDim")
                .executes(commandContext -> {
                            ServerPlayer sender = commandContext.getSource().getPlayer();
                            MinecraftServer minecraftserver = sender.level().getServer();
                            ResourceKey<Level> resourcekey = sender.level().dimension() == StillwoodsDimensions.STILLWOODS_LEVEL_KEY ?
                                        Level.OVERWORLD : StillwoodsDimensions.STILLWOODS_LEVEL_KEY;

                            ServerLevel portalDimension = minecraftserver.getLevel(resourcekey);
                            if (portalDimension != null && !sender.isPassenger()) {
                                sender.teleportTo(portalDimension, sender.getX(), sender.getY(), sender.getZ(), sender.getYRot(), sender.getXRot());
                            }

                            return 0;
                        }
                    );
    }
}
