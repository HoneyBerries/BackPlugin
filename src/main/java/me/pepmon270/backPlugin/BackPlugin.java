package me.pepmon270.backPlugin;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class BackPlugin extends JavaPlugin {

    // Store player last locations
    private final Map<String, Location> lastLocations = new HashMap<>();

    @Override
    public void onEnable() {
        getLogger().info("BackPlugin enabled!");
        Objects.requireNonNull(getCommand("back")).setExecutor((sender, command, label, args) -> {
            if (sender instanceof Player player) {

                // Check if player has a last location stored
                if (lastLocations.containsKey(player.getName())) {
                    Location lastLocation = lastLocations.get(player.getName());
                    player.teleport(lastLocation);
                    player.sendMessage("You have been teleported back to your last location.");
                } else {
                    player.sendMessage("You have no last location to return to.");
                }
            } else {
                sender.sendMessage("Only players can use this command.");
            }
            return true;
        });

        // Store last location when the player moves
        Bukkit.getScheduler().runTask(this, () -> {
            Bukkit.getServer().getPluginManager().registerEvents(new Listener() {
                @EventHandler
                public void onPlayerMove(PlayerMoveEvent event) {
                    Player player = event.getPlayer();
                    if (!event.getFrom().equals(event.getTo())) {
                        lastLocations.put(player.getName(), event.getTo());
                    }
                }
            }, this);
        });
    }

    @Override
    public void onDisable() {
        getLogger().info("BackPlugin disabled.");
    }
}
