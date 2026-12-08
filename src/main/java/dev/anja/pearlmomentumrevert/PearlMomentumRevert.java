package dev.anja.pearlmomentumrevert;

import io.papermc.paper.entity.TeleportFlag;
import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class PearlMomentumRevert extends JavaPlugin implements Listener {
    private final Set<UUID> reissuingTeleport = new HashSet<>();

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("Enabled: preserving X/Y/Z velocity on ender-pearl teleports.");
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPearlTeleport(PlayerTeleportEvent event) {
        if (event.getCause() != PlayerTeleportEvent.TeleportCause.ENDER_PEARL) {
            return;
        }

        UUID playerId = event.getPlayer().getUniqueId();
        if (reissuingTeleport.contains(playerId)) {
            return;
        }

        Location destination = event.getTo();
        if (destination == null) {
            return;
        }

        // Replace the vanilla pearl teleport with the same destination,
        // explicitly marking all three velocity axes as relative.
        event.setCancelled(true);
        reissuingTeleport.add(playerId);
        try {
            boolean success = event.getPlayer().teleport(
                    destination,
                    PlayerTeleportEvent.TeleportCause.ENDER_PEARL,
                    TeleportFlag.Relative.VELOCITY_X,
                    TeleportFlag.Relative.VELOCITY_Y,
                    TeleportFlag.Relative.VELOCITY_Z
            );
            if (!success) {
                getLogger().warning("Could not reissue ender-pearl teleport for " + event.getPlayer().getName());
            }
        } finally {
            reissuingTeleport.remove(playerId);
        }
    }
}
