package main.java.page.view.playlists;

import main.java.Utils;
import main.java.page.utils.Section;
import main.java.page.view.Overview;
import main.java.view.utils.CustomColor;
import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class PlaylistsOverview extends Overview {
    private int gridy = 0;
    private final JButton btnCreate;

    public PlaylistsOverview() {
        super();
        btnCreate = getBtnCreate();
    }

    public void addHeading(String text) {
        add(getHeading(text, btnCreate), getConstraint(gridy++));
    }

    public void addSection(Section section) {
        add(section, getConstraint(gridy++));
    }

    public void addGlue() {
        add(Box.createGlue(), Utils.getGlueConstraint(gridy++));
    }

    public void addCreateAction(ActionListener actionListener) {
        btnCreate.addActionListener(actionListener);
    }

    public JButton getCreateBtn() {
        return btnCreate;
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

    private JButton getBtnCreate() {
        JPanel pnl = new JPanel(new FlowLayout());
        pnl.setBorder(null);
        pnl.setBackground(null);
        JLabel lblIcon = Utils.getLabelIcon("add", 32);
        JLabel lblText = new JLabel("New Playlist");
        lblText.setForeground(Color.WHITE);
        lblText.setFont(CustomFont.PLAYLIST_CREATE);
        pnl.add(lblIcon);
        pnl.add(lblText);
        JButton btn = new JButton();
        btn.setBackground(null);
        btn.setBorder(null);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.add(pnl);

        return btn;
    }
}
