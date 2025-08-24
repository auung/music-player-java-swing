package main.java.page.observer;

import main.java.page.PlayerState;

import java.util.ArrayList;
import java.util.List;

public class PlaybackObserver implements Observer {
    private static volatile PlaybackObserver instance;
    private final List<Subscriber> subscribers = new ArrayList<>();

    private PlaybackObserver() {}

    public void addSubscriber(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void notify(PlayerState playerState) {
        for (Subscriber subscriber : subscribers) {
            subscriber.updatePlaybackMode(playerState);
        }
    }

    public static PlaybackObserver getInstance() {
        PlaybackObserver result = instance;
        if (result != null) {
            return result;
        }

        synchronized(PlaybackObserver.class) {
            if (instance == null) {
                instance = new PlaybackObserver();
            }
            return instance;
        }
    }
}
