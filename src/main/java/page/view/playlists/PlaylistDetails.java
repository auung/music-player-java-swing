package main.java.page.view.playlists;

import main.java.Config;
import main.java.Utils;
import main.java.command.Command;
import main.java.db.Database;
import main.java.db.PlaylistsDAO;
import main.java.model.Playlist;
import main.java.model.Track;
import main.java.page.PlayerState;
import main.java.page.controller.TableController;
import main.java.page.observer.PlayerStateObserver;
import main.java.page.observer.RefreshObserver;
import main.java.page.observer.Subscriber;
import main.java.page.utils.ConfirmForm;
import main.java.page.utils.Form;
import main.java.page.utils.Heading;
import main.java.player.ContBtn;
import main.java.view.MainFrame;
import main.java.view.utils.CustomColor;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class PlaylistDetails extends JPanel implements Subscriber {
    private final Database database = Database.getInstance(Config.DB_NAME, Config.DB_USERNAME, Config.DB_PASSWORD);
    private final PlaylistsDAO playlistsDAO = PlaylistsDAO.getInstance(database);
    private final Track[] tracks;
    private Playlist playlist;
    private final Heading heading;
    private final Command pageChangeCommand;
    private final PlayerState playerState;

    private final JButton btnPlay;

    public PlaylistDetails(Playlist playlist, Track[] tracks, Command pageChangeCommand) {
        TableController tableController = new TableController(tracks, playlist, pageChangeCommand);
        this.playlist = playlist;
        this.tracks = tracks;
        this.pageChangeCommand = pageChangeCommand;
        this.playerState = PlayerState.getInstance();

        PlayerStateObserver.getInstance().addSubscriber(this);
        RefreshObserver.getInstance().addSubscriber(this);

        btnPlay = getBtnPlay();

        setBackground(null);
        setLayout(new GridBagLayout());

        heading = new Heading(playlist.getName(), playlist.getTrackCount() + " Song(s)");
        heading.addBtnBack(getBtnBack());
        heading.addBtnPlay(btnPlay);
        heading.addBtnShuffle(getBtnShuffle());
        heading.addBtnEdit(getBtnEdit());
        heading.addBtnDelete(getBtnDelete());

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
            if (playerState.getPlaylist() != null && playerState.getPlaylist().equals(playlist)) {
                playerState.setPlaying(!playerState.isPlaying());
            } else {
                playerState.playPlaylist(Arrays.stream(tracks).toList(), true, playlist);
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
        btnShuffle.addActionListener((event) -> playerState.playPlaylistShuffle(Arrays.stream(tracks).toList(),
                true, playlist));

        return btnShuffle;
    }

    private JButton getBtnEdit() {
        JButton btnEdit = new JButton();
        btnEdit.add(Utils.getLabelIcon("edit", 32));
        btnEdit.setBackground(null);
        btnEdit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEdit.setBorder(null);
        btnEdit.addActionListener((event) -> {
            Form form = new Form(MainFrame.getInstance(), btnEdit, "Enter new playlist name");
            form.addSubmitAction(e -> handleEditPlaylist(form));
            form.addCancelAction(e -> form.setVisible(false));
            form.pack();
            form.setVisible(true);
        });
        return btnEdit;
    }

    private void handleEditPlaylist(Form form) {
        String newName = form.getPlaylistName();
        if (newName != null) {
            int result = playlistsDAO.updateOne(newName, playlist.getId());
            if (result == 1) {
                form.setVisible(false);
                playlist = new Playlist(playlist.getId(), newName, playlist.getTrackCount());
                heading.setTitle(playlist.getName());
                heading.setSubtitle(playlist.getTrackCount() + " Song(s)");
                playerState.refresh();
            }
        }
    }

    private JButton getBtnDelete() {
        JButton btnDelete = new JButton();
        btnDelete.add(Utils.getLabelIcon("delete", 32));
        btnDelete.setBackground(null);
        btnDelete.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDelete.setBorder(null);
        btnDelete.addActionListener(e -> {
            ConfirmForm form = new ConfirmForm(MainFrame.getInstance());
            form.addSubmitAction(event -> handleDeletePlaylist(playlist.getId(), form));
            form.addCancelAction(event -> form.setVisible(false));
            form.pack();
            form.setLocationRelativeTo(null);
            form.setVisible(true);
        });
        return btnDelete;
    }

    private void handleDeletePlaylist(int playlistId, ConfirmForm form) {
        playlistsDAO.deleteOne(playlistId);
        form.setVisible(false);
        playerState.refresh();
        pageChangeCommand.execute();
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
        btnPlay.setText(playerState.getPlaylist() != null
                && playerState.getPlaylist().equals(playlist)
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
