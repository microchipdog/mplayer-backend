package com.microchipdog.mplayer.jam.model.dto;

import java.util.Date;
import java.util.Set;

import com.microchipdog.mplayer.jam.model.Member;
import com.microchipdog.mplayer.jam.model.Permission;
import com.microchipdog.mplayer.user.model.dto.UserDto;

public record MemberDto(
    int id,
    UserDto user,
    String nickname,
    Set<Permission> permissions,
    Date joinedAt
) {
    public MemberDto(Member member) {
        this(
            member.getId(),
            member.getUser() == null ? null : new UserDto(member.getUser()),
            member.getNickname(),
            Set.copyOf(member.getPermissions()),
            member.getJoinedAt()
        );
    }
}
