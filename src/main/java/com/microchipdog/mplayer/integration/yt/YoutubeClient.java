package com.microchipdog.mplayer.integration.yt;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.microchipdog.mplayer.integration.yt.model.search.YoutubeSearchResponse;
import com.microchipdog.mplayer.integration.yt.model.video.YoutubeVideoResponse;

@Component
public class YoutubeClient {
    private final RestClient restClient;

    public YoutubeClient(RestClient youtubeRestClient) {
        this.restClient = youtubeRestClient;
    }

    public YoutubeSearchResponse search(String query) {
        return restClient.get()
            .uri(uriBuilder -> uriBuilder
                .path("/search")
                .queryParam("part", "snippet")
                .queryParam("q", query)
                .queryParam("type", "video")
                .queryParam("videoCategoryId", "10") //music
                .queryParam("videoEmbeddable", "true")
                .queryParam("maxResults", 10)
                .build())
            .retrieve()
            .body(YoutubeSearchResponse.class);
    }

    public YoutubeVideoResponse getVideos(List<String> videoIds) {
        if (videoIds.isEmpty()) {
            return new YoutubeVideoResponse(List.of());
        }
        // api restriction
        if (videoIds.size() > 50) {
            throw new IllegalArgumentException("Expected at most 50 video IDs");
        }

        return restClient.get()
            .uri(uriBuilder -> uriBuilder
                .path("/videos")
                .queryParam("part", "snippet,contentDetails")
                .queryParam("id", String.join(",", videoIds))
                .build())
            .retrieve()
            .body(YoutubeVideoResponse.class);
    }
}
