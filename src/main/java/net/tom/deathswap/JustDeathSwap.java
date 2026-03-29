package net.tom.deathswap;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.text.Text;
import net.tom.deathswap.command.ModCommands;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.minecraft.server.command.CommandManager.literal;

public class JustDeathSwap implements ModInitializer {
	public static final String MOD_ID = "deathswap";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		JustDeathSwap.LOGGER.info("__________________________________");
		JustDeathSwap.LOGGER.info("|          Just DeathSwap        |");
		JustDeathSwap.LOGGER.info("|            ----------          |");
		JustDeathSwap.LOGGER.info("|          Play DeathSwap        |");
		JustDeathSwap.LOGGER.info("|         with your Friends      |");
		JustDeathSwap.LOGGER.info("|                                |");
		JustDeathSwap.LOGGER.info("");

		ModCommands.registerCommands();

		JustDeathSwap.LOGGER.info("");
		JustDeathSwap.LOGGER.info("|              Done!             |");
		JustDeathSwap.LOGGER.info("|________________________________|");
	}
}