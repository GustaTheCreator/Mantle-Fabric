package slimeknights.mantle.recipe.helper;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.fabricmc.fabric.api.recipe.v1.ingredient.CustomIngredient;
import io.github.fabricators_of_create.porting_lib.resources.crafting.IngredientType;
import net.minecraft.resources.ResourceLocation;
import slimeknights.mantle.data.loadable.record.RecordLoadable;

/**
 * Helper building the {@link IngredientType} pieces (codec + stream codec) for a custom ingredient from a {@link RecordLoadable}.
 * @param <T>  Custom ingredient type
 */
public record LoadableIngredientSerializer<T extends CustomIngredient>(RecordLoadable<T> loadable) {
  /** Builds a map codec bridging the loadable to the dynamic ops form vanilla expects */
  public MapCodec<T> mapCodec() {
    // custom ingredients do not need recipe context (no ID/SERIALIZER fields), so pass null for the context builder
    return new LoadableRecipeSerializer.LoadableMapCodec<>(loadable, null);
  }

  /** Builds a stream codec from the loadable */
  public StreamCodec<RegistryFriendlyByteBuf,T> streamCodec() {
    return StreamCodec.of((buf, val) -> loadable.encode(buf, val), buf -> loadable.decode(buf));
  }

  /** Builds the ingredient type for registration */
  public IngredientType<T> type(ResourceLocation id) {
    return new IngredientType<>(id, mapCodec(), streamCodec());
  }
}
