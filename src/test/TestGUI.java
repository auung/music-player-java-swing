package test;

import main.java.db.AlbumsDAO;
import main.java.db.Database;
import main.java.model.Album;

import javax.swing.*;
import java.awt.*;

public class TestGUI {
    public static void main(String[] args) {
        new TestGUI().scalingMethod();
    }

    private void scalingMethod() {
        Database db = Database.getInstance("music_db", "postgres", "123");
        AlbumsDAO albumsDAO = AlbumsDAO.getInstance(db);
        Album[] albums = albumsDAO.getAll();

        JFrame frm = new JFrame();
        frm.setTitle("My Music Player");
        frm.setSize(new Dimension(1200, 800));
        frm.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frm.setExtendedState(Frame.MAXIMIZED_BOTH);
        frm.setLayout(new FlowLayout(FlowLayout.LEFT, 40, 0));

        frm.setVisible(true);
    }
}
