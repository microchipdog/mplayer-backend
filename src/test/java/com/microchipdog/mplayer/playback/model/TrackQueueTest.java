package com.microchipdog.mplayer.integration.yt.mplayer.playback.model;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.microchipdog.mplayer.playback.model.QueuedTrack;
import com.microchipdog.mplayer.playback.model.TrackQueue;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TrackQueueTest {
    private final QueuedTrack first = new QueuedTrack();
    private final QueuedTrack second = new QueuedTrack();
    private final QueuedTrack third = new QueuedTrack();

    @Test
    void peek_emptyQueue_returnsEmpty() {
        TrackQueue queue = new TrackQueue();
        assertThat(queue.peek()).isEmpty();
    }

    @Test
    void add_nonEmptyQueue_appendsTrack() {
        TrackQueue queue = new TrackQueue(List.of(first));

        queue.add(second);

        assertThat(queue.get()).containsExactly(first, second);
    }

    @Test
    void peek_nonEmptyQueue_keepsFirstTrack() {
        TrackQueue queue = new TrackQueue(List.of(first, second));

        assertThat(queue.peek()).contains(first);
        assertThat(queue.get()).containsExactly(first, second);
    }

    @Test
    void skip_nonEmptyQueue_removesFirstTrack() {
        TrackQueue queue = new TrackQueue(List.of(first, second));

        queue.skip();

        assertThat(queue.get()).containsExactly(second);
    }

    @Test
    void skip_nonEmptyQueue_returnsFirstTrack() {
        TrackQueue queue = new TrackQueue(List.of(first, second));

        assertThat(queue.skip()).contains(first);
    }

    @Test
    void remove_existingTrack_removesTrack() {
        TrackQueue queue = new TrackQueue(List.of(first, second));

        assertThat(queue.remove(second)).isTrue();
        assertThat(queue.get()).containsExactly(first);
    }

    @Test
    void remove_missingTrack_returnsFalse() {
        TrackQueue queue = new TrackQueue(List.of(first));

        assertThat(queue.remove(second)).isFalse();
    }

    @Test
    void skip_emptyQueue_returnsEmpty() {
        TrackQueue queue = new TrackQueue();

        assertThat(queue.skip()).isEmpty();
    }

    @Test
    void move_firstToLast_movesTrackToEnd() {
        TrackQueue queue = new TrackQueue(List.of(first, second, third));

        queue.move(0, 2);

        assertThat(queue.get()).containsExactly(second, third, first);
    }

    @Test
    void move_lastToFirst_movesTrackToFront() {
        TrackQueue queue = new TrackQueue(List.of(first, second, third));

        queue.move(2, 0);

        assertThat(queue.get()).containsExactly(third, first, second);
    }

    @Test
    void move_invalidTarget_rejectsMove() {
        TrackQueue queue = new TrackQueue(List.of(first, second, third));

        assertThatThrownBy(() -> queue.move(0, 3)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThat(queue.get()).containsExactly(first, second, third);
    }

    @Test
    void shuffle_multipleTracks_keepsCurrentTrack() {
        TrackQueue queue = new TrackQueue(List.of(first, second, third));

        queue.shuffle();

        assertThat(queue.peek()).contains(first);
        assertThat(queue.get()).containsExactlyInAnyOrder(first, second, third);
    }

    @Test
    void constructor_mutableList_copiesTracks() {
        List<QueuedTrack> source = new ArrayList<>(List.of(first));
        TrackQueue queue = new TrackQueue(source);

        source.clear();

        assertThat(queue.get()).containsExactly(first);
    }

    @Test
    void get_nonEmptyQueue_returnsReadOnlyList() {
        TrackQueue queue = new TrackQueue(List.of(first));

        assertThatThrownBy(() -> queue.get().clear()).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void add_nullTrack_throwsNullPointerException() {
        TrackQueue queue = new TrackQueue();

        assertThatThrownBy(() -> queue.add(null)).isInstanceOf(NullPointerException.class);
    }
}
