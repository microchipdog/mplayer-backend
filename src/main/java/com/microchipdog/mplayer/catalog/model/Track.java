package com.microchipdog.mplayer.catalog.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Track {
    @Id
    @GeneratedValue
    private UUID id;
    private int externalId;
    
    @Enumerated(EnumType.STRING)
    private Provider provider;
    
    private String title;
    private String artist;
    private int duration;
    private String artUrl;

    protected Track() {
    }

    public Track(int externalId, Provider provider, String title, String artist, int duration, String artUrl) {
        this.externalId = externalId;
        this.provider = provider;
        this.title = title;
        this.artist = artist;
        this.duration = duration;
        this.artUrl = artUrl;
    }

    public UUID getId() {
        return id;
    }

    public int getExternalId() {
        return externalId;
    }

    public void setExternalId(int externalId) {
        this.externalId = externalId;
    }

    public Provider getProvider() {
        return provider;
    }

    public void setProvider(Provider provider) {
        this.provider = provider;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getArtUrl() {
        return artUrl;
    }

    public void setArtUrl(String artUrl) {
        this.artUrl = artUrl;
    }
}
