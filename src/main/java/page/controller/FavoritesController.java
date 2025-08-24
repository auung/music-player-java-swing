package main.java.page.controller;

import main.java.Config;
import main.java.State;
import main.java.command.Command;
import main.java.command.PageChangeCommand;
import main.java.db.Database;
import main.java.db.TracksDAO;
import main.java.model.Favorites;
import main.java.page.PlayerState;
import main.java.page.observer.RefreshObserver;
import main.java.page.observer.Subscriber;
import main.java.page.view.favorites.FavoritesContainer;
import main.java.page.view.favorites.FavoritesDetails;

import javax.swing.*;
import java.awt.*;

public class FavoritesController implements PageController, Subscriber {
    State state = State.getInstance();
    Database database = Database.getInstance(Config.DB_NAME, Config.DB_USERNAME, Config.DB_PASSWORD);
    TracksDAO tracksDAO = TracksDAO.getInstance(database);
    FavoritesDetails favoritesDetails;
    FavoritesContainer favoritesContainer;
    CardLayout cardLayout;
    Command pageChangeCommand;

    public FavoritesController() {
        favoritesContainer = new FavoritesContainer();
        cardLayout = (CardLayout) favoritesContainer.getLayout();

        Favorites favorites = new Favorites(tracksDAO.getByFavorites(state.getCurrentUser().getId()));
        pageChangeCommand = new PageChangeCommand(this);

        favoritesDetails = new FavoritesDetails(favorites, pageChangeCommand);
        String simpleName = favoritesDetails.getClass().getSimpleName();
        favoritesContainer.add(favoritesDetails, simpleName);

        RefreshObserver.getInstance().addSubscriber(this);
    }

    public JPanel getPanel() {
        return favoritesContainer;
    }

    public void updateView() {
        String simpleName = favoritesDetails.getClass().getSimpleName();
        favoritesContainer.add(favoritesDetails, simpleName);
        cardLayout.show(favoritesContainer, simpleName);
        state.setCurrentPage(state.getCurrentPage());
    }

    @Override
    public void showOverviewPage() {

    }

    @Override
    public void showDetailsPage(int userId) {
        Favorites favorites = new Favorites(tracksDAO.getByFavorites(userId));
        favoritesDetails = new FavoritesDetails(favorites, pageChangeCommand);
        String simpleName = favoritesDetails.getClass().getSimpleName();
        favoritesContainer.add(favoritesDetails, simpleName);
        cardLayout.show(favoritesContainer, simpleName);
        state.setCurrentPage(state.getCurrentPage());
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
        showDetailsPage(state.getCurrentUser().getId());
    }
}
