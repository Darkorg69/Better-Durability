package darkorg.betterdurability.neoforge;

import darkorg.betterdurability.common.BetterDurability;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(BetterDurability.MOD_ID)
public final class BetterDurabilityNeoForge {
    public BetterDurabilityNeoForge(IEventBus pModEventBus, ModContainer pModContainer) {
        BetterDurability.init();
    }
}
