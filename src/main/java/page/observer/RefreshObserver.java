package main.java.page.observer;

import main.java.page.PlayerState;

import java.util.ArrayList;
import java.util.List;

public class RefreshObserver implements Observer{
    private static volatile RefreshObserver instance;
    private final List<Subscriber> subscribers = new ArrayList<>();

    private RefreshObserver() {}

    public void addSubscriber(Subscriber subscriber) {

        subscribers.add(subscriber);
    }

    @Override
    public void notify(PlayerState playerState) {
        List<Subscriber> temp = new ArrayList<>(subscribers);
        for (Subscriber subscriber : temp) {
            subscriber.refresh(playerState);
        }
    }

    public static RefreshObserver getInstance() {
        RefreshObserver result = instance;
        if (result != null) {
            return result;
        }

        synchronized(RefreshObserver.class) {
            if (instance == null) {
                instance = new RefreshObserver();
            }
            return instance;
        }
    }
}
