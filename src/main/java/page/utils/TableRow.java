package main.java.page.utils;

import main.java.Utils;
import main.java.model.Track;
import main.java.player.ContBtn;
import main.java.view.utils.CustomColor;
import main.java.view.utils.Padding;
import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class TableRow extends JPanel {
    private final JButton btnPlay;
    private final JButton btnFav;
    private final JButton btnPlaylist;
    private final Track track;

    public TableRow(String number, Track track, boolean isPlaylist) {
        this.track = track;
        btnPlay = getLabelBtn("play_arrow");
        btnFav = getLabelBtn("favorite_border");
        btnPlaylist = getLabelBtn(isPlaylist ? "playlist_remove" : "playlist_add");
        CellBtnContainer cellBtnContainer = new CellBtnContainer(btnPlay, btnFav, btnPlaylist);

        setLayout(new GridBagLayout());
        setBackground(null);

        JPanel pnlNumber = getCell(number, 70, "left");
        add(pnlNumber, getCellConstraint(0.07, 0));

        JPanel pnlName = getCell(track.getName(), 320, "left");
        add(pnlName, getCellConstraint(0.32, 1));

        JPanel pnlArtist = getCell(track.getArtist(), 240, "left");
        add(pnlArtist, getCellConstraint(0.24, 2));

        JPanel pnlDuration = getCell(Utils.formatTime(track.getLength()), 200, "right");
        add(pnlDuration, getCellConstraint(0.2, 3));

        add(cellBtnContainer, getCellConstraint(0.2, 4));

    }

    public JPanel getCell(String text, int width, String direction) {
        JLabel lbl = getLabelBody(text);
        JPanel pnl = new JPanel(new FlowLayout(direction.equals("left")
                ? FlowLayout.LEFT : direction.equals("right")
                ? FlowLayout.RIGHT : FlowLayout.CENTER));
        pnl.setBackground(null);
        pnl.setBorder(null);
        pnl.add(lbl);
        pnl.setPreferredSize(new Dimension(width, 50));
        return pnl;
    }

    private JLabel getLabelBody(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setBackground(null);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(CustomFont.TABLE_BODY);
        lbl.setBorder(null);
        return lbl;
    }

    private JButton getLabelBtn(String text) {
        JButton btn = new ContBtn(text, 24);
        if (text.equals("favorite") || text.equals("favorite_border")) {
            btn = new ContBtn(text, 20);
        }
        btn.setBorder(Padding.TABLE_BTN);
        return btn;
    }

    public void setActive(boolean isActive) {
        setBackground(isActive ? CustomColor.CURRENT_TRACK_HIGHLIGHT : null);
    }

    public void addActionPlay(ActionListener actionListener) {
        btnPlay.addActionListener(actionListener);
    }

    public void addActionFav(ActionListener actionListener) {
        btnFav.addActionListener(actionListener);
    }

    public void addActionPlaylist(ActionListener actionListener) {
        btnPlaylist.addActionListener(actionListener);
    }

    public void toggleBtnPlay(boolean isPlaying) {
        btnPlay.setText(isPlaying ? "pause" : "play_arrow");
    }

    public void toggleBtnFav(boolean isFaved) {
        btnFav.setText(isFaved ? "favorite" : "favorite_border");
    }

    public Track getTrack() {
        return track;
    }

    private GridBagConstraints getCellConstraint(double weightx, int gridx) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.weighty = 0;
        cons.weightx = weightx;
        cons.gridy = 0;
        cons.gridx = gridx;
        return cons;
    }
}
