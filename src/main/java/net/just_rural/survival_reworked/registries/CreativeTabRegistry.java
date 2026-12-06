package net.just_rural.survival_reworked.registries;

import net.just_rural.survival_reworked.SurvivalReworked;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CreativeTabRegistry {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SurvivalReworked.MOD_ID);
    public static final Supplier<CreativeModeTab> SIMPLE_CITIES = CREATIVE_MODE_TAB.register("survival_reworked_main",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ItemRegistry.TEMPLATE.get()))
                    .title(Component.translatable("creativetab.sr.tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ItemRegistry.TEMPLATE.get());
                        output.accept(BlockRegistry.TEMPLATE_BLOCK.get());

                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}