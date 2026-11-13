package diamondwalker.thestillwoods.datagen;

import diamondwalker.thestillwoods.TheStillwoods;
import diamondwalker.thestillwoods.common.registry.StillwoodsBiomes;
import diamondwalker.thestillwoods.common.registry.StillwoodsDimensions;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class StillwoodsWorldgenProvider extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.DIMENSION_TYPE, StillwoodsDimensions::bootstrapType)
            .add(Registries.LEVEL_STEM, StillwoodsDimensions::bootstrapStem)
            .add(Registries.BIOME, StillwoodsBiomes::bootstrap);


    public StillwoodsWorldgenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(TheStillwoods.MODID));
    }
}
