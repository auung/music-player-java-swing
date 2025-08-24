package test;

import main.java.db.Database;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DbInsert {
    public static void main(String[] args) {
        System.out.println("Test Empty");
    }

    private void insertCovers() {
        String dir = "D:\\Web Projects\\Java\\music-player-swing\\src\\main\\resources\\covers\\";
        File ballads1 = new File(dir + "ballads-1.jpg");
        File austin = new File(dir + "austin.jpg");

        String query = """
            UPDATE albumsOverview
            SET cover_img = ?
            WHERE id = 1;
            UPDATE albumsOverview
            SET cover_img = ?
            WHERE id = 3;
        """;

        try {
            Database db = Database.getInstance("music_db", "postgres", "123");
            Connection connection = db.getConnection();
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setBinaryStream(1, new FileInputStream(ballads1));
            stmt.setBinaryStream(2, new FileInputStream(austin));

            stmt.executeUpdate();
            System.out.println("Cover insert success");

        } catch (SQLException | FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
