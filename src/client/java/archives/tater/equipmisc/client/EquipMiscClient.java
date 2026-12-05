package archives.tater.equipmisc.client;

import archives.tater.equipmisc.EquipMisc;
import archives.tater.equipmisc.client.render.item.model.TexturedShieldModelRenderer;
import archives.tater.equipmisc.registry.EquipMiscComponents;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.item.v1.ItemComponentTooltipProviderRegistry;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;

public class EquipMiscClient implements ClientModInitializer {

    public static final Identifier TURTLE_AIR_TEXTURE = EquipMisc.id("hud/turtle_air");
    public static final Identifier TURTLE_AIR_BURSTING_TEXTURE = EquipMisc.id("hud/turtle_air_bursting");

    @Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, EquipMisc.id("shield"), TexturedShieldModelRenderer.Unbaked.CODEC);
        ItemComponentTooltipProviderRegistry.addBefore(DataComponents.TRIM, EquipMiscComponents.CHAINMAIL_UPGRADE);
//        ModelLoadingPlugin.register(pluginContext -> {
//            pluginContext.modifyItemModelOnLoad().register((model, context) ->
//                    AdditionalTrimModel.modifyModel(context.itemId(), model)
//            );
//        });
	}
}