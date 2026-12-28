package com.microchipdog.mplayer.integration.yt.mplayer.integration.yt;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import com.microchipdog.mplayer.integration.yt.YoutubeClient;
import com.microchipdog.mplayer.integration.yt.model.video.YoutubeVideoResponse;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

class YoutubeClientTest {
    private final RestClient.Builder builder = RestClient.builder().baseUrl("https://example.com/v3");
    private final MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
    private final YoutubeClient client = new YoutubeClient(builder.build());

    @Test
    void getVideos_multipleIds_fetchesVideosInOneRequest() {
        server.expect(requestTo("https://example.com/v3/videos?part=snippet,contentDetails&id=abc,xyz"))
            .andRespond(withSuccess("""
                {"items": [
                    {"id":"abc","snippet":{"title":"First"},"contentDetails":{"duration":"PT3M15S"}},
                    {"id":"xyz","snippet":{"title":"Second"},"contentDetails":{"duration":"PT1H"}}
                ]}
                """, MediaType.APPLICATION_JSON));

        YoutubeVideoResponse response = client.getVideos(List.of("abc", "xyz"));

        server.verify();
        assertThat(response.items()).extracting(item -> item.id()).containsExactly("abc", "xyz");
        assertThat(response.items().getFirst().snippet().title()).isEqualTo("First");
        assertThat(response.items().getFirst().contentDetails().duration()).isEqualTo(Duration.ofSeconds(195));
    }

    @Test
    void getVideos_emptyList_skipsRequest() {
        assertThat(client.getVideos(List.of()).items()).isEmpty();
    }

    @Test
    void getVideos_tooManyIds_rejectsRequest() {
        assertThatThrownBy(() -> client.getVideos(Collections.nCopies(51, "abc")))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
