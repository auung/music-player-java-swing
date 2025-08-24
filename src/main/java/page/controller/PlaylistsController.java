package main.java.page.controller;

import main.java.Config;
import main.java.State;
import main.java.command.Command;
import main.java.command.PageChangeCommand;
import main.java.db.Database;
import main.java.db.PlaylistsDAO;
import main.java.db.TracksDAO;
import main.java.model.Playlist;
import main.java.model.Track;
import main.java.page.PlayerState;
import main.java.page.observer.RefreshObserver;
import main.java.page.observer.Subscriber;
import main.java.page.utils.Card;
import main.java.page.utils.Form;
import main.java.page.utils.Section;
import main.java.page.view.Page;
import main.java.page.view.playlists.PlaylistDetails;
import main.java.page.view.playlists.PlaylistsContainer;
import main.java.page.view.playlists.PlaylistsOverview;
import main.java.view.MainFrame;

import java.awt.*;
import java.io.File;
import java.util.Arrays;

public class PlaylistsController implements PageController, Subscriber {
    private final State state = State.getInstance();
    private final Database database = Database.getInstance(Config.DB_NAME, Config.DB_USERNAME, Config.DB_PASSWORD);
    private final PlaylistsDAO playlistsDAO = PlaylistsDAO.getInstance(database);
    private final TracksDAO tracksDAO = TracksDAO.getInstance(database);
    private final PlaylistsOverview playlistsOverview;
    private final Page playlistContainer;
    private final CardLayout cardLayout;
    private final Command pageChangeCommand;
    private PlaylistDetails playlistDetails;
    private final Section section;

    public PlaylistsController() {
        pageChangeCommand = new PageChangeCommand(this);
        playlistContainer = new PlaylistsContainer();
        cardLayout = (CardLayout) playlistContainer.getLayout();

        RefreshObserver refreshObserver = RefreshObserver.getInstance();
        refreshObserver.addSubscriber(this);

        playlistsOverview = new PlaylistsOverview();
        playlistsOverview.addHeading("Playlists");
        section = getSection();
        playlistsOverview.addSection(section);
        playlistsOverview.addCreateAction(e -> showFormDialog(playlistsOverview.getCreateBtn()));
        playlistsOverview.addGlue();
        playlistContainer.add(playlistsOverview, playlistsOverview.getClass().getSimpleName());
    }

    private Section getSection() {
        Playlist[] playlists = playlistsDAO.getAll(state.getCurrentUser().getId());
        Section section = new Section("All playlists");

        if (playlists.length == 0) {
            section.addContent(playlistsOverview.getEmptyPanel());
        } else {
            Card[] cards = Arrays.stream(playlists)
                    .map(playlist -> new Card(
                            playlist.getId(),
                            playlist.getName(),
                            playlist.getTrackCount() + " Song(s)",
                            new File("D:\\Web Projects\\Java\\music-player-swing\\src\\main\\resources\\covers\\default.jpg"),
                            pageChangeCommand
                    ))
                    .toArray(Card[]::new);
            section.addContent(cards);
        }

        return section;
    }

    private void updateSection() {
        Playlist[] playlists = playlistsDAO.getAll(state.getCurrentUser().getId());

        try {
            section.remove(1);
        } catch (IndexOutOfBoundsException ignored) {}

        if (playlists.length == 0) {
            section.addContent(playlistsOverview.getEmptyPanel());
        } else {
            Card[] cards = Arrays.stream(playlists)
                    .map(playlist -> new Card(
                            playlist.getId(),
                            playlist.getName(),
                            playlist.getTrackCount() + " Songs",
                            new File("D:\\Web Projects\\Java\\music-player-swing\\src\\main\\resources\\covers\\default.jpg"),
                            pageChangeCommand
                    ))
                    .toArray(Card[]::new);
            section.addContent(cards);
        }

        playlistsOverview.revalidate();
        playlistsOverview.repaint();
    }

    private void showFormDialog(Component parentComponent) {
        Form form = new Form(MainFrame.getInstance(), parentComponent, "Enter playlist name");
        form.addSubmitAction(e -> handleCreatePlaylist(form));
        form.addCancelAction(e -> form.setVisible(false));
        form.pack();
        form.setVisible(true);
    }

    private void handleCreatePlaylist(Form form) {
        Playlist playlist = new Playlist(form.getPlaylistName(), state.getCurrentUser().getId());
        int result = playlistsDAO.insertOne(playlist);
        if (result == 1) {
            updateSection();
            form.setVisible(false);
        }
    }

    @Override
    public void showOverviewPage() {
        cardLayout.show(playlistContainer, playlistsOverview.getClass().getSimpleName());
        playlistContainer.remove(playlistDetails);
        state.setCurrentPage(state.getCurrentPage());
    }

    @Override
    public void showDetailsPage(int id) {
        Playlist playlist = playlistsDAO.getOne(id);
        Track[] tracks = tracksDAO.getByPlaylist(id);

        playlistDetails = new PlaylistDetails(playlist, tracks, pageChangeCommand);
        String simpleName = playlistDetails.getClass().getSimpleName();
        playlistContainer.add(playlistDetails, simpleName);
        cardLayout.show(playlistContainer, simpleName);
        state.setCurrentPage(state.getCurrentPage());
    }

    public Page getPanel() {
        return playlistContainer;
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
        updateSection();
    }
}
