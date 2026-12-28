package com.microchipdog.mplayer.playback.model.dto;

import java.util.Date;
import java.util.UUID;

import com.microchipdog.mplayer.catalog.model.dto.TrackDto;
import com.microchipdog.mplayer.playback.model.QueuedTrack;

public record QueuedTrackDto(
    UUID id,
    TrackDto track,
    int addedByMemberId,
    Date addedAt
) {
    public QueuedTrackDto(QueuedTrack queuedTrack) {
        this(
            queuedTrack.getId(),
            new TrackDto(queuedTrack.getTrack()),
            queuedTrack.getAddedBy().getId(),
            queuedTrack.getAddedAt()
        );
    }
}
