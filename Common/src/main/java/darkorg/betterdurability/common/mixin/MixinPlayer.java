package darkorg.betterdurability.common.mixin;

import darkorg.betterdurability.common.impl.ModItemStack;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class MixinPlayer {
    /**
     * Prevent water-breathing from a broken turtle helmet.
     */
    @Inject(method = "turtleHelmetTick", at = @At(value = "HEAD"), cancellable = true)
    private void BetterDurability$turtleHelmetTick(CallbackInfo pCallbackInfo) {
        Player player = (Player) (Object) this;
        if (ModItemStack.isBroken(player.getItemBySlot(EquipmentSlot.HEAD))) {
            pCallbackInfo.cancel();
        }
    }
}
