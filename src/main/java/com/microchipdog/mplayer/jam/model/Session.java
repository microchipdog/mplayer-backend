package com.microchipdog.mplayer.jam.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.microchipdog.mplayer.playback.model.Device;
import com.microchipdog.mplayer.playback.model.TrackQueue;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Session {
    @Id
    @GeneratedValue
    private UUID id;
    private int ownerId;
    
    @OneToMany
    private List<Member> members = new ArrayList<>();
    
    @ManyToOne
    private Device playbackDevice;
    
    @Embedded
    private TrackQueue trackQueue = new TrackQueue();
    
    protected Session() {
        
    }

    public Session(int ownerId) {
        this.ownerId = ownerId;
    }

    public Session(int ownerId, Device playbackDevice) {
        this.ownerId = ownerId;
        this.playbackDevice = playbackDevice;
    }

    public UUID getId() {
        return id;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public List<Member> getMembers() {
        return members;
    }

    public void addMember(Member member) {
        this.members.add(member);
    }

    public void setMembers(List<Member> members) {
        this.members = new ArrayList<>(members);
    }

    public Device getPlaybackDevice() {
        return playbackDevice;
    }

    public void setPlaybackDevice(Device playbackDevice) {
        this.playbackDevice = playbackDevice;
    }

    public TrackQueue getTrackQueue() {
        return trackQueue;
    }

    public void setTrackQueue(TrackQueue trackQueue) {
        this.trackQueue = trackQueue;
    }

}
