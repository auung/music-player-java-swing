package main.java.observer;

import main.java.State;

public interface StateSubscriber {
    void update(State state);
}
