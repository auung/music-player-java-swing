package test;

import main.java.db.AlbumsDAO;
import main.java.db.Database;
import main.java.model.Album;

public class IOTest {
    public static void main(String[] args) {
        new IOTest().test();
    }

    private void test() {
        Database db = Database.getInstance("music_db", "postgres", "123");
        AlbumsDAO albumsDAO = AlbumsDAO.getInstance(db);
        Album[] albums = albumsDAO.getAll();
        System.out.println();
    }
}
