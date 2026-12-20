package net.damushken.starve_no_more.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.damushken.starve_no_more.util.PlumpAccess;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin {

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
            at = @At("TAIL"))
    private void starvenomore$scalePlump(LivingEntity livingEntity, LivingEntityRenderState state, float partialTick, CallbackInfo ci) {
        if (livingEntity instanceof PlumpAccess plump && plump.starvenomore$isEffectivelyPlumpSynced()) {
            float plumpScale = plump.starvenomore$getSyncedScale();
            state.scale *= plumpScale;
        }
    }
}
