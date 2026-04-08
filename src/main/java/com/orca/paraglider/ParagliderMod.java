package com.orca.paraglider;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ParagliderMod implements ModInitializer {
    public static final String MOD_ID = "paraglider";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.register();
        ServerTickHandler.register();
        LOGGER.info("Paraglider Mod initialized!");
    }
}
