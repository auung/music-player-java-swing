package main.java.db;

import main.java.Utils;
import main.java.model.Track;

import java.io.File;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TracksDAO implements DAO<Track> {
    private static volatile TracksDAO instance;
    private final Database database;

    private TracksDAO(Database database) {
        this.database = database;
    }

    @Override
    public int insertOne(Track track) {
        return 0;
    }

    @Override
    public Track getOne(String value) {
        return null;
    }

    @Override
    public Track getOne(int id) {
        String query = """
                    SELECT
                        t.id id, t.name name, t.track_length, t.file_name, t.data,
                        al.name album,
                        ar.name artist
                    FROM tracks t
                    JOIN albums al ON al.id = t.album_id
                    JOIN artists ar ON ar.id = al.artist_id
                    WHERE id = ?
                """;

        try (Connection connection = database.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return parseResultSet(rs);
            } else {
                return null;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Track[] getAll() {
        List<Track> tracks = new ArrayList<>();
        String query = """
                    SELECT
                        t.id id, t.name name, t.track_length, t.file_name, t.data,
                        al.name album,
                        ar.name artist
                    FROM tracks t
                    JOIN albums al ON al.id = t.album_id
                    JOIN artists ar ON ar.id = al.artist_id
                """;

        try (Connection connection = database.getConnection();
             Statement stmt = connection.createStatement()) {

            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                tracks.add(parseResultSet(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return tracks.toArray(Track[]::new);
    }

    @Override
    public Track[] getAll(int i) {
        return new Track[0];
    }

    public Track[] getByAlbum(int albumId) {
        List<Track> tracks = new ArrayList<>();
        String query = """
                    SELECT
                        t.id id, t.name name, t.track_length, t.file_name, t.data,
                        al.name album,
                        ar.name artist
                    FROM tracks t
                    JOIN albums al ON al.id = t.album_id
                    JOIN artists ar ON ar.id = al.artist_id
                    WHERE al.id = ?
                """;

        try (Connection connection = database.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, albumId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                tracks.add(parseResultSet(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return tracks.toArray(Track[]::new);
    }

    public Track[] getByPlaylist(int playlistId) {
        List<Track> tracks = new ArrayList<>();
        String query = """
                    SELECT
                        t.id id, t.name name, t.track_length, t.file_name, t.data,
                        al.name album,
                        ar.name artist
                    FROM tracks t
                    JOIN playlists_tracks pt ON pt.track_id = t.id
                    JOIN albums al ON al.id = t.album_id
                    JOIN artists ar ON ar.id = al.artist_id
                    WHERE pt.playlist_id = ?
                """;

        try (Connection connection = database.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, playlistId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                tracks.add(parseResultSet(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return tracks.toArray(Track[]::new);
    }

    public Track[] getByFavorites(int userId) {
        List<Track> tracks = new ArrayList<>();
        String query = """
                    SELECT
                        t.id id, t.name name, t.track_length, t.file_name, t.data,
                        al.name album,
                        ar.name artist
                    FROM tracks t
                    JOIN favorites f ON f.track_id = t.id
                    JOIN albums al ON al.id = t.album_id
                    JOIN artists ar ON ar.id = al.artist_id
                    WHERE f.user_id = ?
                """;

        try (Connection connection = database.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                tracks.add(parseResultSet(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return tracks.toArray(Track[]::new);
    }

    @Override
    public Track parseResultSet(ResultSet rs) {
        try {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            String album = rs.getString("album");
            String artist = rs.getString("artist");
            String fileName = rs.getString("file_name");
            int trackLength = rs.getInt("track_length");
            String tempDir = Utils.getTempDir("/tracks");
            File data = Utils.writeToTempDir(tempDir + "/" + fileName, rs.getBytes("data"));

            return new Track(id, name, artist, album, data, trackLength);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static TracksDAO getInstance(Database database) {
        TracksDAO result = instance;
        if (result != null) {
            return result;
        }

        synchronized (TracksDAO.class) {
            if (instance == null) {
                instance = new TracksDAO(database);
            }
            return instance;
        }
    }
}
