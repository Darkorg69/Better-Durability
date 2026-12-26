package darkorg.betterdurability.common.mixin;

import darkorg.betterdurability.common.impl.ModItemStack;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity {
    @Shadow
    protected ItemStack useItem;

    @Shadow
    public abstract ItemStack getItemBySlot(EquipmentSlot pSlot);

    @Shadow
    public abstract boolean isUsingItem();

    /**
     * Increase damage dealt from {@link net.minecraft.tags.DamageTypeTags#DAMAGES_HELMET} if helmet is broken.
     */
    @ModifyVariable(method = "hurtServer", argsOnly = true, at = @At(value = "CONSTANT", args = "floatValue=0.75"), name = "damage")
    private float BetterDurability$hurt(float damage) {
        return ModItemStack.isBroken(this.getItemBySlot(EquipmentSlot.HEAD)) ? damage / 0.75F : damage;
    }

    /**
     * Prevent shield from blocking if broken.
     */
    @Inject(method = "getItemBlockingWith", at = @At("HEAD"), cancellable = true)
    private void BetterDurability$getItemBlockingWith(CallbackInfoReturnable<ItemStack> pCallbackInfoReturnable) {
        if (this.isUsingItem() && !this.useItem.isEmpty() && ModItemStack.isBroken(this.useItem)) {
            pCallbackInfoReturnable.setReturnValue(null);
        }
    }
}
