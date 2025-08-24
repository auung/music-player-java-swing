package main.java.page.observer;

import main.java.page.PlayerState;

import java.util.ArrayList;
import java.util.List;

public class TrackObserver implements Observer{
    private static volatile TrackObserver instance;
    private final List<Subscriber> subscribers = new ArrayList<>();

    public void addSubscriber(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void notify(PlayerState playerState) {
        for (Subscriber subscriber : subscribers) {
            subscriber.updateTrack(playerState);
        }
    }

    private TrackObserver() {}
    public static TrackObserver getInstance() {
        TrackObserver result = instance;
        if (result != null) {
            return result;
        }

        synchronized(TrackObserver.class) {
            if (instance == null) {
                instance = new TrackObserver();
            }
            return instance;
        }
    }
}
