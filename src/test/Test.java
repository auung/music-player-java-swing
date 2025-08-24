package test;

import main.java.db.Database;

import java.io.File;
import java.net.URISyntaxException;

public class Test {
    public static void main(String[] args) throws URISyntaxException {
        Test t = new Test();
        t.test();
    }

    public void test() throws URISyntaxException {
        Database db = Database.getInstance("music_db", "postgres", "123");
        String song1 = "Post Malone - Buyer Beware (Official Audio).mp3";
        File file1 = new File("D:\\Web Projects\\Java\\music-player-swing\\src\\main\\resources\\tracks\\" + song1);
        // db.insertTrack(new Track("Buyer Beware", "Post Malone", "Austin", file1));

    }
}
