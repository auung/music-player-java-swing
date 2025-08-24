package main.java.page.utils;

import main.java.Utils;
import main.java.page.type.ImageType;
import main.java.view.utils.Padding;
import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Heading extends JPanel {
    private final JLabel lblTitle;
    private final JLabel lblSubtitle;

    public Heading(String title, String subtitle, File img) {
        setLayout(new GridBagLayout());
        setBackground(null);
        setBorder(null);
        setBorder(Padding.ALBUM_HEADING);

        lblTitle = getLabel(title);
        lblTitle.setFont(CustomFont.ALBUM_NAME);

        lblSubtitle = getLabel(subtitle);
        lblSubtitle.setFont(CustomFont.ALBUM_ARTIST);

        JPanel pnlImg = Utils.getPnlImg(img, 200, 200, ImageType.PNG);

        add(pnlImg, getConstraint(0, 0, 4, true));
        add(Box.createGlue(), getGlueConstraint(1, 1, 1));
        add(lblTitle, getConstraint(1, 2, 1, false));
        add(lblSubtitle, getConstraint(1, 3, 1, false));
    }

    public Heading(String title, String subtitle) {
        setLayout(new GridBagLayout());
        setBackground(null);
        setBorder(null);
        setBorder(Padding.ALBUM_HEADING);

        lblTitle = getLabel(title);
        lblTitle.setFont(CustomFont.ALBUM_NAME);

        lblSubtitle = getLabel(subtitle);
        lblSubtitle.setFont(CustomFont.ALBUM_ARTIST);

        File img = new File("D:\\Web Projects\\Java\\music-player-swing\\src\\main\\resources\\covers\\default.jpg");
        JPanel pnlImg = Utils.getPnlImg(img, 200, 200, ImageType.PNG);

        add(pnlImg, getConstraint(0, 0, 4, true));
        add(Box.createGlue(), getGlueConstraint(1, 1, 1));
        add(lblTitle, getConstraint(1, 2, 1, false));
        add(lblSubtitle, getConstraint(1, 3, 1, false));
    }

    private JLabel getLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setBackground(null);
        lbl.setForeground(Color.WHITE);
        lbl.setBorder(null);

        return lbl;
    }

    public void addBtnBack(JButton btn) {
        add(btn, getConstraint(1, 0, 1, false));
    }

    public void addBtnPlay(JButton btn) {
        add(btn, getConstraint(2, 2, 1, new Insets(0, 24, 0, 0)));
    }

    public void addBtnShuffle(JButton btn) {
        add(btn, getConstraint(3, 2, 1, new Insets(0, 16, 0, 0)));
    }

    public void addBtnEdit(JButton btn) {
        add(btn, getConstraint(4, 2, 1, new Insets(0, 24, 0, 0)));
    }

    public void addBtnDelete(JButton btn) {
        add(btn, getConstraint(5, 2, 1, new Insets(0, 24, 0, 0)));
    }

    public void setTitle(String title) {
        lblTitle.setText(title);
    }

    public void setSubtitle(String subtitle) {
        lblSubtitle.setText(subtitle);
    }

    private GridBagConstraints getConstraint(int gridx, int gridy, int gridHeight, boolean isImg) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.gridx = gridx;
        cons.gridy = gridy;
        cons.gridheight = gridHeight;
        cons.anchor = GridBagConstraints.WEST;
        if (!isImg) {
            cons.insets = new Insets(0, 32, 0, 0);
        }

        return cons;
    }

    private GridBagConstraints getConstraint(int gridx, int gridy, int gridHeight, Insets insets) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.gridx = gridx;
        cons.gridy = gridy;
        cons.gridheight = gridHeight;
        cons.anchor = GridBagConstraints.WEST;
        cons.insets = insets;

        return cons;
    }

    private GridBagConstraints getGlueConstraint(int gridx, int gridy, int gridHeight) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.gridx = gridx;
        cons.gridy = gridy;
        cons.gridwidth = 100;
        cons.gridheight = gridHeight;
        cons.fill = GridBagConstraints.BOTH;
        cons.weightx = 1;
        cons.weighty = 1;

        return cons;
    }
}
