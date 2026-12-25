package aedan.glow;

import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;

public class AuraFeature<T extends LivingEntity, M extends BipedEntityModel<T>> extends FeatureRenderer<T, M> {
    private static final Identifier TEXTURE = new Identifier("aedanglow", "textures/aura.png");
    private final BipedEntityModel<T> near;
    private final BipedEntityModel<T> far;

    public AuraFeature(FeatureRendererContext<T, M> context, BipedEntityModel<T> near, BipedEntityModel<T> far) {
        super(context);
        this.near = near;
        this.far = far;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider providers, int light, T entity,
                       float limbAngle, float limbDistance, float tickDelta, float time,
                       float headYaw, float headPitch) {
        if (entity.isInvisible()) return;
        boolean enchanted = false;
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (entity.getEquippedStack(slot).hasGlint()) enchanted = true;
        }
        if (!enchanted) return;

        float pulse = 0.8F + 0.2F * (float) Math.sin(time * 0.1F);
        // Two shells drifting upwards at different speeds
        draw(near, matrices, providers, (time * 0.003F) % 1.0F, (time * 0.012F) % 1.0F, 0.55F * pulse);
        draw(far, matrices, providers, (-time * 0.004F) % 1.0F, (time * 0.02F) % 1.0F, 0.30F * pulse);
    }

    private void draw(BipedEntityModel<T> model, MatrixStack matrices, VertexConsumerProvider providers,
                      float u, float v, float strength) {
        getContextModel().setAttributes(model);
        model.setVisible(true);
        VertexConsumer buffer = providers.getBuffer(RenderLayer.getEnergySwirl(TEXTURE, u, v));
        model.render(matrices, buffer, 0xF000F0, OverlayTexture.DEFAULT_UV, strength, strength, strength, 1.0F);
    }
}
