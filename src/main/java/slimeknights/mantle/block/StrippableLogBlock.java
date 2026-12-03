package slimeknights.mantle.block;

import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import io.github.fabricators_of_create.porting_lib.tool.ItemAbilities;
import io.github.fabricators_of_create.porting_lib.tool.ItemAbility;
import io.github.fabricators_of_create.porting_lib.tool.addons.ItemAbilityBlock;
import io.github.fabricators_of_create.porting_lib.tool.events.BlockToolModificationEvent;

import javax.annotation.Nullable;
import java.util.function.Supplier;

/** Log block that can be stripped */
public class StrippableLogBlock extends RotatedPillarBlock implements ItemAbilityBlock {
  private final Supplier<? extends Block> stripped;
  public StrippableLogBlock(Supplier<? extends Block> stripped, Properties properties) {
    super(properties);
    this.stripped = stripped;
  }

  @Nullable
  @Override
  public BlockState getToolModifiedState(BlockState state, UseOnContext context, ItemAbility itemAbility, boolean simulate) {
    if (itemAbility == ItemAbilities.AXE_STRIP) {
      return stripped.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
    }
    return null;
  }

  /** Forwards the tool event to this block, as Porting Lib's axe hook only fires the event. Registered once by Mantle */
  public static void onToolModification(BlockToolModificationEvent event) {
    if (event.getState().getBlock() instanceof StrippableLogBlock log) {
      BlockState result = log.getToolModifiedState(event.getState(), event.getContext(), event.getItemAbility(), event.isSimulated());
      if (result != null) {
        event.setFinalState(result);
      }
    }
  }
}
