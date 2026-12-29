package com.microchipdog.mplayer.integration.yt.model.video;

import com.microchipdog.mplayer.integration.yt.model.YoutubeSnippet;

public record YoutubeVideoItem(
    String id,
    YoutubeSnippet snippet,
    YoutubeContentDetails contentDetails
) {}
