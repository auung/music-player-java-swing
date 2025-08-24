package main.java.page.controller;

import main.java.Config;
import main.java.State;
import main.java.command.Command;
import main.java.db.*;
import main.java.model.Album;
import main.java.model.Favorites;
import main.java.model.Playlist;
import main.java.model.Track;
import main.java.page.PlayerState;
import main.java.page.observer.PlayerStateObserver;
import main.java.page.observer.RefreshObserver;
import main.java.page.observer.Subscriber;
import main.java.page.utils.Table;
import main.java.page.utils.TableRow;
import main.java.page.utils.AddForm;
import main.java.view.MainFrame;

import javax.swing.*;
import java.util.Arrays;

public class TableController implements Subscriber {
    private final State state = State.getInstance();
    private final PlayerState playerState = PlayerState.getInstance();
    private final Database database = Database.getInstance(Config.DB_NAME, Config.DB_USERNAME, Config.DB_PASSWORD);
    private final TracksDAO tracksDAO = TracksDAO.getInstance(database);
    private final AlbumsDAO albumsDAO = AlbumsDAO.getInstance(database);
    private final PlaylistsDAO playlistsDAO = PlaylistsDAO.getInstance(database);
    private final PlaylistsTracksDAO playlistsTracksDAO = PlaylistsTracksDAO.getInstance(database);
    private final FavoritesDAO favoritesDAO = FavoritesDAO.getInstance(database);

    private final Track[] tracks;
    private final int[] favoritesList;
    private Favorites favorites;
    private Table table;
    private Album album;
    private Playlist playlist;
    private final Command pageChangeCommand;

    public TableController(Track[] tracks, Favorites favorites, Command pageChangeCommand) {
        this.tracks = tracks;
        Track[] favs = favorites.getTracks();
        this.favorites = favorites;
        this.favoritesList = Arrays.stream(favs).mapToInt(Track::getId).toArray();
        this.pageChangeCommand = pageChangeCommand;
        initTable(false);
    }

    public TableController(Track[] tracks, Album album, Command pageChangeCommand) {
        this.tracks = tracks;
        this.album = album;
        Track[] favs = tracksDAO.getByFavorites(state.getCurrentUser().getId());
        this.favoritesList = Arrays.stream(favs).mapToInt(Track::getId).toArray();
        this.pageChangeCommand = pageChangeCommand;
        initTable(false);
    }

    public TableController(Track[] tracks, Playlist playlist, Command pageChangeCommand) {
        this.tracks = tracks;
        this.playlist = playlist;
        Track[] favs = tracksDAO.getByFavorites(state.getCurrentUser().getId());
        this.favoritesList = Arrays.stream(favs).mapToInt(Track::getId).toArray();
        this.pageChangeCommand = pageChangeCommand;
        initTable(true);
    }

    private void initTable(boolean isPlaylist) {
        RefreshObserver.getInstance().addSubscriber(this);
        PlayerStateObserver.getInstance().addSubscriber(this);
        table = new Table();
        table.addHeader();

        for (int i = 0; i < tracks.length; i++) {
            Track track = tracks[i];
            int number = i + 1;
            TableRow tableRow = new TableRow(String.valueOf(number), track, isPlaylist);
            tableRow.toggleBtnFav(
                    Arrays.stream(favoritesList).anyMatch(id -> id == track.getId())
            );
            tableRow.toggleBtnPlay(
                    playerState.isPlaying() && playerState.getCurrentTrack().getId() == track.getId()
            );

            int finalI = i;
            tableRow.addActionPlay(e -> handlePlay(finalI));
            tableRow.addActionFav(e -> {
                handleFav(track.getId());
                if (favorites != null) {
                    pageChangeCommand.execute(state.getCurrentUser().getId());
                }
            });
            tableRow.addActionPlaylist(e -> {
                if (isPlaylist) {
                    handleRemove(track.getId());
                    pageChangeCommand.execute(playlist.getId());
                } else {
                    handleAdd(track.getId());
                }
            });
            table.addRow(tableRow);
        }
    }

    private void handlePlay(int id) {
        if (album == null) {
            if (playerState.getCurrentTrack() != null && playerState.getCurrentTrack().equals(tracks[id])) {
                playerState.setPlaying(!playerState.isPlaying());
            } else {
                playerState.playAlbum(Arrays.stream(tracks).toList(), true, album, id);
            }
        } else {
            if (playerState.getCurrentTrack() != null && playerState.getCurrentTrack().equals(tracks[id])) {
                playerState.setPlaying(!playerState.isPlaying());
            } else {
                playerState.playPlaylist(Arrays.stream(tracks).toList(), true, playlist, id);
            }
        }
    }

    private void showAddForm(int trackId) {
        Playlist[] playlists = playlistsDAO.getAll(state.getCurrentUser().getId());
        JFrame frame = MainFrame.getInstance();
        AddForm addForm = new AddForm(frame, playlists);
        addForm.addCancelAction(e -> addForm.setVisible(false));
        addForm.addSubmitAction(e -> {
            handleAddSubmit(addForm.getCheckboxValues(), trackId);
            addForm.setVisible(false);
            playerState.refresh();
        });
        addForm.pack();
        addForm.setLocationRelativeTo(null);
        addForm.setVisible(true);
    }

    private void handleAdd(int id) {
        showAddForm(id);
    }

    private void handleRemove(int trackId) {
        int playlistId = playlist.getId();
        playlistsTracksDAO.deleteOne(playlistId, trackId);
    }

    private void handleFav(int trackId) {
        int userId = state.getCurrentUser().getId();
        if (Arrays.stream(favoritesList).anyMatch(i -> i == trackId)) {
            favoritesDAO.deleteOne(userId, trackId);
        } else {
            favoritesDAO.insertOne(userId, trackId);
        }

        if (favorites != null) {
            pageChangeCommand.execute(state.getCurrentUser().getId());

        } else if (album != null) {
            pageChangeCommand.execute(album.getId());
            playerState.refresh();

        } else if (playlist != null) {
            pageChangeCommand.execute(playlist.getId());
            playerState.refresh();
        }
    }

    private void handleAddSubmit(int[] playlistIds, int trackId) {
        for (int playlistId : playlistIds) {
            playlistsTracksDAO.insertOne(playlistId, trackId);
        }
    }

    public JPanel getPanel() {
        return table;
    }

    @Override
    public void update(PlayerState playerState) {
        if (playerState.getCurrentTrack() != null) {
            table.updatePlayBtn(playerState.getCurrentTrack().getId());
        }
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
