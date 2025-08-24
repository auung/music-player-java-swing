package main.java.view.utils.btn;

import main.java.Utils;
import main.java.view.utils.CustomColor;
import main.java.view.utils.Padding;
import main.java.view.utils.font.*;

import javax.swing.*;
import java.awt.*;

public class NavBtn extends JButton {
    private final JPanel btnContainer;

    public NavBtn() {
        setBorder(Padding.NAV_BTN);
        setBackground(CustomColor.BG_SIDE);
        setHorizontalAlignment(SwingConstants.LEFT);
        setFocusable(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setContentAreaFilled(false);

        btnContainer = new JPanel();
        btnContainer.setLayout(new FlowLayout(FlowLayout.LEFT, 8, 4));
        btnContainer.setBackground(null);
        add(btnContainer);
    }

    public void setActive(Boolean isActive) {
        if (isActive) {
            setContentAreaFilled(true);
            setBackground(CustomColor.ACTIVE_NAV);
            setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            setEnabled(false);
        } else {
            setEnabled(true);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setContentAreaFilled(false);
            setBackground(null);
        }
    }

    public void addText(String text) {
        JLabel lblText = new JLabel(text);
        lblText.setForeground(Color.WHITE);
        lblText.setFont(CustomFont.MENU);
        btnContainer.add(lblText);
    }

    public void addIcon(String icon) {
        btnContainer.add(Utils.getLabelIcon(icon));
    }
}
