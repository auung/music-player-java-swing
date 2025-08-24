package main.java.view;

import main.java.Utils;
import main.java.view.utils.CustomColor;
import main.java.view.utils.font.CustomFont;
import main.java.view.utils.Padding;

import javax.swing.*;
import java.awt.*;

public class SidePanel extends JPanel {
    private final JLabel lblLogo;
    private final JLabel lblUserName;
    private int gridy = 0;

    public SidePanel() {
        setBorder(Padding.NAV_MENU);
        setBackground(CustomColor.BG_SIDE);
        setLayout(new GridBagLayout());

        // Logo
        lblLogo = new JLabel();
        lblLogo.setFont(CustomFont.LOGO);
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setBorder(Padding.NAV_LOGO);

        lblUserName = new JLabel();
        lblUserName.setForeground(Color.WHITE);
        lblUserName.setFont(CustomFont.USERNAME);
        lblUserName.setBorder(Padding.NAV_LOGO);

        add(lblLogo, getConstraint(gridy++));
    }

    public void setLogo(String logo) {
        lblLogo.setText(logo);
    }

    public void setName(String name) {
        lblUserName.setText(name);
    }

    public void addComponent(JComponent component) {
        add(component, getConstraint(gridy++));
    }

    public void addName() {
        add(lblUserName, getConstraint(gridy++));
    }

    public void addGlue() {
        add(Box.createGlue(), Utils.getGlueConstraint(gridy++));
    }

    public GridBagConstraints getConstraint(int gridy) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.gridx = 0;
        cons.gridy = gridy;
        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.anchor = GridBagConstraints.WEST;
        cons.weightx = 1;
        cons.weighty = 0;
        return cons;
    }
}
