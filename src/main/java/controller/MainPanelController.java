package main.java.controller;

import main.java.State;
import main.java.model.MainPanelModel;
import main.java.observer.StateObserver;
import main.java.observer.StateSubscriber;
import main.java.page.controller.AlbumsController;
import main.java.page.controller.FavoritesController;
import main.java.page.controller.HomeController;
import main.java.page.controller.PlaylistsController;
import main.java.view.MainPanel;

import javax.swing.*;

public class MainPanelController implements StateSubscriber {
    private final MainPanelModel mainPanelModel;
    private final MainPanel mainPanelView;

    public MainPanelController() {
        StateObserver.addSubscriber(this);
        this.mainPanelView = new MainPanel();
        this.mainPanelModel = new MainPanelModel(new JPanel[] {
                new HomeController().getPanel(),
                new PlaylistsController().getPanel(),
                new AlbumsController().getPanel(),
                new FavoritesController().getPanel()
        });
        updateView();
    }

    public MainPanel getPanel() {
        return mainPanelView;
    }

    public void updateView() {
        JPanel[] pages = mainPanelModel.getPages();

        for (JPanel page : pages) {
            mainPanelView.addPage(page, page.getClass().getSimpleName());
        }
    }

    @Override
    public void update(State state) {
        if (state.getCurrentPage() != -1) {
            JPanel[] pages = mainPanelModel.getPages();
            JPanel targetPage = pages[state.getCurrentPage()];
            mainPanelView.updatePage(targetPage.getClass().getSimpleName());
        }
    }
}
