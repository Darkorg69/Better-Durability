package darkorg.betterdurability.common.mixin;

import darkorg.betterdurability.common.api.UnbreakableItemStack;
import darkorg.betterdurability.common.config.BetterDurabilityConfig;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.apache.commons.lang3.function.TriConsumer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

@Mixin(ItemStack.class)
public abstract class MixinItemStack implements UnbreakableItemStack {
    /**
     * @return True, if item is broken.
     */
    @Override
    public boolean betterDurability$isBroken() {
        ItemStack itemStack = (ItemStack) (Object) this;
        if (itemStack.isDamageableItem()) {
            if (!itemStack.isDamaged()) {
                return false;
            } else {
                int damageValue = itemStack.getDamageValue();
                int maxDamage = itemStack.getMaxDamage();
                return damageValue + 1 >= maxDamage;
            }
        } else {
            return false;
        }
    }

    /**
     * Prevent a broken item from being damaged further (delegating overload, shared by Fabric and NeoForge).
     */
    @Inject(method = "hurtAndBreak(ILnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/EquipmentSlot;)V", at = @At(value = "HEAD"), cancellable = true)
    private void BetterDurability$hurtAndBreakLiving(int pAmount, LivingEntity pEntity, EquipmentSlot pSlot, CallbackInfo pCallbackInfo) {
        ItemStack itemStack = (ItemStack) (Object) this;
        if (!BetterDurabilityConfig.isBlacklisted(itemStack.getItem()) && this.betterDurability$isBroken()) {
            pCallbackInfo.cancel();
        }
    }

    /**
     * Discard destroy speed.
     */
    @Inject(method = "getDestroySpeed", at = @At(value = "HEAD"), cancellable = true)
    public void BetterDurability$getDestroySpeed(BlockState pBlockState, CallbackInfoReturnable<Float> pCallbackInfoReturnable) {
        if (this.betterDurability$isBroken()) {
            float defaultItemBrokenSpeed = BetterDurabilityConfig.GAMEPLAY.defaultItemBrokenDestroySpeed.get().floatValue();
            pCallbackInfoReturnable.setReturnValue(defaultItemBrokenSpeed);
        }
    }

    /**
     * Discard harvest check.
     */
    @Inject(method = "isCorrectToolForDrops", at = @At(value = "HEAD"), cancellable = true)
    public void BetterDurability$isCorrectToolForDrops(BlockState pBlockState, CallbackInfoReturnable<Boolean> pCallbackInfoReturnable) {
        if (this.betterDurability$isBroken()) {
            pCallbackInfoReturnable.setReturnValue(false);
        }
    }

    /**
     * Discard attribute modifiers.
     */
    @Inject(method = "forEachModifier(Lnet/minecraft/world/entity/EquipmentSlotGroup;Lorg/apache/commons/lang3/function/TriConsumer;)V", at = @At(value = "HEAD"), cancellable = true)
    private void BetterDurability$forEachModifierGroup(EquipmentSlotGroup pSlotGroup, TriConsumer<?, ?, ?> pConsumer, CallbackInfo pCallbackInfo) {
        if (this.betterDurability$isBroken()) {
            pCallbackInfo.cancel();
        }
    }

    @Inject(method = "forEachModifier(Lnet/minecraft/world/entity/EquipmentSlot;Ljava/util/function/BiConsumer;)V", at = @At(value = "HEAD"), cancellable = true)
    private void BetterDurability$forEachModifierSlot(EquipmentSlot pSlot, BiConsumer<?, ?> pConsumer, CallbackInfo pCallbackInfo) {
        if (this.betterDurability$isBroken()) {
            pCallbackInfo.cancel();
        }
    }
}
