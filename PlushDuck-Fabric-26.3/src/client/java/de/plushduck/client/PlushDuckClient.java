package de.plushduck.client;

import de.plushduck.PlushDuck;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;

public class PlushDuckClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(PlushDuckRenderer.LAYER, PlushDuckModel::createLayer);
        EntityRendererRegistry.register(PlushDuck.DUCK, PlushDuckRenderer::new);
    }
}
