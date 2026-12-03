package slimeknights.mantle.item;

import net.minecraft.world.item.DoubleHighBlockItem;
import io.github.fabricators_of_create.porting_lib.item.extensions.CustomFuelItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;

import javax.annotation.Nullable;

public class BurnableTallBlockItem extends DoubleHighBlockItem implements CustomFuelItem {
  private final int burnTime;
  public BurnableTallBlockItem(Block blockIn, Properties builder, int burnTime) {
    super(blockIn, builder);
    this.burnTime = burnTime;
  }

  @Override
  public int getBurnTime(ItemStack itemStack, @Nullable RecipeType<?> recipeType) {
    return burnTime;
  }
}
