package main.java.page;

import main.java.player.ProgressControls;
import main.java.player.TrackController;

import javax.swing.*;


public class Synchronizer {
    PlayerState playerState;
    TrackController trackController;
    ProgressControls progressControls;
    Timer timer;

    public Synchronizer(TrackController trackController, ProgressControls progressControls) {
        this.trackController = trackController;
        this.progressControls = progressControls;
        this.playerState = PlayerState.getInstance();
    }

    public void init() {
        this.timer = new Timer(1000, e -> {
            if (!progressControls.getValueIsAdjusting()) {
                playerState.setCurrentDuration(trackController.getCurrentTime());
            }
        });

        progressControls.getProgressSlider().addChangeListener((event) -> {
            if (trackController.isLoaded()) {
                if (progressControls.getValueIsAdjusting()) {
                    playerState.setMuted(true);
                    timer.stop();
                    trackController.updateTrackProgress(progressControls.getSliderValue());
                } else {
                    playerState.setMuted(false);
                    timer.start();
                }
            }
        });
    }

    public void restart() {
        timer.restart();
    }
}
