package com.microchipdog.mplayer.catalog.model.dto;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import com.microchipdog.mplayer.catalog.model.Track;

public record TrackDto(
    UUID id,
    Set<TrackSourceDto> sources,
    String title,
    Set<ArtistDto> artists,
    int duration,
    String artUrl
) {
    public TrackDto(Track track) {
        this(
            track.getId(),

            track.getSources().stream()
            .map(TrackSourceDto::new)
            .collect(Collectors.toSet()),
            
            track.getTitle(),
            
            track.getArtists().stream()
            .map(ArtistDto::new)
            .collect(Collectors.toSet()),
            
            track.getDuration(),
            track.getArtUrl()
        );
    }
}
