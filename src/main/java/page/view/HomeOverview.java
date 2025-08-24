package main.java.page.view;


import main.java.Utils;
import main.java.page.utils.Section;
import main.java.view.utils.CustomColor;
import main.java.view.utils.Padding;
import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;

public class HomeOverview extends Overview {
    private int gridy = 0;

    public HomeOverview() {
        super();
        setBorder(Padding.MAIN_VIEWPORT);
    }

    public void addHeading(String text) {
        add(getHeading(text), getConstraint(gridy++, new Insets(0, 0, 24, 0)));
    }

    public void addHero(JPanel pnl) {
        add(pnl, getConstraint(gridy++));
    }

    public void addSection(Section section) {
        add(section, getConstraint(gridy++));
    }

    public JPanel getEmptyPanel() {
        JPanel pnl = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 48));
        pnl.setBackground(null);
        pnl.setBorder(null);

        JLabel lbl = new JLabel("You have no playlists yet. Create a new playlist to get started!");
        lbl.setForeground(CustomColor.EMPTY);
        lbl.setFont(CustomFont.PLAYLIST_EMPTY);

        pnl.add(lbl);
        return pnl;
    }

    public void addGlue() {
        add(Box.createGlue(), Utils.getGlueConstraint(gridy++));
    }
}
