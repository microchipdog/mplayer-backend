package com.microchipdog.mplayer.integration.yt.model;

public record YoutubeSnippet(
    String title,
    String channelTitle,
    Thumbnails thumbnails
) {}