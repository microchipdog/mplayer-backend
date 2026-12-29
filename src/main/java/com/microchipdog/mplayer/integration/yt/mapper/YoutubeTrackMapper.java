package com.microchipdog.mplayer.integration.yt.mapper;

import java.util.Set;

import com.microchipdog.mplayer.catalog.model.Provider;
import com.microchipdog.mplayer.catalog.model.dto.ArtistDto;
import com.microchipdog.mplayer.catalog.model.dto.TrackDto;
import com.microchipdog.mplayer.catalog.model.dto.TrackSourceDto;
import com.microchipdog.mplayer.integration.yt.model.YoutubeSnippet;
import com.microchipdog.mplayer.integration.yt.model.video.YoutubeVideoItem;

public final class YoutubeTrackMapper {

    private YoutubeTrackMapper() {

    }

    public static TrackDto toTrackDto(YoutubeVideoItem video) {
        YoutubeSnippet snippet = video.snippet();
        ArtistDto artist = toArtistDto(snippet);
        TrackSourceDto source = toTrackSourceDto(video);

        return new TrackDto(null,
            Set.of(source),
            snippet.title(),
            Set.of(artist),
            Math.toIntExact(video.contentDetails().duration().toSeconds()),
            getArtUrl(snippet));
    }
    
    private static TrackSourceDto toTrackSourceDto(YoutubeVideoItem video) {
        String id = video.id();
        return new TrackSourceDto(null, null, Provider.YOUTUBE, id, getVideoUrl(id));
    }

    private static ArtistDto toArtistDto(YoutubeSnippet snippet) {
        return new ArtistDto(null, snippet.channelTitle(), null);
    }

    private static String getVideoUrl(String id) {
        return "https://www.youtube.com/watch?v=" + id;
    }

    private static String getArtUrl(YoutubeSnippet snippet) {
        if (snippet.thumbnails() == null || snippet.thumbnails().high() == null) {
            return null;
        }

        return snippet.thumbnails().high().url();
    }
}
