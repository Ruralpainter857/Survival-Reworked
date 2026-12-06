package net.just_rural.survival_reworked.registries;

import net.just_rural.survival_reworked.SurvivalReworked;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = SurvivalReworked.MOD_ID, value = Dist.CLIENT)
public class ModKeyBinds {

    /*public static final KeyMapping OPEN_CITY_GUI = new KeyMapping(
            "key.scities.open_city_gui",
            GLFW.GLFW_KEY_C,
            "key.categories.scities"
    );*/

    @SubscribeEvent
    public static void onRegisterKeyBind(RegisterKeyMappingsEvent event){
        //event.register();
        //event.register(OPEN_CITY_GUI);
    }

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        if (Minecraft.getInstance().level == null) return;
    }
}

