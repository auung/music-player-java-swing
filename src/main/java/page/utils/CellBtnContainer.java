package main.java.page.utils;

import javax.swing.*;
import java.awt.*;

public class CellBtnContainer extends JPanel {

    public CellBtnContainer(JButton btnPlay, JButton btnFav, JButton btnPlaylist) {
        setLayout(new FlowLayout(FlowLayout.RIGHT));
        setBackground(null);
        setPreferredSize(new Dimension(240, 50));

        add(btnPlay);
        add(btnFav);
        add(btnPlaylist);
    }
}
