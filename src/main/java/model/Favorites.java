package main.java.model;

public class Favorites {
    private final Track[] tracks;

    public Favorites(Track[] tracks) {
        this.tracks = tracks;
    }

    public Track[] getTracks() {
        return tracks;
    }

    public int getTrackCount() {
        return tracks.length;
    }
}
