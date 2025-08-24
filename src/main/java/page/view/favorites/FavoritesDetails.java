package main.java.page.view.favorites;

import main.java.Utils;
import main.java.command.Command;
import main.java.model.Favorites;
import main.java.model.Track;
import main.java.page.PlayerState;
import main.java.page.controller.TableController;
import main.java.page.observer.PlayerStateObserver;
import main.java.page.observer.Subscriber;
import main.java.page.utils.Heading;
import main.java.player.ContBtn;
import main.java.view.utils.CustomColor;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class FavoritesDetails extends JPanel implements Subscriber {
    private final Track[] tracks;
    private final Favorites favorites;
    private final PlayerState playerState;

    private final JButton btnPlay;

    public FavoritesDetails(Favorites favorites, Command pageChangeCommand) {
        this.tracks = favorites.getTracks();
        this.playerState = PlayerState.getInstance();
        this.favorites = favorites;

        TableController tableController = new TableController(tracks, favorites, pageChangeCommand);

        PlayerStateObserver playerStateObserver = PlayerStateObserver.getInstance();
        playerStateObserver.addSubscriber(this);

        setBackground(null);
        setLayout(new GridBagLayout());

        btnPlay = getBtnPlay();
        JButton btnShuffle = getBtnShuffle();

        Heading heading = new Heading("Favorites", favorites.getTrackCount() + " song(s)");
        heading.addBtnPlay(btnPlay);
        heading.addBtnShuffle(btnShuffle);

        add(heading, getConstraint(0));
        add(tableController.getPanel(), getConstraint(1));
        add(Box.createGlue(), getGlueConstraint());
    }

    private JButton getBtnPlay() {
        JButton btnPlay = new ContBtn("play_circle");
        btnPlay.setFont(btnPlay.getFont().deriveFont(Font.PLAIN, 80));
        btnPlay.setForeground(CustomColor.HEADING_PLAY);
        btnPlay.setBorder(null);
        btnPlay.addActionListener((event) -> {
            if (playerState.getFavorites() != null && playerState.getFavorites().equals(favorites)) {
                playerState.setPlaying(!playerState.isPlaying());
            } else {
                playerState.playFavorites(Arrays.stream(tracks).toList(), true, favorites);
            }
        });

        return btnPlay;
    }

    private JButton getBtnShuffle() {
        JButton btnShuffle = new JButton();
        btnShuffle.add(Utils.getLabelIcon("shuffle", 32));
        btnShuffle.setBackground(null);
        btnShuffle.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnShuffle.setBorder(null);
        btnShuffle.addActionListener((event) -> playerState.playFavoritesShuffle(Arrays.stream(tracks).toList(),
                true, favorites));

        return btnShuffle;
    }

    private GridBagConstraints getConstraint(int gridy) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.anchor = GridBagConstraints.NORTH;
        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.weightx = 1;
        cons.gridx = 0;
        cons.gridy = gridy;

        return cons;
    }

    private GridBagConstraints getGlueConstraint() {
        GridBagConstraints cons = new GridBagConstraints();
        cons.fill = GridBagConstraints.BOTH;
        cons.anchor = GridBagConstraints.LINE_END;
        cons.weighty = 100.0;
        cons.gridheight = GridBagConstraints.REMAINDER;
        return cons;
    }

    @Override
    public void update(PlayerState playerState) {
        btnPlay.setText(playerState.getFavorites() != null
                && playerState.getFavorites().equals(favorites)
                && playerState.isPlaying() ? "pause_circle" : "play_circle");
    }

    @Override
    public void updateProgress(PlayerState playerState) {

    }

    @Override
    public void updateTrack(PlayerState playerState) {

    }

    @Override
    public void updatePlaybackMode(PlayerState playerState) {

    }

    @Override
    public void refresh(PlayerState playerState) {
    }
}
