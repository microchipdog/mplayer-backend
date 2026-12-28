package com.microchipdog.mplayer.playback.model;

import java.util.Date;
import java.util.UUID;

import com.microchipdog.mplayer.catalog.model.Track;
import com.microchipdog.mplayer.jam.model.Member;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class QueuedTrack {
    @Id
    @GeneratedValue
    private UUID id;
    
    @ManyToOne
    private Track track;
    
    @ManyToOne
    private Member addedBy;
    
    private Date addedAt;

    protected QueuedTrack() {
        
    }

    public QueuedTrack(Track track, Member addedBy) {
        this.track = track;
        this.addedBy = addedBy;
        this.addedAt = new Date();
    }

    public UUID getId() {
        return id;
    }

    public Track getTrack() {
        return track;
    }

    public void setTrack(Track track) {
        this.track = track;
    }

    public Member getAddedBy() {
        return addedBy;
    }

    public void setAddedBy(Member addedBy) {
        this.addedBy = addedBy;
    }

    public Date getAddedAt() {
        return addedAt;
    }

    public void setAddedAt(Date addedAt) {
        this.addedAt = addedAt;
    }
}
