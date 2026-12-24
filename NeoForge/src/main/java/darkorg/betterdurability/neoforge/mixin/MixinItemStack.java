package darkorg.betterdurability.neoforge.mixin;

import darkorg.betterdurability.common.config.BetterDurabilityConfig;
import darkorg.betterdurability.common.impl.ModItemStack;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

@Mixin(ItemStack.class)
public abstract class MixinItemStack {
    /**
     * Prevent a broken item from being damaged further. NeoForge moves the durability logic into the LivingEntity
     * overload, while the ServerPlayer overload is only a forwarding bridge.
     */
    @Inject(method = "hurtAndBreak(ILnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;Ljava/util/function/Consumer;)V", at = @At(value = "HEAD"), cancellable = true)
    private void BetterDurability$hurtAndBreakLivingPlayer(int pAmount, ServerLevel pLevel, LivingEntity pEntity, Consumer<Item> pOnBreak, CallbackInfo pCallbackInfo) {
        ItemStack itemStack = (ItemStack) (Object) this;
        if (!BetterDurabilityConfig.isBlacklisted(itemStack.getItem()) && ModItemStack.isBroken(itemStack)) {
            pCallbackInfo.cancel();
        }
    }

    /**
     * Clamp damage to one point below breaking.
     */
    @Redirect(method = "hurtAndBreak(ILnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;Ljava/util/function/Consumer;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;setDamageValue(I)V"))
    private void BetterDurability$hurtAndBreak_setDamageValue(ItemStack pItemStack, int pDamageValue) {
        pItemStack.setDamageValue(BetterDurabilityConfig.isBlacklisted(pItemStack.getItem()) ? pDamageValue : Math.min(pItemStack.getMaxDamage() - 1, pDamageValue));
    }

    /**
     * Trigger the vanilla break handling (sound, particles, stats) when the item becomes broken at one durability.
     */
    @Redirect(method = "hurtAndBreak(ILnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;Ljava/util/function/Consumer;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getMaxDamage()I"))
    private int BetterDurability$hurtAndBreak_getMaxDamage(ItemStack pItemStack) {
        int maxDamage = pItemStack.getMaxDamage();
        return BetterDurabilityConfig.isBlacklisted(pItemStack.getItem()) ? maxDamage : maxDamage - 1;
    }

    /**
     * Prevent the stack from shrinking when it reaches one durability.
     */
    @Redirect(method = "hurtAndBreak(ILnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;Ljava/util/function/Consumer;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;shrink(I)V"))
    private void BetterDurability$hurtAndBreak_shrink(ItemStack pItemStack, int pAmount) {
        if (BetterDurabilityConfig.isBlacklisted(pItemStack.getItem())) {
            pItemStack.shrink(pAmount);
        }
    }
}
