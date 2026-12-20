package net.damushken.starve_no_more.util;

import net.damushken.starve_no_more.StarveNoMore;
import net.damushken.starve_no_more.command.ModConfig;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;

@EventBusSubscriber(modid = StarveNoMore.MOD_ID)
public class PlumpDropsHandler {

    @SubscribeEvent
    public static void onLivingDrops(LivingDropsEvent event) {
        if (!(event.getEntity() instanceof AgeableMob mob)) return;
        if (event.getEntity() instanceof Goat) return;
        if (mob.level().isClientSide()) return;

        ModConfig cfg = ModConfig.get();
        if (!cfg.doPlump) return;
        if (!PlumpUtil.isEffectivelyPlump(mob)) return;

        for (ItemEntity itemEntity : event.getDrops()) {
            ItemStack stack = itemEntity.getItem().copy();
            int newCount = Math.round(stack.getCount() * cfg.plumpDropsMultiplier);
            stack.setCount(Math.min(newCount, stack.getMaxStackSize()));
            itemEntity.setItem(stack);
        }
    }
}
