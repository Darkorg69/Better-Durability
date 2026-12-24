package darkorg.betterdurability.neoforge.event;

import darkorg.betterdurability.common.BetterDurability;
import darkorg.betterdurability.common.event.ModClientEvents;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

@EventBusSubscriber(modid = BetterDurability.MOD_ID, value = Dist.CLIENT)
public final class NeoForgeClientEvents {
    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent pEvent) {
        ModClientEvents.onItemTooltip(pEvent.getItemStack(), pEvent.getContext(), pEvent.getFlags(), pEvent.getToolTip());
    }
}
