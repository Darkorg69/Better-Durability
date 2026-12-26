package darkorg.betterdurability.common.mixin;

import darkorg.betterdurability.common.impl.ModItemStack;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.effects.DamageEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DamageEntity.class)
public class MixinDamageEntity {
    /**
     * Prevent Thorns damage from a broken armor piece.
     */
    @Inject(method = "apply", at = @At(value = "HEAD"), cancellable = true)
    private void BetterDurability$apply(ServerLevel serverLevel, int enchantmentLevel, EnchantedItemInUse item, Entity entity, Vec3 position, CallbackInfo pCallbackInfo) {
        DamageEntity effect = (DamageEntity) (Object) this;
        if (effect.damageType().is(DamageTypes.THORNS) && ModItemStack.isBroken(item.itemStack())) {
            pCallbackInfo.cancel();
        }
    }
}
