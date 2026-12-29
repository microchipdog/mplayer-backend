package com.microchipdog.mplayer.integration.yt.service;

import java.time.Duration;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.microchipdog.mplayer.catalog.model.dto.TrackDto;
import com.microchipdog.mplayer.integration.yt.YoutubeClient;
import com.microchipdog.mplayer.integration.yt.model.YoutubeSnippet;
import com.microchipdog.mplayer.integration.yt.model.search.YoutubeSearchItem;
import com.microchipdog.mplayer.integration.yt.model.search.YoutubeSearchResponse;
import com.microchipdog.mplayer.integration.yt.model.search.YoutubeVideoId;
import com.microchipdog.mplayer.integration.yt.model.video.YoutubeContentDetails;
import com.microchipdog.mplayer.integration.yt.model.video.YoutubeVideoItem;
import com.microchipdog.mplayer.integration.yt.model.video.YoutubeVideoResponse;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.anyList;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class YoutubeSearchStrategyTest {
    private final YoutubeClient client = mock(YoutubeClient.class);
    private final YoutubeSearchStrategy strategy = new YoutubeSearchStrategy(client);

    @Test
    void search_noResults_skipsVideoRequest() {
        when(client.search("unknown")).thenReturn(new YoutubeSearchResponse(null, List.of()));

        List<TrackDto> tracks = strategy.search("unknown");

        assertThat(tracks).isEmpty();
        verify(client, never()).getVideos(anyList());
    }

    @Test
    void search_partialVideoResponse_preservesSearchOrder() {
        List<YoutubeSearchItem> results = List.of(result("a"), result("b"), result("c"));
        List<YoutubeVideoItem> videos = List.of(video("c", "Third"), video("a", "First"));
        when(client.search("test")).thenReturn(new YoutubeSearchResponse(null, results));
        when(client.getVideos(List.of("a", "b", "c"))).thenReturn(new YoutubeVideoResponse(videos));

        List<TrackDto> tracks = strategy.search("test");

        assertThat(tracks).extracting(TrackDto::title).containsExactly("First", "Third");
    }

    private YoutubeSearchItem result(String id) {
        return new YoutubeSearchItem(new YoutubeVideoId(id), null);
    }

    private YoutubeVideoItem video(String id, String title) {
        YoutubeSnippet snippet = new YoutubeSnippet(title, "Channel", null);
        YoutubeContentDetails details = new YoutubeContentDetails(Duration.ofMinutes(2));
        return new YoutubeVideoItem(id, snippet, details);
    }
}
