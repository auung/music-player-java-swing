package main.java.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PlaylistsTracksDAO {
    private static volatile PlaylistsTracksDAO instance;
    private final Database database;

    private PlaylistsTracksDAO(Database database) {
        this.database = database;
    }

    public int insertOne(int playlistId, int trackId) {
        String query = """
            INSERT INTO playlists_tracks (playlist_id, track_id)
            VALUES (?, ?)
            ON CONFLICT DO NOTHING;
        """;

        try (Connection connection = database.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, playlistId);
            stmt.setInt(2, trackId);
            return stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteOne(int playlistId, int trackId) {
        String query = """
            DELETE FROM playlists_tracks
            WHERE playlist_id = ? AND track_id = ?;
        """;

        try (Connection connection = database.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, playlistId);
            stmt.setInt(2, trackId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteAll(int playlistId) {
        String query = """
            DELETE FROM playlists_tracks
            WHERE playlist_id = ?;
        """;

        try (Connection connection = database.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, playlistId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static PlaylistsTracksDAO getInstance(Database database) {
        PlaylistsTracksDAO result = instance;
        if (result != null) {
            return result;
        }

        synchronized(PlaylistsTracksDAO.class) {
            if (instance == null) {
                instance = new PlaylistsTracksDAO(database);
            }
            return instance;
        }
    }
}
