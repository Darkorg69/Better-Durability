package darkorg.betterdurability.common.mixin;

import darkorg.betterdurability.common.impl.ModItemStack;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.effects.ChangeItemDamage;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChangeItemDamage.class)
public class MixinChangeItemDamage {
    /**
     * Prevent enchantment effects from damaging an already broken item.
     */
    @Inject(method = "apply", at = @At(value = "HEAD"), cancellable = true)
    private void BetterDurability$apply(ServerLevel pLevel, int pEnchantmentLevel, EnchantedItemInUse pItem, Entity pTarget, Vec3 pPosition, CallbackInfo pCallbackInfo) {
        if (ModItemStack.isBroken(pItem.itemStack())) {
            pCallbackInfo.cancel();
        }
    }
}
