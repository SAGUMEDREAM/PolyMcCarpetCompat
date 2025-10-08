package cc.thonly.polymc_compat;

import net.fabricmc.api.ModInitializer;

import net.minecraft.server.network.EntityTrackerEntry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.transformer.meta.MixinMerged;

import java.lang.reflect.Field;

public class PolyMcCarpetCompat implements ModInitializer {
	public static final String MOD_ID = "polymc-carpet-compat";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

	}
}