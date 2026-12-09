package darkorg.betterdurability.common.config;

import darkorg.betterdurability.common.BetterDurability;
import darkorg.lightconfig.common.LightConfig;
import darkorg.lightconfig.common.api.ConfigBuilder;
import darkorg.lightconfig.common.api.ConfigRegistry;
import darkorg.lightconfig.common.api.ModConfig;
import darkorg.lightconfig.common.impl.value.DoubleValue;
import darkorg.lightconfig.common.impl.value.ListStringValue;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import org.apache.commons.lang3.tuple.Pair;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class BetterDurabilityConfig {
    public static final Gameplay GAMEPLAY;
    public static final ModConfig GAMEPLAY_SPEC;

    static {
        final Pair<Gameplay, ModConfig> gameplay = ConfigRegistry.configureServer(BetterDurability.MOD_ID, "gameplay", Gameplay::new);
        GAMEPLAY = gameplay.getLeft();
        GAMEPLAY_SPEC = gameplay.getRight();
    }

    public static void registerAll() {
        LightConfig.register(GAMEPLAY_SPEC);
    }

    public static final class Gameplay {
        public final DoubleValue defaultItemDestroySpeed;
        public final DoubleValue defaultItemBrokenDestroySpeed;
        public final ListStringValue blacklist;

        public Gameplay(ConfigBuilder pBuilder) {
            this.defaultItemDestroySpeed = pBuilder.defineInRange("defaultItemDestroySpeed", 1.0D, 1.0D, Double.MAX_VALUE,
                    "Change the default vanilla item destroy speed. This value should always be higher than defaultItemBrokenDestroySpeed.");

            this.defaultItemBrokenDestroySpeed = pBuilder.defineInRange("defaultItemBrokenDestroySpeed", 0.0D, 0.0D, Double.MAX_VALUE,
                    "Destroy speed of a broken item. 0.0 means broken items cannot break blocks. Values above 0.0 let them break blocks at that speed; 1.0 behaves like a bare hand. Broken items never harvest blocks that require the correct tool.");

            this.blacklist = pBuilder.defineList("blacklist",
                    List.of("minecraft:carrot_on_a_stick", "minecraft:warped_fungus_on_a_stick"),
                    "Items in this list follow vanilla durability logic. Accepts item IDs.");
        }
    }

    private static List<String> cachedBlacklistSource;
    private static Set<Item> cachedBlacklist = Set.of();

    public static boolean isBlacklisted(Item pItem) {
        List<String> source = GAMEPLAY.blacklist.get();
        if (source != cachedBlacklistSource) {
            cachedBlacklistSource = source;
            cachedBlacklist = parseItemList(source);
        }
        return cachedBlacklist.contains(pItem);
    }

    private static Set<Item> parseItemList(List<String> pEntries) {
        Set<Item> items = new HashSet<>();
        for (String rawEntry : pEntries) {
            String entry = rawEntry == null ? "" : rawEntry.trim();
            if (entry.isEmpty()) {
                continue;
            }

            ResourceLocation id = ResourceLocation.tryParse(entry);
            if (id == null) {
                BetterDurability.LOGGER.warn("Cannot parse malformed item in [blacklist]: [{}]", rawEntry);
                continue;
            }

            Item item = BuiltInRegistries.ITEM.get(id);
            if (item == null) {
                BetterDurability.LOGGER.warn("Unknown item in [blacklist]: [{}]", rawEntry);
                continue;
            }
            items.add(item);
        }
        return items;
    }
}
