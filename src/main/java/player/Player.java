package main.java.player;

import javafx.embed.swing.JFXPanel;
import main.java.State;
import main.java.observer.StateSubscriber;
import main.java.page.observer.Subscriber;
import main.java.page.PlayerState;
import main.java.page.Synchronizer;
import main.java.page.observer.PlaybackObserver;
import main.java.page.observer.PlayerStateObserver;
import main.java.page.observer.TrackObserver;
import main.java.view.utils.CustomColor;
import main.java.view.utils.Padding;

import javax.swing.*;
import java.awt.*;

public class Player extends JFXPanel implements Subscriber, StateSubscriber {
    private final PlayerState playerState;
    private ProgressControls progressControls;
    private VolumeControls volumeControls;
    private TrackDetails trackDetails;
    private Synchronizer synchronizer;

    private ContBtn playPauseBtn;
    private ContBtn nextBtn;
    private ContBtn prevBtn;
    private ContBtn repeatBtn;
    private ContBtn shuffleBtn;

    public Player() {
        setLayout(new BorderLayout());
        setBackground(null);
        setBorder(null);

        JPanel pnl = new JPanel(new BorderLayout());
        pnl.setBackground(CustomColor.BG_PLAYER);
        pnl.setBorder(Padding.PLAYER);

        playerState = PlayerState.getInstance();
        PlayerStateObserver playerStateObserver = PlayerStateObserver.getInstance();
        playerStateObserver.addSubscriber(this);
        TrackObserver trackObserver = TrackObserver.getInstance();
        trackObserver.addSubscriber(this);
        PlaybackObserver playbackObserver = PlaybackObserver.getInstance();
        playbackObserver.addSubscriber(this);

        progressControls = new ProgressControls();
        volumeControls = new VolumeControls();
        trackDetails = new TrackDetails();
        TrackController trackController = new TrackController();
        synchronizer = new Synchronizer(trackController, progressControls);

        pnl.add(getProgressControls(), BorderLayout.NORTH);
        pnl.add(getMainControls(), BorderLayout.CENTER);
        pnl.add(getTrackDetails(), BorderLayout.WEST);
        pnl.add(getVolumeControls(), BorderLayout.EAST);
        add(pnl, BorderLayout.CENTER);

        initUI();
    }

    private JPanel getMainControls() {
        JPanel mainControls = new JPanel();
        mainControls.setBackground(null);
        mainControls.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0));
        mainControls.setBorder(Padding.PLAYER_CONT_GROUP);

        mainControls.add(getShuffleBtn());
        mainControls.add(getPrevTrackBtn());
        mainControls.add(getPlayPauseBtn());
        mainControls.add(getNextTrackBtn());
        mainControls.add(getRepeatBtn());

        return mainControls;
    }

    private JPanel getProgressControls() {
        return progressControls;
    }

    private JPanel getVolumeControls() {
        return volumeControls;
    }

    private JPanel getTrackDetails() {
        return trackDetails;
    }

    private ContBtn getPlayPauseBtn() {
        playPauseBtn = new PlayPauseBtn("play_circle");

        playPauseBtn.addActionListener(e -> {
            if (playerState.getCurrentTrack() != null) {
                playerState.setPlaying(!playerState.isPlaying());
            }
        });
        return playPauseBtn;
    }

    private ContBtn getNextTrackBtn() {
        nextBtn = new ContBtn("skip_next");
        nextBtn.addActionListener(e -> {
            if (playerState.isLastTrack()) {
                playerState.setCurrentTrackIdx(0);
            } else {
                playerState.setCurrentTrackIdx(playerState.getCurrentTrackIdx() + 1);
            }
        });
        return nextBtn;
    }

    private ContBtn getPrevTrackBtn() {
        prevBtn = new ContBtn("skip_previous");
        prevBtn.addActionListener(e -> {
            if (playerState.isFirstTrack()) {
                playerState.setCurrentTrackIdx(playerState.getTrackList().size() - 1);
            } else {
                playerState.setCurrentTrackIdx(playerState.getCurrentTrackIdx() - 1);
            }
        });
        return prevBtn;
    }

    private ContBtn getRepeatBtn() {
        repeatBtn = new ContBtn("repeat", 24);
        repeatBtn.addActionListener(e -> playerState.setRepeatOne(!playerState.isRepeatOne()));
        return repeatBtn;
    }

    private ContBtn getShuffleBtn() {
        shuffleBtn = new ContBtn("shuffle", 24);
        shuffleBtn.addActionListener(e -> playerState.setShuffle(!playerState.isShuffle()));
        return shuffleBtn;
    }

    public void initUI() {
        progressControls.init();
        trackDetails.init();
        synchronizer.init();
    }

    @Override
    public void update(PlayerState playerState) {
        playPauseBtn.setText(playerState.isPlaying() ? "pause_circle" : "play_circle");
    }

    @Override
    public void updateProgress(PlayerState playerState) {

    }

    @Override
    public void updateTrack(PlayerState playerState) {
        if (playerState.getCurrentTrack() == null) {
            trackDetails.init();
        } else {
            trackDetails.update(playerState.getCurrentTrack());
            synchronizer.restart();
        }
        nextBtn.setEnabled(playerState.getCurrentTrack() != null);
        prevBtn.setEnabled(playerState.getCurrentTrack() != null);
        shuffleBtn.setEnabled(playerState.getCurrentTrack() != null);
        repeatBtn.setEnabled(playerState.getCurrentTrack() != null);
    }

    @Override
    public void updatePlaybackMode(PlayerState playerState) {
        shuffleBtn.setText(playerState.isShuffle() ? "shuffle_on" : "shuffle");
        repeatBtn.setText(playerState.isRepeatOne() ? "repeat_one" : "repeat");
    }

    @Override
    public void refresh(PlayerState playerState) {

    }

    @Override
    public void update(State state) {
        if (state.getCurrentUser() == null) {
            progressControls = new ProgressControls();
            volumeControls = new VolumeControls();
            trackDetails = new TrackDetails();
            TrackController trackController = new TrackController();
            synchronizer = new Synchronizer(trackController, progressControls);
        }
    }
}
