package com.microchipdog.mplayer.catalog.model;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

@Entity
public class Track {
    @Id
    @GeneratedValue
    private UUID id;
    
    @OneToMany(mappedBy = "track")
    private Set<TrackSource> sources = new HashSet<>();

    private String title;

    @ManyToMany
    private Set<Artist> artists = new HashSet<>();

    private int duration;
    private String artUrl;

    protected Track() {

    }

    public Track(Set<TrackSource> sources, String title, Set<Artist> artists, int duration, String artUrl) {
        this.sources = sources = new HashSet<>(sources);
        for (TrackSource source : sources) {
            addSource(source);
        }
        
        this.title = title;
        this.artists = artists = new HashSet<>(artists);
        this.duration = duration;
        this.artUrl = artUrl;
    }

    public UUID getId() {
        return id;
    }

    public Set<TrackSource> getSources() {
        return sources;
    }

    public void addSource(TrackSource source) {
        this.sources.add(source);
        source.setTrack(this);
    }

    public void setSources(Set<TrackSource> sources) {
        this.sources = sources;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Set<Artist> getArtists() {
        return artists;
    }

    public void addArtist(Artist artist) {
        this.artists.add(artist);
    }

    public void setArtists(Set<Artist> artists) {
        this.artists = artists;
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
