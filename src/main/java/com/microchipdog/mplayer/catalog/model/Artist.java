package com.microchipdog.mplayer.catalog.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Artist {
    @Id
    @GeneratedValue
    private Integer id;
    private String username;
    private String pfpUrl;

    protected Artist() {
        
    }

    public Artist(String username, String pfpUrl) {
        this.username = username;
        this.pfpUrl = pfpUrl;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPfpUrl() {
        return pfpUrl;
    }

    public void setPfpUrl(String pfpUrl) {
        this.pfpUrl = pfpUrl;
    }
}
