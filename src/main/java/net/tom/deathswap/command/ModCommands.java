package net.tom.deathswap.command;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.tom.deathswap.JustDeathSwap;

import static net.minecraft.server.command.CommandManager.literal;

public class ModCommands {

    public static void registerCommands() {
        JustDeathSwap.LOGGER.info("Registering Commands for " + JustDeathSwap.MOD_ID + "...");

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(
                    literal("justdeathswap")
                            .executes(context -> {
                                context.getSource().sendMessage(Text.literal("§2       JustDeathSwap\n§4-----------------------\n§2Start the DeathSwap with §4/justdeathswap start §2 or\nchange the settings with §4/justdeathswap edit <setting>§2.\n§4-----------------------"));
                                return 1;
                            })
            );
        });
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(
                    literal("justdeathswap")
                            .then(literal("start")
                                    .executes(context -> {
                                        context.getSource().getServer().getPlayerManager().getPlayerList().forEach(player -> {
                                            player.sendMessage(
                                                    Text.literal("§4DeathSwap Started! Make traps!"), true
                                            );
                                        });
                                        return 1;
                                    }))
                            .then(literal("edit")
                                    .then(literal("interval")))
            );
        });
    }
}
