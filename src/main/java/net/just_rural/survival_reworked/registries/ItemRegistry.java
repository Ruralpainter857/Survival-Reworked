package net.just_rural.survival_reworked.registries;

import net.just_rural.survival_reworked.SurvivalReworked;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemRegistry {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SurvivalReworked.MOD_ID);
    //>-------------------------------------------------------
    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }

    public static final DeferredItem<Item> TEMPLATE = ITEMS.register("template", () -> new Item(
            new Item.Properties().durability(256)));
}

