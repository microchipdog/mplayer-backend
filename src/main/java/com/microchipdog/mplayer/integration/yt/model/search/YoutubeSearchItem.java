package com.microchipdog.mplayer.integration.yt.model.search;

import com.microchipdog.mplayer.integration.yt.model.YoutubeSnippet;

public record YoutubeSearchItem(
    YoutubeVideoId id,
    YoutubeSnippet snippet
) {}
