package com.microchipdog.mplayer.integration.yt.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class YouTubeConfig {
    @Bean
    public RestClient youtubeRestClient(RestClient.Builder builder, @Value("${youtube.api.url}") String baseUrl, @Value("${youtube.api.key}") String apiKey) {
        return builder
            .baseUrl(baseUrl)
            .defaultHeader("X-Goog-Api-Key", apiKey)
            .build();
    }
}
