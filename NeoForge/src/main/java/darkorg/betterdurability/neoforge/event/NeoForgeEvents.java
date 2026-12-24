package darkorg.betterdurability.neoforge.event;

import darkorg.betterdurability.common.BetterDurability;
import darkorg.betterdurability.common.event.ModEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = BetterDurability.MOD_ID)
public final class NeoForgeEvents {
    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock pEvent) {
        Player player = pEvent.getEntity();
        cancelIfHandled(pEvent, ModEvents.onRightClickBlock(player, pEvent.getLevel(), pEvent.getHand(), null));
    }

    @SubscribeEvent
    public static void onRightClickEntity(PlayerInteractEvent.EntityInteract pEvent) {
        Player player = pEvent.getEntity();
        cancelIfHandled(pEvent, ModEvents.onRightClickEntity(player, pEvent.getLevel(), pEvent.getHand(), pEvent.getTarget(), null));
    }

    @SubscribeEvent
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem pEvent) {
        Player player = pEvent.getEntity();
        cancelIfHandled(pEvent, ModEvents.onRightClickItem(player, pEvent.getLevel(), pEvent.getHand()).getResult());
    }

    private static void cancelIfHandled(PlayerInteractEvent.RightClickBlock pEvent, InteractionResult pResult) {
        pEvent.setCancellationResult(pResult);
        if (pResult != InteractionResult.PASS) {
            pEvent.setCanceled(true);
        }
    }

    private static void cancelIfHandled(PlayerInteractEvent.EntityInteract pEvent, InteractionResult pResult) {
        pEvent.setCancellationResult(pResult);
        if (pResult != InteractionResult.PASS) {
            pEvent.setCanceled(true);
        }
    }

    private static void cancelIfHandled(PlayerInteractEvent.RightClickItem pEvent, InteractionResult pResult) {
        pEvent.setCancellationResult(pResult);
        if (pResult != InteractionResult.PASS) {
            pEvent.setCanceled(true);
        }
    }
}
