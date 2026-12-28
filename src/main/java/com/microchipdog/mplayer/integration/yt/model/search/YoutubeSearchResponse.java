package com.microchipdog.mplayer.integration.yt.model.search;

import java.util.List;

public record YoutubeSearchResponse(
    String nextPageToken,
    List<YoutubeSearchItem> items
) {}
