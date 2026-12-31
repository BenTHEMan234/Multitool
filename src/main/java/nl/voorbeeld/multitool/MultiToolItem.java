package nl.voorbeeld.multitool;

import java.util.List;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class MultiToolItem extends Item {
    public MultiToolItem(Properties properties) {
        super(properties);
    }

    public static Properties properties() {
        HolderGetter<Block> blocks = BuiltInRegistries.acquireBootstrapRegistrationLookup(BuiltInRegistries.BLOCK);
        float speed = 9.0F; // netherite-snelheid
        Tool tool = new Tool(List.of(
                Tool.Rule.minesAndDrops(HolderSet.direct(Blocks.COBWEB.builtInRegistryHolder()), 15.0F),
                Tool.Rule.minesAndDrops(blocks.getOrThrow(BlockTags.MINEABLE_WITH_PICKAXE), speed),
                Tool.Rule.minesAndDrops(blocks.getOrThrow(BlockTags.MINEABLE_WITH_AXE), speed),
                Tool.Rule.minesAndDrops(blocks.getOrThrow(BlockTags.MINEABLE_WITH_SHOVEL), speed),
                Tool.Rule.minesAndDrops(blocks.getOrThrow(BlockTags.MINEABLE_WITH_HOE), speed)
        ), 1.0F, 1, true);

        return new Properties()
                .sword(ToolMaterial.NETHERITE, 5.0F, -2.4F)
                .component(DataComponents.TOOL, tool)
                .durability(4000)
                .fireResistant();
    }

    // Rechtermuisknop: bijl, dan schep, dan schoffel. Sluipen = schoffel.
    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (context.getPlayer() != null && context.getPlayer().isShiftKeyDown()) {
            return Items.NETHERITE_HOE.useOn(context);
        }
        InteractionResult result = Items.NETHERITE_AXE.useOn(context);
        if (result == InteractionResult.PASS) result = Items.NETHERITE_SHOVEL.useOn(context);
        if (result == InteractionResult.PASS) result = Items.NETHERITE_HOE.useOn(context);
        return result;
    }
}
