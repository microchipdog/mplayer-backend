package com.microchipdog.mplayer.search.service;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.microchipdog.mplayer.catalog.model.Provider;
import com.microchipdog.mplayer.search.exception.UnsupportedProviderException;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class SearchServiceTest {
    @Test
    void search_multipleProviders_callsOnlySelectedStrategy() {
        TrackSearchStrategy youtube = mock(TrackSearchStrategy.class);
        TrackSearchStrategy spotify = mock(TrackSearchStrategy.class);
        
        when(youtube.getProvider()).thenReturn(Provider.YOUTUBE);
        when(spotify.getProvider()).thenReturn(Provider.SPOTIFY);
        
        SearchService service = new SearchService(List.of(youtube, spotify));

        service.search("underscores", Provider.SPOTIFY);

        verify(spotify).search("underscores");
        verify(youtube, never()).search(anyString());
    }

    @Test
    void search_unsupportedProvider_throwsUnsupportedProviderException() {
        SearchService service = new SearchService(List.of());

        assertThatThrownBy(() -> service.search("test", Provider.SPOTIFY))
            .isInstanceOf(UnsupportedProviderException.class)
            .hasMessageContaining("SPOTIFY");
    }

    @Test
    void constructor_duplicateProvider_rejectsConfiguration() {
        TrackSearchStrategy youtube = mock(TrackSearchStrategy.class);
        
        when(youtube.getProvider()).thenReturn(Provider.YOUTUBE);

        assertThatThrownBy(() -> new SearchService(List.of(youtube, youtube)))
            .isInstanceOf(IllegalStateException.class)
            .hasMessageContaining("YOUTUBE");
    }
}
