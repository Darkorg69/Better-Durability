package darkorg.betterdurability.neoforge;

import darkorg.betterdurability.common.BetterDurability;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(value = BetterDurability.MOD_ID, dist = Dist.CLIENT)
public final class BetterDurabilityNeoForgeClient {
    public BetterDurabilityNeoForgeClient(ModContainer pModContainer) {
        BetterDurability.initClient();
    }
}
