package main.java.model;

import main.java.Utils;

import java.io.File;

public class Track {
    private int id;
    private String name;
    private String artist;
    private String album;
    private File data;
    private int length;

    public Track(String name, String artist, String album, File data) {
        this.name = name;
        this.artist = artist;
        this.album = album;
        this.data = data;
        this.length = Utils.getTrackLength(data);
    }

    public Track(int id, String name, String artist, String album, File data, int length) {
        this.id = id;
        this.name = name;
        this.artist = artist;
        this.album = album;
        this.data = data;
        this.length = length;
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

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public File getData() {
        return data;
    }

    public void setData(File data) {
        this.data = data;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public String getFileName() {
        return data.getName();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
