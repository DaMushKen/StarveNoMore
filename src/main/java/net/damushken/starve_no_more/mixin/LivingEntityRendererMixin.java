package net.damushken.starve_no_more.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.damushken.starve_no_more.util.PlumpAccess;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin {

    @Inject(method = "render", at = @At("HEAD"))
    private void starvenomore$scalePlump(LivingEntity entity, float yaw, float tickDelta,
                                         PoseStack matrices, MultiBufferSource vertexConsumers,
                                         int light, CallbackInfo ci) {

        if (entity instanceof PlumpAccess plump && plump.starvenomore$isEffectivelyPlumpSynced()) {
            float scale = plump.starvenomore$getSyncedScale();
            matrices.scale(scale, scale, scale);
        }
    }
}
