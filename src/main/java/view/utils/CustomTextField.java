package main.java.view.utils;

import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;

public class CustomTextField extends JTextField {
    public CustomTextField(int width, int height) {
        setPreferredSize(new Dimension(width, height));
        setBackground(CustomColor.BG_INPUT);
        setForeground(Color.WHITE);
        setFont(CustomFont.FORM_INPUT);
        setBorder(Padding.INPUT_FIELD);
        setCaretColor(Color.WHITE);
    }
}
