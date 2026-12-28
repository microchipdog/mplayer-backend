package com.microchipdog.mplayer.playback.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import jakarta.persistence.Embeddable;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderColumn;

@Embeddable
public class TrackQueue {
    @OneToMany
    @OrderColumn(name = "queue_position")
    private List<QueuedTrack> tracks = new ArrayList<>();

    //empty
    public TrackQueue() {

    }

    public TrackQueue(List<QueuedTrack> tracks) {
        this.tracks = new ArrayList<>(tracks);
        for (QueuedTrack track : this.tracks) {
            Objects.requireNonNull(track);
        }
    }

    public List<QueuedTrack> get() {
        return Collections.unmodifiableList(tracks);
    }

    public void add(QueuedTrack track) {
        tracks.add(Objects.requireNonNull(track));
    }

    public boolean remove(QueuedTrack track) {
        return tracks.remove(track);
    }

    public void move(int from, int to) {
        Objects.checkIndex(from, tracks.size());
        Objects.checkIndex(to, tracks.size());
        if (from != to) {
            tracks.add(to, tracks.remove(from));
        }
    }

    public Optional<QueuedTrack> peek() {
        return tracks.isEmpty() ? Optional.empty() : Optional.of(tracks.getFirst());
    }

    public Optional<QueuedTrack> skip() {
        return tracks.isEmpty() ? Optional.empty() : Optional.of(tracks.removeFirst());
    }

    public void shuffle() {
        if (tracks.size() > 2) {
            Collections.shuffle(tracks.subList(1, tracks.size()));
        }
    }
}
