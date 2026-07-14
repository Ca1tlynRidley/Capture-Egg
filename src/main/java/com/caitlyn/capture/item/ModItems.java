package com.caitlyn.capture.item;

import com.caitlyn.capture.CaptureEgg;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item CAPTURE_EGG = registerItem("capture_egg",
            new CaptureEggItem(new FabricItemSettings().maxCount(1)));

    private static Item registerItem(String path, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(CaptureEgg.MOD_ID, path), item);
    }

    public static void registerModItems() {
        // Referencing the class here is enough to trigger its static initializer above.
        CaptureEgg.LOGGER.info("Registering items for " + CaptureEgg.MOD_ID);
    }
}
