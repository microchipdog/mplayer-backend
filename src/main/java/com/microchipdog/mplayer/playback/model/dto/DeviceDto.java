package com.microchipdog.mplayer.playback.model.dto;

import java.util.Set;
import java.util.UUID;

import com.microchipdog.mplayer.catalog.model.Provider;
import com.microchipdog.mplayer.playback.model.Device;

public record DeviceDto(
    UUID id,
    int memberId,
    String name,
    Set<Provider> providers
) {
    public DeviceDto(Device device) {
        this(
            device.getId(),
            device.getMemberId(),
            device.getName(),
            Set.copyOf(device.getProviders())
        );
    }
}
