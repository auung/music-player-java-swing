package main.java.page.controller;

import main.java.Config;
import main.java.State;
import main.java.command.Command;
import main.java.command.PageChangeCommand;
import main.java.db.AlbumsDAO;
import main.java.db.Database;
import main.java.db.TracksDAO;
import main.java.model.Album;
import main.java.model.Track;
import main.java.page.PlayerState;
import main.java.page.model.OverviewModel;
import main.java.page.observer.Subscriber;
import main.java.page.utils.Card;
import main.java.page.utils.Section;
import main.java.page.view.Page;
import main.java.page.view.albums.AlbumDetails;
import main.java.page.view.albums.AlbumsContainer;
import main.java.page.view.albums.AlbumsOverview;

import java.awt.*;
import java.util.*;

public class AlbumsController implements PageController, Subscriber {
    private final State state = State.getInstance();
    private final Database database = Database.getInstance(Config.DB_NAME, Config.DB_USERNAME, Config.DB_PASSWORD);
    private final TracksDAO tracksDAO = TracksDAO.getInstance(database);
    private final AlbumsDAO albumsDAO = AlbumsDAO.getInstance(database);
    private final OverviewModel overviewModel;
    private final Page albumsContainer;
    private final CardLayout cardLayout;
    private final AlbumsOverview albumsOverview;
    private final Command pageChangeCommand;
    private AlbumDetails albumDetails;

    public AlbumsController() {
        pageChangeCommand = new PageChangeCommand(this);
        albumsContainer = new AlbumsContainer();
        cardLayout = (CardLayout) albumsContainer.getLayout();
        albumsOverview = new AlbumsOverview();
        overviewModel = new OverviewModel("Albums", new Section[] {
                getSection("Today's Hits"),
                getSection("My Albums")
        });

        updateView();
    }

    private Section getSection(String heading) {
        Album[] albums = switch (heading) {
           case "Today's Hits" -> albumsDAO.getTodaysHits();
           case "My Albums" -> albumsDAO.getAll();
           default -> null;
        };
        assert albums != null;
        Card[] cards = Arrays.stream(albums)
                .map(album -> new Card(
                        album.getId(),
                        album.getName(),
                        album.getArtist(),
                        album.getCover(),
                        pageChangeCommand
                ))
                .toArray(Card[]::new);

       Section section = new Section(heading);
       section.addContent(cards);

       return section;
    }

    private void updateView() {
        albumsOverview.addHeading(overviewModel.getHeading());
        for (Section section : overviewModel.getSections()) {
            albumsOverview.addSection(section);
        }
        albumsOverview.addGlue();
        albumsContainer.add(albumsOverview, albumsOverview.getClass().getSimpleName());
    }

    @Override
    public void showOverviewPage() {
        cardLayout.show(albumsContainer, albumsOverview.getClass().getSimpleName());
        albumsContainer.remove(albumDetails);
        state.setCurrentPage(state.getCurrentPage());
    }

    @Override
    public void showDetailsPage(int id) {
        Album album = albumsDAO.getOne(id);
        Track[] tracks = tracksDAO.getByAlbum(id);

        albumDetails = new AlbumDetails(album, tracks, pageChangeCommand);
        String simpleName = albumDetails.getClass().getSimpleName();
        albumsContainer.add(albumDetails, simpleName);
        cardLayout.show(albumsContainer, simpleName);
        state.setCurrentPage(state.getCurrentPage());
    }

    public Page getPanel() {
        return albumsContainer;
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
