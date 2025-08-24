package main.java.db;

import main.java.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsersDAO implements DAO<User> {
    private static volatile UsersDAO instance;
    private final Database database;

    private UsersDAO(Database database) {
        this.database = database;
    }

    @Override
    public int insertOne(User user) {
        String query = """
            INSERT INTO users (name, email, password)
            VALUES (?, ?, ?)
            RETURNING id;
        """;

        try (Connection connection = database.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getPassword());
            ResultSet rs = stmt.executeQuery();
            rs.next();
            return rs.getInt("id");

        } catch (SQLException e) {
            System.out.println(e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public User getOne(String value) {
        String query = """
            SELECT * FROM users
            WHERE email = ?;
        """;

        try (Connection connection = database.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, value);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return parseResultSet(rs);
            } else {
                return null;
            }


        } catch (SQLException e) {
            System.out.println(e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public User getOne(int id) {
        String query = """
            SELECT * FROM users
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
            System.out.println(e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public User[] getAll() {
        return new User[0];
    }

    @Override
    public User[] getAll(int i) {
        return new User[0];
    }

    @Override
    public User parseResultSet(ResultSet rs) {
        try {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            String email = rs.getString("email");
            String password = rs.getString("password");

            return new User(id, name, email, password);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public static UsersDAO getInstance(Database database) {
        UsersDAO result = instance;
        if (result != null) {
            return result;
        }

        synchronized(UsersDAO.class) {
            if (instance == null) {
                instance = new UsersDAO(database);
            }
            return instance;
        }
    }
}
