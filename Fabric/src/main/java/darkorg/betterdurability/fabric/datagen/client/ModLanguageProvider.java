package darkorg.betterdurability.fabric.datagen.client;

import darkorg.betterdurability.common.registry.ModComponents;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModLanguageProvider extends FabricLanguageProvider {
    public ModLanguageProvider(FabricDataOutput pOutput, CompletableFuture<HolderLookup.Provider> pProvider) {
        super(pOutput, pProvider);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider pProvider, TranslationBuilder pBuilder) {
        pBuilder.add(ModComponents.BROKEN.getString(), "Broken");
        pBuilder.add(ModComponents.DURABILITY.getString(), "Durability");
    }
}
