package main.java.page.view;

import main.java.view.utils.Padding;

import javax.swing.*;
import java.awt.*;

public class Page extends JPanel {
    public Page() {
        setLayout(new CardLayout());
        setBackground(null);
        setBorder(Padding.MAIN_VIEWPORT);
    }
}
