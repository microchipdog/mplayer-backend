package com.microchipdog.mplayer.integration.yt.model.video;

import java.util.List;

public record YoutubeVideoResponse(
    List<YoutubeVideoItem> items
) {}
