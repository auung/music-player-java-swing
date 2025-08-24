package main.java.model;

public class Playlist {
    private int id;
    private String name;
    private int trackCount;
    private int userId;

    public Playlist(int id, String name, int trackCount) {
        this.id = id;
        this.name = name;
        this.trackCount = trackCount;
    }

    public Playlist(String name, int userId) {
        this.name = name;
        this.userId = userId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTrackCount() {
        return trackCount;
    }

    public void setTrackCount(int trackCount) {
        this.trackCount = trackCount;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
