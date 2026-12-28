package com.microchipdog.mplayer.integration.yt.mplayer.integration.yt.config;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import com.microchipdog.mplayer.integration.yt.config.YouTubeConfig;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.header;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

class YouTubeConfigTest {
    @Test
    void youtubeRestClient_relativePath_usesBaseUrlAndApiKey() {
        RestClient.Builder builder = RestClient.builder();
        MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
        RestClient client = new YouTubeConfig().youtubeRestClient(builder, "https://example.com/v3", "test-key");

        server.expect(requestTo("https://example.com/v3/search"))
            .andExpect(header("X-Goog-Api-Key", "test-key"))
            .andRespond(withSuccess());

        client.get().uri("/search").retrieve().toBodilessEntity();

        server.verify();
    }
}
