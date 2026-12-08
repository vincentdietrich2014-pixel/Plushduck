
package de.plushduck.client;

import de.plushduck.PlushDuck;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class PlushDuckClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRenderers.register(PlushDuck.DUCK, PlushDuckRenderer::new);
    }
}

