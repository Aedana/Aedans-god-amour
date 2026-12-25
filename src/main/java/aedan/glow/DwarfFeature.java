package aedan.glow;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;

public class DwarfFeature<T extends LivingEntity, M extends BipedEntityModel<T>> extends FeatureRenderer<T, M> {
    private static final Identifier TEXTURE = new Identifier("aedanglow", "textures/dwarf.png");
    private final ModelPart root;

    public DwarfFeature(FeatureRendererContext<T, M> context, ModelPart root) {
        super(context);
        this.root = root;
    }

    public static TexturedModelData model() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("head", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-4.50F, -10.50F, -4.50F, 9.00F, 2.00F, 9.00F)
                .uv(0, 32).cuboid(-0.50F, -11.50F, -5.00F, 1.00F, 2.00F, 10.00F)
                .uv(0, 32).cuboid(-5.50F, -6.50F, -6.00F, 11.00F, 2.00F, 1.00F)
                .uv(0, 0).cuboid(-5.50F, -4.50F, -5.80F, 4.00F, 5.00F, 1.00F)
                .uv(0, 0).cuboid(1.50F, -4.50F, -5.80F, 4.00F, 5.00F, 1.00F)
                .uv(0, 32).cuboid(-1.00F, -4.50F, -6.30F, 2.00F, 4.00F, 1.00F)
                .uv(0, 0).cuboid(-3.50F, -1.50F, -6.00F, 7.00F, 2.00F, 1.00F)
                .uv(0, 0).cuboid(-6.00F, -6.00F, -2.00F, 1.00F, 6.00F, 4.00F)
                .uv(0, 0).cuboid(5.00F, -6.00F, -2.00F, 1.00F, 6.00F, 4.00F)
                .uv(0, 64).cuboid(5.00F, -10.00F, -1.50F, 3.00F, 2.00F, 3.00F)
                .uv(0, 64).cuboid(7.00F, -13.00F, -1.00F, 2.00F, 3.00F, 2.00F)
                .uv(0, 64).cuboid(7.50F, -15.00F, -0.50F, 1.00F, 2.00F, 1.00F)
                .uv(0, 64).cuboid(-8.00F, -10.00F, -1.50F, 3.00F, 2.00F, 3.00F)
                .uv(0, 64).cuboid(-9.00F, -13.00F, -1.00F, 2.00F, 3.00F, 2.00F)
                .uv(0, 64).cuboid(-8.50F, -15.00F, -0.50F, 1.00F, 2.00F, 1.00F)
                .uv(0, 0).cuboid(-5.00F, -8.00F, 4.60F, 10.00F, 8.00F, 1.00F)
                .uv(0, 32).cuboid(-5.20F, -6.50F, 5.00F, 10.40F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(-0.50F, -9.00F, 5.30F, 1.00F, 8.00F, 0.80F)
                .uv(0, 0).cuboid(-5.50F, -0.50F, 3.80F, 11.00F, 2.00F, 2.20F)
                .uv(0, 32).cuboid(-5.70F, 1.00F, 4.00F, 11.40F, 0.80F, 2.30F)
                .uv(0, 32).cuboid(-3.50F, -3.50F, 5.50F, 1.00F, 1.00F, 0.60F)
                .uv(0, 32).cuboid(2.50F, -3.50F, 5.50F, 1.00F, 1.00F, 0.60F)
                , ModelTransform.NONE);
        root.addChild("body", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-4.50F, 1.00F, -3.80F, 9.00F, 8.00F, 1.00F)
                .uv(0, 32).cuboid(-5.00F, -0.50F, -3.50F, 10.00F, 2.00F, 7.00F)
                .uv(0, 0).cuboid(-4.50F, 1.00F, 2.80F, 9.00F, 8.00F, 1.00F)
                .uv(0, 32).cuboid(-4.50F, 2.00F, -4.30F, 2.00F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(2.50F, 2.00F, -4.30F, 2.00F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(-3.10F, 3.15F, -4.30F, 2.00F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(1.10F, 3.15F, -4.30F, 2.00F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(-1.70F, 4.30F, -4.30F, 2.00F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(-0.30F, 4.30F, -4.30F, 2.00F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(-0.30F, 5.45F, -4.30F, 2.00F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(-1.70F, 5.45F, -4.30F, 2.00F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(1.10F, 6.60F, -4.30F, 2.00F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(-3.10F, 6.60F, -4.30F, 2.00F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(2.50F, 7.75F, -4.30F, 2.00F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(-4.50F, 7.75F, -4.30F, 2.00F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(-5.00F, -0.50F, 2.60F, 10.00F, 1.50F, 1.40F)
                .uv(0, 32).cuboid(-4.50F, 1.50F, 3.70F, 2.00F, 1.00F, 0.70F)
                .uv(0, 32).cuboid(2.50F, 1.50F, 3.70F, 2.00F, 1.00F, 0.70F)
                .uv(0, 32).cuboid(-3.10F, 2.70F, 3.70F, 2.00F, 1.00F, 0.70F)
                .uv(0, 32).cuboid(1.10F, 2.70F, 3.70F, 2.00F, 1.00F, 0.70F)
                .uv(0, 32).cuboid(-1.70F, 3.90F, 3.70F, 2.00F, 1.00F, 0.70F)
                .uv(0, 32).cuboid(-0.30F, 3.90F, 3.70F, 2.00F, 1.00F, 0.70F)
                .uv(0, 32).cuboid(-0.30F, 5.10F, 3.70F, 2.00F, 1.00F, 0.70F)
                .uv(0, 32).cuboid(-1.70F, 5.10F, 3.70F, 2.00F, 1.00F, 0.70F)
                .uv(0, 32).cuboid(1.10F, 6.30F, 3.70F, 2.00F, 1.00F, 0.70F)
                .uv(0, 32).cuboid(-3.10F, 6.30F, 3.70F, 2.00F, 1.00F, 0.70F)
                .uv(0, 32).cuboid(2.50F, 7.50F, 3.70F, 2.00F, 1.00F, 0.70F)
                .uv(0, 32).cuboid(-4.50F, 7.50F, 3.70F, 2.00F, 1.00F, 0.70F)
                .uv(0, 32).cuboid(-0.50F, 1.00F, 3.80F, 1.00F, 8.00F, 0.80F)
                .uv(0, 32).cuboid(-1.00F, 3.00F, 4.30F, 2.00F, 1.00F, 0.70F)
                .uv(0, 32).cuboid(-2.00F, 4.00F, 4.30F, 4.00F, 1.00F, 0.70F)
                .uv(0, 32).cuboid(-1.00F, 5.00F, 4.30F, 2.00F, 1.00F, 0.70F)
                .uv(0, 64).cuboid(-0.50F, 4.00F, 4.80F, 1.00F, 1.00F, 0.40F)
                , ModelTransform.NONE);
        root.addChild("belt", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-5.00F, 9.00F, -3.50F, 10.00F, 2.00F, 7.00F)
                .uv(0, 32).cuboid(-2.00F, 8.50F, -4.60F, 4.00F, 3.00F, 1.00F)
                .uv(0, 0).cuboid(-2.50F, 11.00F, -3.80F, 5.00F, 9.00F, 1.00F)
                .uv(0, 32).cuboid(-2.50F, 19.00F, -4.00F, 5.00F, 1.00F, 1.00F)
                , ModelTransform.NONE);
        root.addChild("rightArm", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-5.50F, -4.00F, -3.50F, 7.00F, 3.00F, 7.00F)
                .uv(0, 32).cuboid(-6.00F, -1.50F, -3.80F, 6.00F, 1.00F, 7.60F)
                .uv(0, 0).cuboid(-6.00F, -0.50F, -3.30F, 5.00F, 2.00F, 6.60F)
                .uv(0, 32).cuboid(-5.50F, 1.50F, -3.50F, 4.00F, 1.00F, 7.00F)
                .uv(0, 0).cuboid(-4.30F, 5.00F, -3.30F, 6.00F, 5.00F, 6.60F)
                .uv(0, 32).cuboid(-4.60F, 5.00F, -3.60F, 7.00F, 1.00F, 7.20F)
                .uv(0, 0).cuboid(-4.00F, 10.00F, -3.00F, 5.00F, 2.00F, 6.00F)
                .uv(0, 32).cuboid(-4.50F, -5.50F, -0.50F, 1.00F, 1.50F, 1.00F)
                .uv(0, 32).cuboid(-2.10F, -5.50F, -2.10F, 1.00F, 1.50F, 1.00F)
                .uv(0, 32).cuboid(-2.10F, -5.50F, 1.30F, 1.00F, 1.50F, 1.00F)
                .uv(0, 32).cuboid(-7.00F, -2.50F, -2.10F, 1.50F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(-7.00F, -2.50F, 1.10F, 1.50F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(-7.50F, 0.00F, -0.50F, 1.50F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(-4.30F, -2.70F, -5.00F, 1.00F, 1.00F, 1.50F)
                .uv(0, 32).cuboid(-4.30F, -2.70F, 3.50F, 1.00F, 1.00F, 1.50F)
                .uv(0, 32).cuboid(-1.70F, -2.70F, -5.00F, 1.00F, 1.00F, 1.50F)
                .uv(0, 32).cuboid(-1.70F, -2.70F, 3.50F, 1.00F, 1.00F, 1.50F)
                , ModelTransform.NONE);
        root.addChild("rightLeg", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-3.00F, 0.00F, -3.40F, 4.80F, 7.00F, 1.00F)
                .uv(0, 32).cuboid(-3.00F, 6.00F, -3.70F, 4.80F, 1.00F, 1.00F)
                .uv(0, 0).cuboid(-3.60F, 0.00F, -3.00F, 1.00F, 7.00F, 6.00F)
                .uv(0, 0).cuboid(-3.00F, 0.00F, 2.40F, 4.80F, 7.00F, 1.00F)
                .uv(0, 32).cuboid(-3.00F, 6.00F, 2.70F, 4.80F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(-2.60F, 1.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                .uv(0, 32).cuboid(-1.60F, 2.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                .uv(0, 32).cuboid(-0.60F, 2.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                .uv(0, 32).cuboid(0.40F, 1.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                .uv(0, 32).cuboid(-2.60F, 3.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                .uv(0, 32).cuboid(-1.60F, 4.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                .uv(0, 32).cuboid(-0.60F, 4.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                .uv(0, 32).cuboid(0.40F, 3.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                , ModelTransform.NONE);
        root.addChild("rightBoot", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-2.80F, 8.00F, -3.50F, 4.90F, 4.00F, 6.80F)
                .uv(0, 32).cuboid(-3.00F, 8.00F, -3.70F, 5.30F, 1.00F, 7.20F)
                .uv(0, 32).cuboid(-2.70F, 10.00F, -5.00F, 4.70F, 2.00F, 2.00F)
                .uv(0, 0).cuboid(-2.70F, 8.50F, 3.00F, 4.70F, 3.50F, 0.80F)
                .uv(0, 32).cuboid(-0.90F, 8.50F, 3.50F, 1.00F, 3.50F, 0.70F)
                , ModelTransform.NONE);
        root.addChild("leftArm", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-1.50F, -4.00F, -3.50F, 7.00F, 3.00F, 7.00F)
                .uv(0, 32).cuboid(0.00F, -1.50F, -3.80F, 6.00F, 1.00F, 7.60F)
                .uv(0, 0).cuboid(1.00F, -0.50F, -3.30F, 5.00F, 2.00F, 6.60F)
                .uv(0, 32).cuboid(1.50F, 1.50F, -3.50F, 4.00F, 1.00F, 7.00F)
                .uv(0, 0).cuboid(-1.70F, 5.00F, -3.30F, 6.00F, 5.00F, 6.60F)
                .uv(0, 32).cuboid(-2.40F, 5.00F, -3.60F, 7.00F, 1.00F, 7.20F)
                .uv(0, 0).cuboid(-1.00F, 10.00F, -3.00F, 5.00F, 2.00F, 6.00F)
                .uv(0, 32).cuboid(3.50F, -5.50F, -0.50F, 1.00F, 1.50F, 1.00F)
                .uv(0, 32).cuboid(1.10F, -5.50F, -2.10F, 1.00F, 1.50F, 1.00F)
                .uv(0, 32).cuboid(1.10F, -5.50F, 1.30F, 1.00F, 1.50F, 1.00F)
                .uv(0, 32).cuboid(5.50F, -2.50F, -2.10F, 1.50F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(5.50F, -2.50F, 1.10F, 1.50F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(6.00F, 0.00F, -0.50F, 1.50F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(3.30F, -2.70F, -5.00F, 1.00F, 1.00F, 1.50F)
                .uv(0, 32).cuboid(3.30F, -2.70F, 3.50F, 1.00F, 1.00F, 1.50F)
                .uv(0, 32).cuboid(0.70F, -2.70F, -5.00F, 1.00F, 1.00F, 1.50F)
                .uv(0, 32).cuboid(0.70F, -2.70F, 3.50F, 1.00F, 1.00F, 1.50F)
                , ModelTransform.NONE);
        root.addChild("leftLeg", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-1.80F, 0.00F, -3.40F, 4.80F, 7.00F, 1.00F)
                .uv(0, 32).cuboid(-1.80F, 6.00F, -3.70F, 4.80F, 1.00F, 1.00F)
                .uv(0, 0).cuboid(2.60F, 0.00F, -3.00F, 1.00F, 7.00F, 6.00F)
                .uv(0, 0).cuboid(-1.80F, 0.00F, 2.40F, 4.80F, 7.00F, 1.00F)
                .uv(0, 32).cuboid(-1.80F, 6.00F, 2.70F, 4.80F, 1.00F, 1.00F)
                .uv(0, 32).cuboid(1.60F, 1.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                .uv(0, 32).cuboid(0.60F, 2.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                .uv(0, 32).cuboid(-0.40F, 2.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                .uv(0, 32).cuboid(-1.40F, 1.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                .uv(0, 32).cuboid(1.60F, 3.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                .uv(0, 32).cuboid(0.60F, 4.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                .uv(0, 32).cuboid(-0.40F, 4.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                .uv(0, 32).cuboid(-1.40F, 3.00F, 3.20F, 1.00F, 1.00F, 0.50F)
                , ModelTransform.NONE);
        root.addChild("leftBoot", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-2.10F, 8.00F, -3.50F, 4.90F, 4.00F, 6.80F)
                .uv(0, 32).cuboid(-2.30F, 8.00F, -3.70F, 5.30F, 1.00F, 7.20F)
                .uv(0, 32).cuboid(-2.00F, 10.00F, -5.00F, 4.70F, 2.00F, 2.00F)
                .uv(0, 0).cuboid(-2.00F, 8.50F, 3.00F, 4.70F, 3.50F, 0.80F)
                .uv(0, 32).cuboid(-0.10F, 8.50F, 3.50F, 1.00F, 3.50F, 0.70F)
                , ModelTransform.NONE);
        return TexturedModelData.of(data, 64, 96);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider providers, int light, T entity,
                       float limbAngle, float limbDistance, float tickDelta, float time,
                       float headYaw, float headPitch) {
        if (entity.isInvisible()) return;
        BipedEntityModel<T> m = getContextModel();
        if (wears(entity, EquipmentSlot.HEAD, Items.NETHERITE_HELMET)) draw(matrices, providers, light, m.head, "head", entity, EquipmentSlot.HEAD, time);
        if (wears(entity, EquipmentSlot.CHEST, Items.NETHERITE_CHESTPLATE)) {
            draw(matrices, providers, light, m.body, "body", entity, EquipmentSlot.CHEST, time);
            draw(matrices, providers, light, m.rightArm, "rightArm", entity, EquipmentSlot.CHEST, time);
            draw(matrices, providers, light, m.leftArm, "leftArm", entity, EquipmentSlot.CHEST, time);
        }
        if (wears(entity, EquipmentSlot.LEGS, Items.NETHERITE_LEGGINGS)) {
            draw(matrices, providers, light, m.body, "belt", entity, EquipmentSlot.LEGS, time);
            draw(matrices, providers, light, m.rightLeg, "rightLeg", entity, EquipmentSlot.LEGS, time);
            draw(matrices, providers, light, m.leftLeg, "leftLeg", entity, EquipmentSlot.LEGS, time);
        }
        if (wears(entity, EquipmentSlot.FEET, Items.NETHERITE_BOOTS)) {
            draw(matrices, providers, light, m.rightLeg, "rightBoot", entity, EquipmentSlot.FEET, time);
            draw(matrices, providers, light, m.leftLeg, "leftBoot", entity, EquipmentSlot.FEET, time);
        }
    }

    private boolean wears(LivingEntity entity, EquipmentSlot slot, Item item) {
        return entity.getEquippedStack(slot).isOf(item);
    }

    private void draw(MatrixStack matrices, VertexConsumerProvider providers, int light, ModelPart bone,
                      String name, LivingEntity entity, EquipmentSlot slot, float time) {
        matrices.push();
        bone.rotate(matrices);
        ModelPart part = root.getChild(name);
        part.render(matrices, providers.getBuffer(RenderLayer.getEntityCutoutNoCull(TEXTURE)),
                light, OverlayTexture.DEFAULT_UV);
        if (entity.getEquippedStack(slot).hasGlint()) {
            int frame = (int) (time / 2.0F) % 72;
            Identifier glow = new Identifier("aedanglow", String.format("textures/dwarfglow/g_%02d.png", frame));
            part.render(matrices, providers.getBuffer(RenderLayer.getEyes(glow)),
                    0xF000F0, OverlayTexture.DEFAULT_UV);
        }
        matrices.pop();
    }
}
