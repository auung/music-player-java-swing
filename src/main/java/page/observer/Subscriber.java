package main.java.page.observer;

import main.java.page.PlayerState;

public interface Subscriber {
    void update(PlayerState playerState);
    void updateProgress(PlayerState playerState);
    void updateTrack(PlayerState playerState);
    void updatePlaybackMode(PlayerState playerState);
    void refresh(PlayerState playerState);
}
