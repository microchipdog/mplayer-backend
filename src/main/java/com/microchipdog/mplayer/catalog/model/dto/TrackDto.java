package com.microchipdog.mplayer.catalog.model.dto;

import java.util.UUID;

import com.microchipdog.mplayer.catalog.model.Provider;
import com.microchipdog.mplayer.catalog.model.Track;

public record TrackDto(
    UUID id,
    int externalId,
    Provider provider,
    String title,
    String artist,
    int duration,
    String artUrl
) {
    public TrackDto(Track track) {
        this(
            track.getId(),
            track.getExternalId(),
            track.getProvider(),
            track.getTitle(),
            track.getArtist(),
            track.getDuration(),
            track.getArtUrl()
        );
    }
}
