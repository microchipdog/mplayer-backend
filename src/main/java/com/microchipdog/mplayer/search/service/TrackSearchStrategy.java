package com.microchipdog.mplayer.search.service;

import java.util.List;

import com.microchipdog.mplayer.catalog.model.Provider;
import com.microchipdog.mplayer.catalog.model.dto.TrackDto;

public interface TrackSearchStrategy {
    Provider getProvider();

    List<TrackDto> search(String query);
}
