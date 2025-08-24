package main.java.page.observer;

import main.java.page.PlayerState;

public interface Observer {
    void notify(PlayerState playerState);
}
