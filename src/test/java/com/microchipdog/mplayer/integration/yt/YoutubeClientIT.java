package com.microchipdog.mplayer.integration.yt.mplayer.integration.yt;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.restclient.autoconfigure.RestClientAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

import com.microchipdog.mplayer.integration.yt.YoutubeClient;
import com.microchipdog.mplayer.integration.yt.config.YouTubeConfig;
import com.microchipdog.mplayer.integration.yt.model.search.YoutubeSearchItem;
import com.microchipdog.mplayer.integration.yt.model.search.YoutubeSearchResponse;
import com.microchipdog.mplayer.integration.yt.model.video.YoutubeVideoItem;
import com.microchipdog.mplayer.integration.yt.model.video.YoutubeVideoResponse;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = {
    RestClientAutoConfiguration.class,
    YouTubeConfig.class,
    YoutubeClient.class
}, webEnvironment = SpringBootTest.WebEnvironment.NONE)
class YoutubeClientIT {

    @Autowired
    private YoutubeClient ytClient;

    @Test
    void search_popularQuery_returnsVideos() {
        YoutubeSearchResponse response = ytClient.search("underscores");

        assertThat(response.items()).isNotEmpty();

        for (YoutubeSearchItem item : response.items()) {
            assertThat(item.id().videoId()).isNotBlank();
            assertThat(item.snippet().title()).isNotBlank();
            assertThat(item.snippet().channelTitle()).isNotBlank();
        }
        System.out.println(response);
    }

    @Test
    void getVideos_validId_returnsMetadata() {
        String videoId = "uGx2rul46gk";

        YoutubeVideoResponse response = ytClient.getVideos(List.of(videoId));

        assertThat(response.items()).hasSize(1);
        YoutubeVideoItem video = response.items().getFirst();
        assertThat(video.id()).isEqualTo(videoId);
        assertThat(video.snippet().title()).isNotBlank();
        assertThat(video.contentDetails().duration()).isPositive();
        System.out.println(response);
    }
}
