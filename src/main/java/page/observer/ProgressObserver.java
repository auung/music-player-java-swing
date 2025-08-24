package main.java.page.observer;

import main.java.page.PlayerState;

import java.util.ArrayList;
import java.util.List;

public class ProgressObserver implements Observer {
    private static volatile ProgressObserver instance;
    private final List<Subscriber> subscribers = new ArrayList<>();

    public void addSubscriber(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void notify(PlayerState playerState) {
        for (Subscriber subscriber : subscribers) {
            subscriber.updateProgress(playerState);
        }
    }

    private ProgressObserver() {}
    public static ProgressObserver getInstance() {
        ProgressObserver result = instance;
        if (result != null) {
            return result;
        }

        synchronized(ProgressObserver.class) {
            if (instance == null) {
                instance = new ProgressObserver();
            }
            return instance;
        }
    }
}
