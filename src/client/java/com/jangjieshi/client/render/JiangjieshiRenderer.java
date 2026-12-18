package com.jangjieshi.client.render;

import com.jangjieshi.Jangjieshi;
import com.jangjieshi.entity.JiangjieshiEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.joml.Quaternionf;

public class JiangjieshiRenderer extends EntityRenderer<JiangjieshiEntity, JiangjieshiRenderState> {
	private static final Identifier TEXTURE = Jangjieshi.id("textures/entity/jiangjieshi.png");
	private static final RenderType RENDER_TYPE = RenderTypes.entityCutout(TEXTURE);
	private static final float QUAD_WIDTH = 0.9F;
	private static final float QUAD_HEIGHT = 1.8F;
	private static final float FACE_OFFSET = 0.001F;

	public JiangjieshiRenderer(EntityRendererProvider.Context context) {
		super(context);
		this.shadowRadius = 0.5F;
	}

	@Override
	public JiangjieshiRenderState createRenderState() {
		return new JiangjieshiRenderState();
	}

	@Override
	public void extractRenderState(JiangjieshiEntity entity, JiangjieshiRenderState state, float partialTick) {
		super.extractRenderState(entity, state, partialTick);
		state.bodyYRot = Mth.lerp(partialTick, entity.yBodyRotO, entity.yBodyRot);
	}

	@Override
	public void submit(JiangjieshiRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cameraState) {
		float halfWidth = QUAD_WIDTH / 2.0F;
		poseStack.pushPose();
		poseStack.mulPose(new Quaternionf().rotationY(-state.bodyYRot * Mth.DEG_TO_RAD));
		collector.submitCustomGeometry(poseStack, RENDER_TYPE, (pose, consumer) -> {
			vertex(pose, consumer, -halfWidth, 0.0F, FACE_OFFSET, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, state.lightCoords);
			vertex(pose, consumer, halfWidth, 0.0F, FACE_OFFSET, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, state.lightCoords);
			vertex(pose, consumer, halfWidth, QUAD_HEIGHT, FACE_OFFSET, 1.0F, 0.0F, 0.0F, 0.0F, 1.0F, state.lightCoords);
			vertex(pose, consumer, -halfWidth, QUAD_HEIGHT, FACE_OFFSET, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, state.lightCoords);
			vertex(pose, consumer, halfWidth, 0.0F, -FACE_OFFSET, 0.0F, 1.0F, 0.0F, 0.0F, -1.0F, state.lightCoords);
			vertex(pose, consumer, -halfWidth, 0.0F, -FACE_OFFSET, 1.0F, 1.0F, 0.0F, 0.0F, -1.0F, state.lightCoords);
			vertex(pose, consumer, -halfWidth, QUAD_HEIGHT, -FACE_OFFSET, 1.0F, 0.0F, 0.0F, 0.0F, -1.0F, state.lightCoords);
			vertex(pose, consumer, halfWidth, QUAD_HEIGHT, -FACE_OFFSET, 0.0F, 0.0F, 0.0F, 0.0F, -1.0F, state.lightCoords);
		});
		poseStack.popPose();
		super.submit(state, poseStack, collector, cameraState);
	}

	private static void vertex(PoseStack.Pose pose, VertexConsumer consumer, float x, float y, float z, float u, float v, float normalX, float normalY, float normalZ, int light) {
		consumer.addVertex(pose, x, y, z)
			.setColor(255, 255, 255, 255)
			.setUv(u, v)
			.setOverlay(OverlayTexture.NO_OVERLAY)
			.setLight(light)
			.setNormal(pose, normalX, normalY, normalZ);
	}
}
