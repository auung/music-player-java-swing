package main.java.page.utils;

import main.java.Utils;
import main.java.command.Command;
import main.java.page.type.ImageType;
import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Card extends JButton {
    private final int id;
    private final String title;
    private final String subtitle;
    private File img;

    public Card(int id, String title, String subtitle, File img, Command command) {
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
        this.img = img;

        initView();
        addImg();
        addTitle();
        addSubtitle();
        addActionListener(event -> command.execute(id));
    }

    public Card(int id, String title, String subtitle, Command command) {
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;

        initView();
        addEmptyPnl();
        addTitle();
        addSubtitle();
        addActionListener(event -> command.execute(id));
    }

    private void initView() {
        setLayout(new GridBagLayout());
        setBackground(null);
        setBorder(null);
        setFocusable(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setContentAreaFilled(false);
    }

    public int getId() {
        return id;
    }

    public void addEmptyPnl() {
        JPanel pnl = new JPanel();
        pnl.setPreferredSize(new Dimension(240, 240));
        pnl.setBackground(Color.CYAN);
        pnl.setBorder(null);
        add(pnl, getConstraints(0, new Insets(0, 0, 12, 0)));
    }

    public void addImg() {
        add(Utils.getPnlImg(img, 240, 240, ImageType.JPEG), getConstraints(0,
                new Insets(0, 0, 12, 0)));
    }

    public void addTitle() {
        add(getTitle(title), getConstraints(1, new Insets(0, 0, 4, 0)));
    }

    public void addSubtitle() {
        add(getSubtitle(subtitle), getConstraints(2));
    }

    private JLabel getTitle(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setBackground(null);
        lbl.setFont(CustomFont.CARD_TITLE);
        lbl.setBorder(null);
        lbl.setForeground(Color.WHITE);

        return lbl;
    }

    private JLabel getSubtitle(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setBackground(null);
        lbl.setFont(CustomFont.CARD_SUBTITLE);
        lbl.setBorder(null);
        lbl.setForeground(Color.WHITE);

        return lbl;
    }

    private GridBagConstraints getConstraints(int gridy, Insets insets) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.weightx = 1.0;
        cons.weighty = 1.0;
        cons.gridx = 0;
        cons.gridy = gridy;
        cons.insets = insets;

        return cons;
    }

    private GridBagConstraints getConstraints(int gridy) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.weightx = 1.0;
        cons.weighty = 1.0;
        cons.gridx = 0;
        cons.gridy = gridy;

        return cons;
    }
}
