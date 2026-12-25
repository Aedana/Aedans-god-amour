package aedan.glow;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class GlowMod implements ClientModInitializer {
    // Slightly bigger than vanilla armour, so the glow sits on top of it
    static final EntityModelLayer OUTER = new EntityModelLayer(new Identifier("aedanglow", "outer"), "main");
    static final EntityModelLayer INNER = new EntityModelLayer(new Identifier("aedanglow", "inner"), "main");
    static final EntityModelLayer AURA_NEAR = new EntityModelLayer(new Identifier("aedanglow", "aura_near"), "main");
    static final EntityModelLayer AURA_FAR = new EntityModelLayer(new Identifier("aedanglow", "aura_far"), "main");
    static final EntityModelLayer HORNS = new EntityModelLayer(new Identifier("aedanglow", "horns"), "main");

    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(OUTER,
                () -> TexturedModelData.of(BipedEntityModel.getModelData(new Dilation(1.05F), 0.0F), 64, 32));
        EntityModelLayerRegistry.registerModelLayer(INNER,
                () -> TexturedModelData.of(BipedEntityModel.getModelData(new Dilation(0.55F), 0.0F), 64, 32));
        EntityModelLayerRegistry.registerModelLayer(AURA_NEAR,
                () -> TexturedModelData.of(BipedEntityModel.getModelData(new Dilation(1.8F), 0.0F), 64, 32));
        EntityModelLayerRegistry.registerModelLayer(AURA_FAR,
                () -> TexturedModelData.of(BipedEntityModel.getModelData(new Dilation(3.0F), 0.0F), 64, 32));

        EntityModelLayerRegistry.registerModelLayer(HORNS, DwarfFeature::model);

        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
            if (renderer.getModel() instanceof BipedEntityModel) {
                helper.register(new GlowFeature(renderer,
                        new BipedEntityModel(context.getPart(INNER)),
                        new BipedEntityModel(context.getPart(OUTER))));
                helper.register(new AuraFeature(renderer,
                        new BipedEntityModel(context.getPart(AURA_NEAR)),
                        new BipedEntityModel(context.getPart(AURA_FAR))));
                helper.register(new DwarfFeature(renderer, context.getPart(HORNS)));
            }
        });
    }
}
