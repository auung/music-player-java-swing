package main.java.page.controller;

import main.java.Config;
import main.java.State;
import main.java.command.Command;
import main.java.command.PageChangeCommand;
import main.java.db.AlbumsDAO;
import main.java.db.Database;
import main.java.db.PlaylistsDAO;
import main.java.db.TracksDAO;
import main.java.model.Album;
import main.java.model.Playlist;
import main.java.page.model.OverviewModel;
import main.java.page.utils.Card;
import main.java.page.utils.Hero;
import main.java.page.utils.Section;
import main.java.page.view.HomeOverview;
import main.java.page.view.albums.AlbumDetails;

import javax.swing.*;
import java.io.File;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.Objects;

public class HomeController implements PageController {
    private final State state = State.getInstance();
    private final Database database = Database.getInstance(Config.DB_NAME, Config.DB_USERNAME, Config.DB_PASSWORD);
    private final TracksDAO tracksDAO = TracksDAO.getInstance(database);
    private final AlbumsDAO albumsDAO = AlbumsDAO.getInstance(database);
    private final PlaylistsDAO playlistsDAO = PlaylistsDAO.getInstance(database);
    private final HomeOverview homeOverview;
    private final OverviewModel overviewModel;
    private AlbumDetails albumDetails;
    private final Command pageChangeCommand;

    public HomeController() {
        homeOverview = new HomeOverview();
        pageChangeCommand = new PageChangeCommand(this);
        overviewModel = new OverviewModel("Home", new Section[] {
                getSectionAlbums("Trending"),
                getSectionAlbums("New Albums"),
                getSectionPlaylists("My Playlists")
        });

        updateView();
    }

    private Section getSectionAlbums(String heading) {
        Album[] albums = switch (heading) {
            case "Trending" -> albumsDAO.getTreding();
            case "Today's Hits" -> albumsDAO.getTodaysHits();
            case "New Albums" -> albumsDAO.getNew();
            default -> new Album[0];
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

    private Section getSectionPlaylists(String heading) {
        Playlist[] playlists;
        playlists = playlistsDAO.getAll(state.getCurrentUser().getId());
        Section section = new Section(heading);
        if (playlists.length == 0) {
            section.addContent(homeOverview.getEmptyPanel());
        } else {
            Card[] cards = Arrays.stream(playlists)
                    .map(playlist -> {
                        try {
                            return new Card(
                                    playlist.getId(),
                                    playlist.getName(),
                                    playlist.getTrackCount() + " Song(s)",
                                    new File(getClass().getResource("/covers/default.jpg").toURI()),
                                    pageChangeCommand
                            );
                        } catch (URISyntaxException e) {
                            throw new RuntimeException(e);
                        }
                    })
                    .toArray(Card[]::new);
            section.addContent(cards);
        }

        return section;
    }

    private void updateView() {
        homeOverview.addHeading(overviewModel.getHeading());
        homeOverview.addHero(new Hero());
        for (Section section : overviewModel.getSections()) {
            homeOverview.addSection(section);
        }
    }

    public JPanel getPanel() {
        return homeOverview;
    }

    @Override
    public void showOverviewPage() {

    }

    @Override
    public void showDetailsPage(int id) {

    }
}
