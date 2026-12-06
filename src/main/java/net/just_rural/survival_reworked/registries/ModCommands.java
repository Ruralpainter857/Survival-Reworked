package net.just_rural.survival_reworked.registries;

import com.mojang.brigadier.CommandDispatcher;
import net.just_rural.survival_reworked.SurvivalReworked;
import net.minecraft.commands.CommandSourceStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber(modid = SurvivalReworked.MOD_ID)
public class ModCommands {




    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event){
        register(event.getDispatcher());
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {

    }
}
