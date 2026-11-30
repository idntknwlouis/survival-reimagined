package net.mcreator.survivalreimagined.item;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;

import java.util.List;

public class CompatTooltipItem extends Item {
    private static final TagKey<Item> INCOMPLETE = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "compat/incomplete"));
    private static final TagKey<Item> CREATE = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "compat/create"));
    private static final TagKey<Item> REGIONS_UNEXPLORED = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("survival_reimagined", "compat/regions_unexplored"));

    public CompatTooltipItem(Properties properties) {
        super(properties);
    }

    public static void appendCompatTooltip(ItemStack stack, List<Component> tooltip) {
        boolean requiresRegionsUnexplored = stack.is(REGIONS_UNEXPLORED);

        // Regions Unexplored items can also be in the generic incomplete tag.
        // Prefer the specific dependency so a single item never shows two requirements.
        if (requiresRegionsUnexplored) {
            if (!FabricLoader.getInstance().isModLoaded("regions_unexplored")) {
                tooltip.add(Component.literal("Requires Regions Unexplored").withStyle(ChatFormatting.DARK_RED));
            }
            return;
        }

        if (stack.is(INCOMPLETE) && !FabricLoader.getInstance().isModLoaded("biomesoplenty")) {
            tooltip.add(Component.literal("Requires Biomes 'o' Plenty").withStyle(ChatFormatting.DARK_RED));
        }

        if (stack.is(CREATE) && !FabricLoader.getInstance().isModLoaded("create")) {
            tooltip.add(Component.literal("Requires Create").withStyle(ChatFormatting.DARK_RED));
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        appendCompatTooltip(stack, tooltip);
    }
}
