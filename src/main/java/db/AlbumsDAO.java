package main.java.db;

import main.java.Utils;
import main.java.model.Album;

import java.io.File;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlbumsDAO implements DAO<Album> {
    private static volatile AlbumsDAO instance;
    private final Database database;

    private AlbumsDAO(Database database) {
        this.database = database;
    }

    @Override
    public int insertOne(Album album) {
        return 0;
    }

    @Override
    public Album getOne(String value) {
        return null;
    }

    @Override
    public Album getOne(int id) {
        String query = """
            SELECT
                al.id,
                al.name,
                ar.name artist,
                al.cover_img,
                al.file_name
            FROM albums al
            JOIN artists ar
                ON ar.id = al.artist_id
            WHERE al.id = ?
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

    public Album[] getAll() {
        List<Album> albums = new ArrayList<>();
        String query = """
            SELECT
                al.id,
                al.name,
                ar.name artist,
                al.cover_img,
                al.file_name
            FROM albums al
            JOIN artists ar
                ON ar.id = al.artist_id
        """;

        try (Connection connection = database.getConnection();
             Statement stmt = connection.createStatement()) {

            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                albums.add(parseResultSet(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return albums.toArray(Album[]::new);
    }

    @Override
    public Album[] getAll(int i) {
        return new Album[0];
    }

    public Album[] getTodaysHits() {
        return getAll();
    }

    public Album[] getTreding() {
        return getAll();
    }

    public Album[] getNew() {
        return getAll();
    }

    @Override
    public Album parseResultSet(ResultSet rs) {
        try {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            String artist = rs.getString("artist");
            String fileName = rs.getString("file_name");
            String tempDir = Utils.getTempDir("/thumbnails");
            File cover = Utils.writeToTempDir(tempDir + "/" + fileName, rs.getBytes("cover_img"));

            return new Album(id, name, artist, cover);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public static AlbumsDAO getInstance(Database database) {
        AlbumsDAO result = instance;
        if (result != null) {
            return result;
        }

        synchronized(AlbumsDAO.class) {
            if (instance == null) {
                instance = new AlbumsDAO(database);
            }
            return instance;
        }
    }
}
