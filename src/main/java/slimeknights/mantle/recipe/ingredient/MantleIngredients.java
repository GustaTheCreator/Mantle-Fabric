package slimeknights.mantle.recipe.ingredient;

import net.fabricmc.fabric.api.recipe.v1.ingredient.CustomIngredientSerializer;

/** Registers Mantle's custom ingredients */
@SuppressWarnings("unused")
public class MantleIngredients {
  private MantleIngredients() {}

  /** Registers the ingredient serializers */
  public static void init() {
    // potion_display, fluid_container, item_name and nbt_name are not ported yet
    CustomIngredientSerializer.register(PotionIngredient.TYPE);
  }
}
