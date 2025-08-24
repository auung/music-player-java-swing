package main.java.controller;

import main.java.model.SidePanelModel;
import main.java.State;
import main.java.observer.StateObserver;
import main.java.observer.StateSubscriber;
import main.java.view.SidePanel;
import main.java.view.utils.btn.NavBtn;
import main.java.view.utils.btn.NavBtnBuilder;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class SidePanelController implements StateSubscriber {
    private final State state = State.getInstance();
    private final NavBtnBuilder navBtnBuilder = new NavBtnBuilder();
    private final SidePanelModel sidePanelModel;
    private final SidePanel sidePanelView;
    List<NavBtn> navBtns = new ArrayList<>();

    public SidePanelController() {
        StateObserver.addSubscriber(this);
        sidePanelModel = new SidePanelModel("Groovy", new String[][] {
                {"Home", "home"},
                {"Playlists", "queue_music"},
                {"Albums", "album"},
                {"Favorites", "favorite"}
        });
        sidePanelView = new SidePanel();
        navBtns = getNavBtns(sidePanelModel.getNavs());
        updateView();
    }

    private List<NavBtn> getNavBtns(String[][] navs) {
        List<NavBtn> navBtns = new ArrayList<>();

        for (String[] nav : navs) {
            NavBtn navBtn = navBtnBuilder.addIcon(nav[1]).addText(nav[0]).build();
            navBtn.addActionListener((event) -> handlleClick(navBtns, navBtn));
            navBtns.add(navBtn);
        }

        return navBtns;
    }

    private void handlleClick(List<NavBtn> navBtns, NavBtn navBtnTarget) {
        for (NavBtn navBtn : navBtns) {
            if (navBtn.equals(navBtnTarget)) {
                state.setCurrentPage(navBtns.indexOf(navBtn));
            }
        }
    }

    public JPanel getPanel() {
        return sidePanelView;
    }

    public void updateView() {
        String logo = sidePanelModel.getLogo();

        sidePanelView.setLogo(logo);
        for (NavBtn navBtn : navBtns) {
            sidePanelView.addComponent(navBtn);
        }
        sidePanelView.addGlue();
        sidePanelView.setName(state.getCurrentUser().getName());
        sidePanelView.addName();

        NavBtn btnLogout = navBtnBuilder.addIcon("logout").addText("Log Out").build();
        btnLogout.addActionListener(e -> state.logout());
        sidePanelView.addComponent(btnLogout);
    }

    @Override
    public void update(State state) {
        if (state.getCurrentPage() != -1) {
            NavBtn targetBtn = navBtns.get(state.getCurrentPage());
            for (NavBtn navBtn : navBtns) {
                navBtn.setActive(navBtn.equals(targetBtn));
            }
        }
    }
}
