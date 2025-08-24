package main.java.db;

import main.java.model.Playlist;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlaylistsDAO implements DAO<Playlist>{
    private static volatile PlaylistsDAO instance;
    private final Database database;

    private PlaylistsDAO(Database database) {
        this.database = database;
    }

    @Override
    public int insertOne(Playlist playlist) {
        String query = """
            INSERT INTO playlists (name, user_id)
            VALUES (?, ?);
        """;

        try (Connection connection = database.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, playlist.getName());
            stmt.setInt(2, playlist.getUserId());
            return stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int updateOne(String newName, int playlistId) {
        String query = """
            UPDATE playlists
            SET name = ?
            WHERE id = ?;
        """;

        try (Connection connection = database.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, newName);
            stmt.setInt(2, playlistId);
            return stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Playlist getOne(String v) {
        return null;
    }

    @Override
    public Playlist getOne(int id) {
        String query = """
            SELECT
                *,
                (
                    SELECT COUNT(*)
                    FROM playlists_tracks pt
                    WHERE pt.playlist_id = p.id
                ) track_count
            FROM playlists p
            WHERE id = ?;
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
    public Playlist[] getAll() {
        return new Playlist[0];
    }

    @Override
    public Playlist[] getAll(int id) {
        String query = """
            SELECT
                *,
                (
                    SELECT COUNT(*)
                    FROM playlists_tracks pt
                    WHERE pt.playlist_id = p.id
                ) track_count
            FROM playlists p
            WHERE user_id = ?;
        """;

        try (Connection connection = database.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            List<Playlist> playlists = new ArrayList<>();
            while (rs.next()) {
                playlists.add(parseResultSet(rs));
            }

            return playlists.toArray(Playlist[]::new);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteOne(int playlistId) {
        PlaylistsTracksDAO playlistsTracksDAO = PlaylistsTracksDAO.getInstance(database);
        playlistsTracksDAO.deleteAll(playlistId);

        String query = """
            DELETE FROM playlists
            WHERE id = ?;
        """;

        try (Connection connection = database.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, playlistId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Playlist parseResultSet(ResultSet rs) {
        try {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int tracKCount = rs.getInt("track_count");

            return new Playlist(id, name, tracKCount);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static PlaylistsDAO getInstance(Database database) {
        PlaylistsDAO result = instance;
        if (result != null) {
            return result;
        }

        synchronized(PlaylistsDAO.class) {
            if (instance == null) {
                instance = new PlaylistsDAO(database);
            }
            return instance;
        }
    }
}
