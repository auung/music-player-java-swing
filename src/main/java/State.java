package main.java;

import main.java.db.Database;
import main.java.db.UsersDAO;
import main.java.model.User;
import main.java.observer.StateObserver;
import main.java.page.PlayerState;
import main.java.page.observer.RefreshObserver;

import javax.swing.*;

public class State {
    private static volatile State instance;

    private int currentPage = -1;
    private User currentUser;
    private String mode;
    private JScrollBar scrollbar;
    private final PlayerState playerState = PlayerState.getInstance();

    private final StateObserver stateObserver;
    private final RefreshObserver refreshObserver;

    private State() {
        stateObserver = new StateObserver();
        refreshObserver = RefreshObserver.getInstance();
    }

    public static State getInstance() {
        State result = instance;
        if (result != null) {
            return result;
        }

        synchronized(State.class) {
            if (instance == null) {
                instance = new State();
            }
            return instance;
        }
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
        stateObserver.notify(getInstance());
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
        stateObserver.notify(this);
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
        stateObserver.notify(this);
    }

    public void setDevMode() {
        Database database = Database.getInstance(Config.DB_NAME, Config.DB_USERNAME, Config.DB_PASSWORD);
        UsersDAO usersDAO = UsersDAO.getInstance(database);
        this.currentUser = usersDAO.getOne(1);
        stateObserver.notify(this);
        setCurrentPage(0);
    }

    public void logout() {
        this.currentPage = -1;
        this.currentUser = null;
        this.mode = "login";
        playerState.logout();
        stateObserver.notify(this);
    }

    public JScrollBar getScrollbar() {
        return scrollbar;
    }

    public void setScrollbar(JScrollBar scrollbar) {
        this.scrollbar = scrollbar;
    }
}
