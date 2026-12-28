package com.microchipdog.mplayer.playback.model;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import com.microchipdog.mplayer.catalog.model.Provider;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Device {
    @Id
    @GeneratedValue
    private UUID id;
    private int memberId;
    private String name;
    
    @ElementCollection
    @Enumerated(EnumType.STRING)
    private Set<Provider> providers = new HashSet<>();

    protected Device() {
        
    }

    public Device(int memberId, String name, Set<Provider> providers) {
        this.memberId = memberId;
        this.name = name;
        this.providers = new HashSet<>(providers);
    }

    public UUID getId() {
        return id;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Provider> getProviders() {
        return providers;
    }

    public void addProvider(Provider provider) {
        this.providers.add(provider);
    }

    public void setProviders(Set<Provider> providers) {
        this.providers = new HashSet<>(providers);
    }
}
