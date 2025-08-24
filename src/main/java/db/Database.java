package main.java.db;

import main.java.Config;
import main.java.model.Track;

import java.io.*;
import java.sql.*;

public class Database {
    private static Database instance;

    private final String dbName;
    private final String username;
    private final String password;
    private Connection connection;

    private Database(String dbName, String username, String password) {
        this.dbName = dbName;
        this.username = username;
        this.password = password;

        createConnection();
    }

    private void createConnection() {
        try {
            Class.forName("org.postgresql.Driver");
            Connection connection = DriverManager.getConnection(Config.DB_URL + dbName,
                    username, password);

            if (connection != null) {
                System.out.println("db connection success!");
            } else {
                System.out.println("db connection failed");
            }

            this.connection = connection;

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Connection getConnection() {
        try {
            if (connection.isClosed()) {
                createConnection();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return connection;
    }

    public void insertTrack(Track track) {
        int artistId = insertArtist(track.getArtist());
        int albumId = insertAlbum(track.getAlbum(), artistId);

        String query = """
            INSERT INTO tracks (name, track_length, data, album_id, file_name)
            VALUES (?, ?, ?, ?, ?)
            ON CONFLICT (name, album_id) DO NOTHING;
        """;

        try {
            File file = track.getData();
            FileInputStream fis = new FileInputStream(file);

            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, track.getName());
            stmt.setInt(2, track.getLength());
            stmt.setBinaryStream(3, fis, (int) file.length());
            stmt.setInt(4, albumId);
            stmt.setString(5, track.getFileName());

            stmt.executeUpdate();
            System.out.println("MP3 file inserted successfully!");

        } catch (SQLException | FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public int insertAlbum(String name, int artistId) {
        String query = """
            WITH upsert AS (
                INSERT INTO albumsOverview (name, artist_id)
                VALUES (?, ?)
                ON CONFLICT (name, artist_id) DO NOTHING
                RETURNING id
            )
            SELECT id FROM upsert
            UNION ALL
            SELECT id FROM albumsOverview WHERE name = ? AND artist_id = ?
            LIMIT 1;
        """;

        try {
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, name);
            stmt.setInt(2, artistId);
            stmt.setString(3, name);
            stmt.setInt(4, artistId);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            } else {
                return 0;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int insertArtist(String name) {
        String query = """
            WITH upsert AS (
                INSERT INTO artists (name)
                VALUES (?)
                ON CONFLICT (name) DO NOTHING
                RETURNING id
            )
            SELECT id FROM upsert
            UNION ALL
            SELECT id FROM artists WHERE name = ?
            LIMIT 1;
        """;

        try {
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, name);
            stmt.setString(2, name);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            } else {
                return 0;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Database getInstance(String dbName, String username, String password) {
        Database result = instance;
        if (result != null) {
            return result;
        }

        synchronized(Database.class) {
            if (instance == null) {
                instance = new Database(dbName, username, password);
            }
            return instance;
        }
    }
}
