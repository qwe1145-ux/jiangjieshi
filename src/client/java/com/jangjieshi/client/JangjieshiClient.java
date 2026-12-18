package com.jangjieshi.client;

import com.jangjieshi.Jangjieshi;
import com.jangjieshi.client.render.JiangjieshiRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class JangjieshiClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityRenderers.register(Jangjieshi.JIANGJIESHI, JiangjieshiRenderer::new);
	}
}
