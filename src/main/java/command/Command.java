package main.java.command;

import main.java.model.Track;

public interface Command {
    void execute();
    void execute(int id);
    void execute(Track[] tracks);
}
