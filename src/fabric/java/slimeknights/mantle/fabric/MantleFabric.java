package slimeknights.mantle.fabric;

import io.github.fabricators_of_create.porting_lib.config.ConfigRegistry;
import io.github.fabricators_of_create.porting_lib.config.ModConfig;
import io.github.fabricators_of_create.porting_lib.tool.events.BlockToolModificationEvent;
import slimeknights.mantle.Mantle;
import slimeknights.mantle.config.Config;
import slimeknights.mantle.loot.MantleLoot;
import slimeknights.mantle.recipe.MantleRecipes;
import slimeknights.mantle.recipe.condition.MantleConditions;
import slimeknights.mantle.recipe.ingredient.MantleIngredients;
import slimeknights.mantle.recipe.helper.TagPreference;
import slimeknights.mantle.block.StrippableLogBlock;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.ArgumentTypeRegistry;
import net.minecraft.resources.ResourceLocation;
import slimeknights.mantle.command.argument.ResourceOrTagKeyArgument;

/** Registers Mantle's common content on Fabric. */
public class MantleFabric implements ModInitializer {
  @Override
  public void onInitialize() {
    ConfigRegistry.registerConfig(Mantle.modId, ModConfig.Type.CLIENT, Config.CLIENT_SPEC);
    ConfigRegistry.registerConfig(Mantle.modId, ModConfig.Type.SERVER, Config.SERVER_SPEC);
    TagPreference.init();
    MantleRecipes.init();
    MantleConditions.init();
    MantleLoot.init();
    MantleIngredients.init();
    BlockToolModificationEvent.EVENT.register(StrippableLogBlock::onToolModification);
    // The argument class is registered once, regardless of its registry type parameter.
    @SuppressWarnings("unchecked")
    Class<ResourceOrTagKeyArgument<Object>> argumentClass =
      (Class<ResourceOrTagKeyArgument<Object>>) (Class<?>) ResourceOrTagKeyArgument.class;
    ArgumentTypeRegistry.registerArgumentType(ResourceLocation.fromNamespaceAndPath("mantle", "resource_or_tag_key"),
      argumentClass, new ResourceOrTagKeyArgument.Info<>());
  }
}
