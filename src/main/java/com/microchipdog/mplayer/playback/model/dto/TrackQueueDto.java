package com.microchipdog.mplayer.playback.model.dto;

import java.util.List;

import com.microchipdog.mplayer.playback.model.TrackQueue;

public record TrackQueueDto(
    List<QueuedTrackDto> tracks
) {
    public TrackQueueDto(TrackQueue queue) {
        this(queue.get().stream().map(QueuedTrackDto::new).toList());
    }
}
