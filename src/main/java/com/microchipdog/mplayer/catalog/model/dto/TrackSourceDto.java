package com.microchipdog.mplayer.catalog.model.dto;

import java.util.UUID;

import com.microchipdog.mplayer.catalog.model.Provider;
import com.microchipdog.mplayer.catalog.model.TrackSource;

public record TrackSourceDto(
    UUID id,
    UUID trackId,
    Provider provider,
    String externalId,
    String url
) {
    public TrackSourceDto(TrackSource trackSource) {
        this(
            trackSource.getId(),
            trackSource.getTrack().getId(),
            trackSource.getProvider(),
            trackSource.getExternalId(),
            trackSource.getUrl()
        );
    }
}