package main.java.page.view.albums;

import main.java.Utils;
import main.java.command.Command;
import main.java.model.Album;
import main.java.model.Track;
import main.java.page.observer.Subscriber;
import main.java.page.PlayerState;
import main.java.page.controller.TableController;
import main.java.page.observer.PlayerStateObserver;
import main.java.page.utils.Heading;
import main.java.player.ContBtn;
import main.java.view.utils.CustomColor;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class AlbumDetails extends JPanel implements Subscriber {
    private final Track[] tracks;
    private final Album album;
    private final Command pageChangeCommand;
    private final PlayerState playerState;

    private final JButton btnPlay;

    public AlbumDetails(Album album, Track[] tracks, Command pageChangeCommand) {
        TableController tableController = new TableController(tracks, album, pageChangeCommand);
        this.tracks = tracks;
        this.album = album;
        this.pageChangeCommand = pageChangeCommand;
        this.playerState = PlayerState.getInstance();
        PlayerStateObserver playerStateObserver = PlayerStateObserver.getInstance();
        playerStateObserver.addSubscriber(this);

        setBackground(null);
        setLayout(new GridBagLayout());

        JButton btnBack = getBtnBack();
        btnPlay = getBtnPlay();
        JButton btnShuffle = getBtnShuffle();

        Heading heading = new Heading(album.getName(), album.getArtist(), album.getCover());
        heading.addBtnBack(btnBack);
        heading.addBtnPlay(btnPlay);
        heading.addBtnShuffle(btnShuffle);

        add(heading, getConstraint(0));
        add(tableController.getPanel(), getConstraint(1));
        add(Box.createGlue(), getGlueConstraint());
    }

    private JButton getBtnBack() {
        JButton btnBack = new JButton();
        btnBack.add(Utils.getLabelIcon("arrow_back", 32));
        btnBack.setBackground(null);
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBack.setBorder(null);

        btnBack.addActionListener((event) -> pageChangeCommand.execute());

        return btnBack;
    }

    private JButton getBtnPlay() {
        JButton btnPlay = new ContBtn("play_circle");
        btnPlay.setFont(btnPlay.getFont().deriveFont(Font.PLAIN, 80));
        btnPlay.setForeground(CustomColor.HEADING_PLAY);
        btnPlay.setBorder(null);
        btnPlay.addActionListener((event) -> {
            if (playerState.getAlbum() != null && playerState.getAlbum().equals(album)) {
                playerState.setPlaying(!playerState.isPlaying());
            } else {
                playerState.playAlbum(Arrays.stream(tracks).toList(), true, album);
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
        btnShuffle.addActionListener((event) -> playerState.playAlbumShuffle(Arrays.stream(tracks).toList(),
                true, album));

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

    GridBagConstraints getGlueConstraint() {
        GridBagConstraints cons = new GridBagConstraints();
        cons.fill = GridBagConstraints.BOTH;
        cons.anchor = GridBagConstraints.LINE_END;
        cons.weighty = 100.0;
        cons.gridheight = GridBagConstraints.REMAINDER;
        return cons;
    }

    @Override
    public void update(PlayerState playerState) {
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
