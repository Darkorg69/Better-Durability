package darkorg.betterdurability.common.mixin;

import darkorg.betterdurability.common.impl.ModItemStack;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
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
    @ModifyVariable(method = "hurt", argsOnly = true, at = @At(value = "CONSTANT", args = "floatValue=0.75"))
    private float BetterDurability$hurt(float value) {
        return ModItemStack.isBroken(this.getItemBySlot(EquipmentSlot.HEAD)) ? value / 0.75F : value;
    }

    /**
     * Prevent shield from blocking if broken.
     */
    @Inject(method = "isBlocking()Z", cancellable = true, at = @At(value = "HEAD"))
    private void BetterDurability$isBlocking(CallbackInfoReturnable<Boolean> pCallbackInfoReturnable) {
        if (this.isUsingItem() && !this.useItem.isEmpty()) {
            Item item = this.useItem.getItem();
            boolean isUsingShield = item.getUseAnimation(this.useItem) == UseAnim.BLOCK;
            if (isUsingShield) {
                if (ModItemStack.isBroken(this.useItem)) {
                    pCallbackInfoReturnable.setReturnValue(false);
                    pCallbackInfoReturnable.cancel();
                }
            }
        }
    }
}
