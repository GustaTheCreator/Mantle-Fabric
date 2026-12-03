package slimeknights.mantle.registration;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import slimeknights.mantle.block.entity.MantleHangingSignBlockEntity;
import slimeknights.mantle.block.entity.MantleSignBlockEntity;

import javax.annotation.Nullable;
import java.util.Set;

/**
 * Various objects registered under Mantle.
 * <p>
 * Fabric has no late registry event, and Mantle may initialize before the mods adding signs, so the sign types
 * are created by the first {@link #updateSignBlockEntities()} call that sees a sign block.
 */
public class MantleRegistrations {
  private MantleRegistrations() {}

  /** Sign block entity type, assigned during registration. May be null before block entity types are registered. */
  @Nullable
  public static BlockEntityType<MantleSignBlockEntity> SIGN = null;

  /** Hanging sign block entity type, assigned during registration. May be null before block entity types are registered. */
  @Nullable
  public static BlockEntityType<MantleHangingSignBlockEntity> HANGING_SIGN = null;

  /** Registers the sign block entity types, or adds newly registered sign blocks to them. Call after registering sign blocks */
  public static synchronized void updateSignBlockEntities() {
    SIGN = updateType(SIGN, BlockEntityType.SIGN, "sign", MantleSignBlockEntity::new, MantleSignBlockEntity.buildSignBlocks());
    HANGING_SIGN = updateType(HANGING_SIGN, BlockEntityType.HANGING_SIGN, "hanging_sign", MantleHangingSignBlockEntity::new, MantleHangingSignBlockEntity.buildSignBlocks());
  }

  @Nullable
  private static <T extends BlockEntity> BlockEntityType<T> updateType(@Nullable BlockEntityType<T> type, BlockEntityType<?> vanillaType, String name, BlockEntityType.BlockEntitySupplier<T> factory, Set<Block> blocks) {
    // vanilla validates a new sign against the type its constructor passes up, not against getType() as NeoForge does
    blocks.forEach(vanillaType::addSupportedBlock);
    if (type != null) {
      blocks.forEach(type::addSupportedBlock);
      return type;
    }
    if (blocks.isEmpty()) {
      return null;
    }
    // no data fixer type, vanilla has no schema for modded block entities
    return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("mantle", name),
      BlockEntityType.Builder.of(factory, blocks.toArray(Block[]::new)).build(null));
  }
}
