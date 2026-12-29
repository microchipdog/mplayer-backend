package com.microchipdog.mplayer.search.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.microchipdog.mplayer.catalog.model.Provider;
import com.microchipdog.mplayer.catalog.model.dto.TrackDto;
import com.microchipdog.mplayer.search.exception.UnsupportedProviderException;

@Service
public class SearchService {
    private final Map<Provider, TrackSearchStrategy> strategies = new HashMap<>();

    public SearchService(List<TrackSearchStrategy> strategies) {
        for (TrackSearchStrategy strategy : strategies) {
            Provider provider = strategy.getProvider();
            if (this.strategies.containsKey(provider)) {
                throw new IllegalStateException("Duplicate search strategy for " + provider);
            }
            this.strategies.put(provider, strategy);
        }
    }

    public List<TrackDto> search(String query, Provider provider) {
        TrackSearchStrategy strategy = strategies.get(provider);
        if (strategy == null) {
            throw new UnsupportedProviderException(provider);
        }
        return strategy.search(query);
    }
}
