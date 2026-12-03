package slimeknights.mantle.recipe.condition;

import com.mojang.serialization.MapCodec;
import io.github.fabricators_of_create.porting_lib.resources.conditions.ICondition;
import io.github.fabricators_of_create.porting_lib.resources.conditions.PortingLibConditions;
import net.minecraft.core.Registry;
import slimeknights.mantle.Mantle;

/** Registers Mantle's custom recipe {@link ICondition} codecs */
@SuppressWarnings("unused")
public class MantleConditions {
  private MantleConditions() {}

  /** Registers the condition codecs */
  public static void init() {
    // reading the Porting Lib field creates the registry, so entrypoint order does not matter
    register("tag_empty", TagEmptyCondition.CODEC);
    register("tag_filled", TagFilledCondition.CODEC);
    register("tag_combination_filled", TagCombinationCondition.CODEC);
  }

  private static void register(String name, MapCodec<? extends ICondition> codec) {
    Registry.register(PortingLibConditions.CONDITION_SERIALIZERS, Mantle.getResource(name), codec);
  }
}
