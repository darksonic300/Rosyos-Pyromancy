package com.github.darksonic300.rosyos_pyromancy.item.wand;

import com.github.darksonic300.rosyos_pyromancy.item.PyroItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.function.Predicate;

public class BaseWandItem extends AbstractWandItem {
    public BaseWandItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        ItemStack itemstack = player.getProjectile(stack);
        if (!itemstack.isEmpty()) {
            List<ItemStack> list = draw(stack, itemstack, player);
            if (!level.isClientSide()) {
                this.shoot((ServerLevel) level, player, player.getUsedItemHand(), stack, list, 0.9F, 1.5F, false, null);
            }
            level.playSound(
                    null,
                    player.getX(),
                    player.getY(),
                    player.getZ(),
                    SoundEvents.FIRECHARGE_USE,
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F / (level.getRandom().nextFloat() * 0.4F + 1.2F) * 0.5F
            );
            player.awardStat(Stats.ITEM_USED.get(this));
            player.getCooldowns().addCooldown(this, 50);
            return InteractionResultHolder.success(stack);
        }
        return InteractionResultHolder.pass(stack);
    }

    @Override
    public Predicate<ItemStack> getAllSupportedProjectiles() {
        return (itemStack ->  itemStack.is(PyroItems.LIT_ASHES));
    }

    @Override
    public int getDefaultProjectileRange() {
        return 10;
    }
}
