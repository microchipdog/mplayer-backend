package com.microchipdog.mplayer.integration.yt.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.microchipdog.mplayer.catalog.model.Provider;
import com.microchipdog.mplayer.catalog.model.dto.TrackDto;
import com.microchipdog.mplayer.integration.yt.YoutubeClient;
import com.microchipdog.mplayer.integration.yt.mapper.YoutubeTrackMapper;
import com.microchipdog.mplayer.integration.yt.model.search.YoutubeSearchItem;
import com.microchipdog.mplayer.integration.yt.model.search.YoutubeSearchResponse;
import com.microchipdog.mplayer.integration.yt.model.video.YoutubeVideoItem;
import com.microchipdog.mplayer.integration.yt.model.video.YoutubeVideoResponse;
import com.microchipdog.mplayer.search.service.TrackSearchStrategy;

@Service
public class YoutubeSearchStrategy implements TrackSearchStrategy {

    private final YoutubeClient client;

    public YoutubeSearchStrategy(YoutubeClient client) {
        this.client = client;
    }

    @Override
    public Provider getProvider() {
        return Provider.YOUTUBE;
    }

    @Override
    public List<TrackDto> search(String query) {
        YoutubeSearchResponse response = client.search(query);
        if (response.items().isEmpty()) {
            return List.of();
        }

        List<String> videoIds = new ArrayList<>();
        for (YoutubeSearchItem item : response.items()) {
            videoIds.add(item.id().videoId());
        }

        YoutubeVideoResponse videos = client.getVideos(videoIds);
        Map<String, YoutubeVideoItem> videosById = new HashMap<>();
        for (YoutubeVideoItem video : videos.items()) {
            videosById.put(video.id(), video);
        }

        List<TrackDto> tracks = new ArrayList<>();
        for (String id : videoIds) {
            YoutubeVideoItem video = videosById.get(id);
            if (video != null) {
                tracks.add(YoutubeTrackMapper.toTrackDto(video));
            }
        }
        return tracks;
    }
}
