package darkorg.betterdurability.common.event;

import darkorg.betterdurability.common.impl.ModItemStack;
import darkorg.betterdurability.common.registry.ModComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public abstract class ModClientEvents {
    public static void onItemTooltip(ItemStack pItemStack, TooltipFlag pTooltipFlag, List<Component> pComponents) {
        onItemTooltip(pItemStack, null, pTooltipFlag, pComponents);
    }

    public static void onItemTooltip(ItemStack pItemStack, Item.TooltipContext pTooltipContext, TooltipFlag pTooltipFlag, List<Component> pComponents) {
        if (pItemStack.isDamageableItem()) {
            if (!pTooltipFlag.isAdvanced()) {
                pComponents.add(Component.translatable("item.durability", pItemStack.getMaxDamage() - pItemStack.getDamageValue(), pItemStack.getMaxDamage()));
            }

            if (ModItemStack.isBroken(pItemStack)) {
                pComponents.add(0, Component.empty().append(ModComponents.BROKEN).withStyle(ChatFormatting.RED));
            }
        }
    }
}