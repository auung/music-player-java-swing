package main.java.page.utils;

import main.java.view.utils.CustomColor;
import main.java.view.utils.Padding;
import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;

public class Hero extends JPanel {

    public Hero() {
        setBackground(CustomColor.BG_SIDE);
        setBorder(Padding.BG_HERO);

        add(getHeaind(), BorderLayout.CENTER);
    }

    private JLabel getHeaind() {
        JLabel lbl = new JLabel("Discover New Music with Groovy");
        lbl.setForeground(Color.WHITE);
        lbl.setFont(CustomFont.HERO_HEADING);

        return lbl;
    }
}
