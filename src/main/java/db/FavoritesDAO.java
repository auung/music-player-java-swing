package main.java.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class FavoritesDAO {
    private static volatile FavoritesDAO instance;
    private final Database database;

    private FavoritesDAO(Database database) {
        this.database = database;
    }

    public int insertOne(int userId, int trackId) {
        String query = """
            INSERT INTO favorites (user_id, track_id)
            VALUES (?, ?)
            ON CONFLICT DO NOTHING;
        """;

        try (Connection connection = database.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, userId);
            stmt.setInt(2, trackId);
            return stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteOne(int userId, int trackId) {
        String query = """
            DELETE FROM favorites
            WHERE user_id = ? AND track_id = ?;
        """;

        try (Connection connection = database.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, userId);
            stmt.setInt(2, trackId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static FavoritesDAO getInstance(Database database) {
        FavoritesDAO result = instance;
        if (result != null) {
            return result;
        }

        synchronized(FavoritesDAO.class) {
            if (instance == null) {
                instance = new FavoritesDAO(database);
            }
            return instance;
        }
    }
}
