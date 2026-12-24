package darkorg.betterdurability.common.mixin;

import darkorg.betterdurability.common.impl.ModItemStack;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.effects.DamageItem;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DamageItem.class)
public class MixinDamageItem {
    /**
     * Prevent enchantment effects from damaging an already broken item.
     */
    @Inject(method = "apply", at = @At(value = "HEAD"), cancellable = true)
    private void BetterDurability$apply(net.minecraft.server.level.ServerLevel pLevel, int pEnchantmentLevel, EnchantedItemInUse pItem, Entity pTarget, Vec3 pPosition, CallbackInfo pCallbackInfo) {
        if (ModItemStack.isBroken(pItem.itemStack())) {
            pCallbackInfo.cancel();
        }
    }
}
