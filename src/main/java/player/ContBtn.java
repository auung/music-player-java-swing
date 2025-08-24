package main.java.player;

import main.java.view.utils.Padding;
import main.java.view.utils.font.CodepointsLoader;
import main.java.view.utils.font.CustomIconFont;

import javax.swing.*;
import java.awt.*;

public class ContBtn extends JButton {
    public ContBtn(String iconName) {
        setFont(CustomIconFont.materialIconFont);
        setText(iconName);
        setForeground(Color.WHITE);
        setBackground(null);
        setBorder(null);
        setBorder(Padding.PLAYER_CONT_BTN);
        setFocusable(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setContentAreaFilled(false);
    }

    public ContBtn(String iconName, int fontSize) {
        assert CustomIconFont.materialIconFont != null;
        setFont(CustomIconFont.materialIconFont.deriveFont(Font.PLAIN, fontSize));
        setText(iconName);
        setForeground(Color.WHITE);
        setBackground(null);
        setBorder(null);
        setBorder(Padding.PLAYER_CONT_BTN);
        setFocusable(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setContentAreaFilled(false);
    }

    @Override
    public void setText(String text) {
        super.setText(CodepointsLoader.getCodepoint(text));
    }
}
