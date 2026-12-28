package com.microchipdog.mplayer.jam.model.dto;

import java.util.List;
import java.util.UUID;

import com.microchipdog.mplayer.jam.model.Session;
import com.microchipdog.mplayer.playback.model.dto.DeviceDto;
import com.microchipdog.mplayer.playback.model.dto.TrackQueueDto;

public record SessionDto(
    UUID id,
    int ownerId,
    List<MemberDto> members,
    DeviceDto playbackDevice,
    TrackQueueDto trackQueue
) {
    public SessionDto(Session session) {
        this(
            session.getId(),
            session.getOwnerId(),
            session.getMembers().stream().map(MemberDto::new).toList(),
            session.getPlaybackDevice() == null ? null : new DeviceDto(session.getPlaybackDevice()),
            new TrackQueueDto(session.getTrackQueue())
        );
    }
}
