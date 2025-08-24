package main.java.page.observer;

import main.java.page.PlayerState;

import java.util.ArrayList;
import java.util.List;

public class PlayerStateObserver implements Observer {
    private static volatile PlayerStateObserver instance;
    private final List<Subscriber> subscribers = new ArrayList<>();

    private PlayerStateObserver() {}

    public void addSubscriber(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void notify(PlayerState playerState) {
        for (Subscriber subscriber : subscribers) {
            subscriber.update(playerState);
        }
    }

    public static PlayerStateObserver getInstance() {
        PlayerStateObserver result = instance;
        if (result != null) {
            return result;
        }

        synchronized(PlayerStateObserver.class) {
            if (instance == null) {
                instance = new PlayerStateObserver();
            }
            return instance;
        }
    }
}
