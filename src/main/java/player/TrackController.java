package main.java.player;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;
import main.java.model.Track;
import main.java.page.observer.*;
import main.java.page.PlayerState;

public class TrackController implements Subscriber {
    private MediaPlayer mediaPlayer;
    private final PlayerState playerState;

    public TrackController() {
        playerState = PlayerState.getInstance();
        PlayerStateObserver playerStateObserver = PlayerStateObserver.getInstance();
        playerStateObserver.addSubscriber(this);

        ProgressObserver progressObserver = ProgressObserver.getInstance();
        progressObserver.addSubscriber(this);

        TrackObserver trackObserver = TrackObserver.getInstance();
        trackObserver.addSubscriber(this);
    }

    public void load() {
        if (mediaPlayer != null) {
           mediaPlayer.dispose();
        }

        Track currentTrack =  playerState.getCurrentTrack();

        if (currentTrack != null) {
            Media track = new Media(currentTrack.getData().toURI().toString());
            mediaPlayer = getMediaPlayer(track);

            if (playerState.isPlaying()) {
                play();
            } else {
                pause();
            }
        }
    }

    private MediaPlayer getMediaPlayer(Media track) {
        mediaPlayer = new MediaPlayer(track);

        mediaPlayer.setOnReady(() -> {
            playerState.setMaxDuration((int) mediaPlayer.getTotalDuration().toSeconds());
            playerState.setCurrentDuration(0);
        });
        mediaPlayer.setOnStopped(() -> mediaPlayer.dispose());
        mediaPlayer.setOnEndOfMedia(() -> {
            mediaPlayer.dispose();
            if (playerState.isRepeatOne()) {
                playerState.setCurrentTrackIdx(playerState.getCurrentTrackIdx());
            } else {
                if (playerState.isLastTrack()) {
                    playerState.setCurrentTrackIdx(0);
                } else {
                    playerState.setCurrentTrackIdx(playerState.getCurrentTrackIdx() + 1);
                }
            }
        });
        mediaPlayer.currentTimeProperty().addListener((observable, oldValue, newValue) ->
                playerState.setCurrentDuration(getCurrentTime()));

        return mediaPlayer;
    }

    private void play() {
        mediaPlayer.play();
    }

    private void pause() {
        mediaPlayer.pause();
    }

    public double getVolume() {
        return mediaPlayer.getVolume();
    }

    public void setVolume(double v) {
        mediaPlayer.setVolume(v);
    }

    public void setMute(boolean bool) {
        mediaPlayer.setMute(bool);
    }

    public void updateTrackProgress(double v) {
        mediaPlayer.seek(Duration.seconds(v));
    }

    public int getCurrentTime() {
        return (int) mediaPlayer.getCurrentTime().toSeconds();
    }

    public boolean isLoaded() {
        return mediaPlayer != null;
    }

    @Override
    public void update(PlayerState playerState) {
        if (mediaPlayer != null) {
            if (playerState.isPlaying()) {
                play();
            } else {
                pause();
            }
            setVolume(((double) playerState.getVolume()) / 100);
            setMute(playerState.isMuted());
        } else {
            load();
        }
    }

    @Override
    public void updateProgress(PlayerState playerState) {

    }

    @Override
    public void updateTrack(PlayerState playerState) {
        load();
    }

    @Override
    public void updatePlaybackMode(PlayerState playerState) {

    }

    @Override
    public void refresh(PlayerState playerState) {

    }
}
