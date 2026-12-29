package com.microchipdog.mplayer.catalog.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class TrackSource {
    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    private Track track;

    @Enumerated(EnumType.STRING)
    private Provider provider;
    private String externalId;
    private String url;

    protected TrackSource() {
        
    }

    public TrackSource(Track track, Provider provider, String externalId, String url) {
        this.track = track;
        this.provider = provider;
        this.externalId = externalId;
        this.url = url;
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

    public Provider getProvider() {
        return provider;
    }

    public void setProvider(Provider provider) {
        this.provider = provider;
    }

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
