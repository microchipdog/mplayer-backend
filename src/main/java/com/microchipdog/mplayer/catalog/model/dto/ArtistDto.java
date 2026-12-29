package com.microchipdog.mplayer.catalog.model.dto;

import com.microchipdog.mplayer.catalog.model.Artist;

public record ArtistDto(
    Integer id,
    String username,
    String pfpUrl
) {
    public ArtistDto(Artist artist) {
        this(
            artist.getId(),
            artist.getUsername(),
            artist.getPfpUrl()
        );
    }
}

