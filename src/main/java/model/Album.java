package main.java.model;

import java.io.File;

public class Album {
    private int id;
    private String name;
    private String artist;
    private File cover;

    public Album(int id, String name, String artist, File cover) {
        this.id = id;
        this.name = name;
        this.artist = artist;
        this.cover = cover;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public File getCover() {
        return cover;
    }

    public void setCover(File cover) {
        this.cover = cover;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
