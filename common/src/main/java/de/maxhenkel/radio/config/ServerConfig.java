package de.maxhenkel.radio.config;

import de.maxhenkel.configbuilder.ConfigBuilder;
import de.maxhenkel.configbuilder.ConfigEntry;
import de.maxhenkel.radio.Radio;
import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.Permissions;

import java.util.Optional;

public class ServerConfig {

    public final ConfigEntry<Double> radioRange;
    public final ConfigEntry<Integer> commandPermissionLevel;
    public final ConfigEntry<String> radioSkinUrl;
    public final ConfigEntry<Boolean> showMusicParticles;
    public final ConfigEntry<Long> musicParticleFrequency;

    public ServerConfig(ConfigBuilder builder) {
        radioRange = builder.doubleEntry(
                "radio_range",
                48D,
                1D,
                Double.MAX_VALUE,
                "The audible range of radios"
        );
        commandPermissionLevel = builder.integerEntry(
                "command_permission_level",
                0,
                0,
                Integer.MAX_VALUE,
                "The permission level required to use the radio command"
        );
        radioSkinUrl = builder.stringEntry(
                "radio_skin_url",
                "http://textures.minecraft.net/texture/148a8c55891dec76764449f57ba677be3ee88a06921ca93b6cc7c9611a7af",
                "The skin url for the radio block"
        );
        showMusicParticles = builder.booleanEntry(
                "show_music_particles",
                true,
                "Whether to show music particles"
        );
        musicParticleFrequency = builder.longEntry(
                "music_particle_frequency",
                2000L,
                500L,
                Long.MAX_VALUE,
                "The frequency of the music particles in milliseconds"
        );
    }

    // 0 (none) --> 4 (owner)
    public Optional<Permission> getMinimumPermission() {
        int level = this.commandPermissionLevel.get();

        return Optional.ofNullable(switch (level) {
            case 0 -> null;
            case 1 -> Permissions.COMMANDS_MODERATOR;
            case 2 -> Permissions.COMMANDS_GAMEMASTER;
            case 3 -> Permissions.COMMANDS_ADMIN;
            case 4 -> Permissions.COMMANDS_OWNER;

            // todo: add a way to block using the command entirely

            default -> {
                Radio.LOGGER.warn("Minimum permission level incorrectly configured for svc-radio command! Must be between 0-4");
                yield  Permissions.COMMANDS_GAMEMASTER;
            }
        });
    }

    public PermissionCheck getMinimumPermissionCheck() {
        Optional<Permission> basePermission = this.getMinimumPermission();

        return basePermission.isPresent()
                ? new PermissionCheck.Require(basePermission.get())
                : PermissionCheck.AlwaysPass.INSTANCE;
    }

}
