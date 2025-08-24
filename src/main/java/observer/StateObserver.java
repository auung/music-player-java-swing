package main.java.observer;

import main.java.State;

import java.util.ArrayList;
import java.util.List;

public class StateObserver {
    private static final List<StateSubscriber> subscribers = new ArrayList<>();

    public StateObserver() {}

    public static void addSubscriber(StateSubscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void notify(State state) {
        List<StateSubscriber> subscribersTemp = new ArrayList<>(subscribers);
        for (StateSubscriber subscriber : subscribersTemp) {
            subscriber.update(state);
        }
    }
}
