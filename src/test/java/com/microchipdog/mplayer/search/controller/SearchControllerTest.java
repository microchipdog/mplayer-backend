package com.microchipdog.mplayer.search.controller;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.RestClientException;

import com.microchipdog.mplayer.catalog.model.Provider;
import com.microchipdog.mplayer.catalog.model.dto.TrackDto;
import com.microchipdog.mplayer.search.exception.UnsupportedProviderException;
import com.microchipdog.mplayer.search.service.SearchService;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SearchController.class)
class SearchControllerTest {
    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private SearchService searchService;

    @Test
    void search_validQuery_returnsTracks() throws Exception {
        TrackDto track = new TrackDto(null, Set.of(), "Title", Set.of(), 140, null);
        when(searchService.search("test", Provider.YOUTUBE)).thenReturn(List.of(track));

        mvc.perform(get("/api/v1/search").param("query", " test ").param("provider", "YOUTUBE"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].title").value("Title"))
            .andExpect(jsonPath("$[0].duration").value(140));
    }

    @Test
    void search_noResults_returnsEmptyArray() throws Exception {
        when(searchService.search("test", Provider.YOUTUBE)).thenReturn(List.of());

        mvc.perform(get("/api/v1/search?query=test&provider=YOUTUBE"))
            .andExpect(status().isOk())
            .andExpect(content().json("[]"));
    }

    @Test
    void search_blankQuery_returnsBadRequest() throws Exception {
        mvc.perform(get("/api/v1/search").param("query", "  ").param("provider", "YOUTUBE"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.status").value(400));

        verifyNoInteractions(searchService);
    }

    @Test
    void search_unknownProvider_returnsBadRequest() throws Exception {
        mvc.perform(get("/api/v1/search?query=test&provider=UNKNOWN"))
            .andExpect(status().isBadRequest());

        verifyNoInteractions(searchService);
    }

    @Test
    void search_unsupportedProvider_returnsBadRequest() throws Exception {
        when(searchService.search("test", Provider.SPOTIFY))
            .thenThrow(new UnsupportedProviderException(Provider.SPOTIFY));

        mvc.perform(get("/api/v1/search?query=test&provider=SPOTIFY"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.detail").value("Unsupported search provider: SPOTIFY"));
    }

    @Test
    void search_providerFailure_returnsBadGateway() throws Exception {
        when(searchService.search("test", Provider.YOUTUBE)).thenThrow(new RestClientException("timeout"));

        mvc.perform(get("/api/v1/search?query=test&provider=YOUTUBE"))
            .andExpect(status().isBadGateway())
            .andExpect(jsonPath("$.detail").value("External provider request failed"));
    }
}
