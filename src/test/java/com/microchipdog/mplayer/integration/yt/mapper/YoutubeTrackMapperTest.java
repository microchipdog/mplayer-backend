package com.microchipdog.mplayer.integration.yt.mapper;

import java.time.Duration;
import java.util.Set;

import org.junit.jupiter.api.Test;

import com.microchipdog.mplayer.catalog.model.Provider;
import com.microchipdog.mplayer.catalog.model.dto.ArtistDto;
import com.microchipdog.mplayer.catalog.model.dto.TrackDto;
import com.microchipdog.mplayer.catalog.model.dto.TrackSourceDto;
import com.microchipdog.mplayer.integration.yt.model.Thumbnail;
import com.microchipdog.mplayer.integration.yt.model.Thumbnails;
import com.microchipdog.mplayer.integration.yt.model.YoutubeSnippet;
import com.microchipdog.mplayer.integration.yt.model.video.YoutubeContentDetails;
import com.microchipdog.mplayer.integration.yt.model.video.YoutubeVideoItem;

import static org.assertj.core.api.Assertions.assertThat;

class YoutubeTrackMapperTest {
    private final YoutubeContentDetails details = new YoutubeContentDetails(Duration.parse("PT2M20S"));

    @Test
    void toTrackDto_completeVideo_mapsMetadata() {
        String artUrl = "https://example.com/art.jpg";
        Thumbnails thumbnails = new Thumbnails(new Thumbnail(artUrl));
        YoutubeSnippet snippet = new YoutubeSnippet("Title", "Channel", thumbnails);
        YoutubeVideoItem video = new YoutubeVideoItem("abc", snippet, details);

        TrackDto track = YoutubeTrackMapper.toTrackDto(video);

        TrackSourceDto source = new TrackSourceDto(null, null, Provider.YOUTUBE, "abc", "https://www.youtube.com/watch?v=abc");
        ArtistDto artist = new ArtistDto(null, "Channel", null);
        assertThat(track).isEqualTo(new TrackDto(null, Set.of(source), "Title", Set.of(artist), 140, artUrl));
    }

    @Test
    void toTrackDto_missingThumbnails_returnsNullArtUrl() {
        YoutubeSnippet snippet = new YoutubeSnippet("Title", "Channel", null);
        YoutubeVideoItem video = new YoutubeVideoItem("abc", snippet, details);

        TrackDto track = YoutubeTrackMapper.toTrackDto(video);

        assertThat(track.artUrl()).isNull();
    }
}
