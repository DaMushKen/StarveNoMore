package net.damushken.starve_no_more.mixin;

import net.damushken.starve_no_more.StarveNoMore;
import net.damushken.starve_no_more.command.ModConfig;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Mixin(BoneMealItem.class)
public class BoneMealItemMixin {

    private static final Random RANDOM = new Random();

    @Inject(method = "useOn", at = @At("RETURN"))
    private void starvenomore$onBoneMealUse(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
        if (!cir.getReturnValue().consumesAction()) return;

        Level level = context.getLevel();
        if (level.isClientSide()) return;

        BlockPos pos = context.getClickedPos();
        if (level.getBlockState(pos).getBlock() != Blocks.GRASS_BLOCK) return;

        ModConfig cfg = ModConfig.get();
        if (!cfg.spawnBabyOnBonemeal) return;
        if (RANDOM.nextFloat() >= cfg.spawnBabyOnBonemealChance) return;

        TagKey<EntityType<?>> tag = TagKey.create(Registries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(StarveNoMore.MOD_ID, "can_spawn_from_bonemeal"));

        List<EntityType<?>> pool = BuiltInRegistries.ENTITY_TYPE.get(tag)
                .map(entries -> {
                    List<EntityType<?>> list = new ArrayList<>();
                    for (Holder<EntityType<?>> entry : entries) {
                        list.add(entry.value());
                    }
                    return list;
                })
                .orElse(List.of());

        if (pool.isEmpty()) return;

        EntityType<?> type = pool.get(RANDOM.nextInt(pool.size()));
        var entity = type.create(level, EntitySpawnReason.TRIGGERED);
        if (!(entity instanceof AgeableMob baby)) return;

        baby.snapTo(
                pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5,
                level.getRandom().nextFloat() * 360.0F, 0.0F
        );
        baby.setAge(-24000);
        level.addFreshEntity(baby);

        if (baby.level() instanceof ServerLevel serverLevel) {

            serverLevel.sendParticles(ParticleTypes.ENCHANT,
                    baby.getX(), baby.getY() + 0.5, baby.getZ(),
                    16, 0.3, 0.5, 0.3, 0.01);

            serverLevel.sendParticles(ParticleTypes.SOUL,
                    baby.getX(), baby.getY() + 1.0, baby.getZ(),
                    1, 0.1, 0.1, 0.1, 0.01);

            serverLevel.playSound(null, baby.getX(), baby.getY(), baby.getZ(),
                    SoundEvents.SUSPICIOUS_GRAVEL.fallSound().get(), baby.getSoundSource(),
                    3.0f, 1.0f);
        }
    }
}
