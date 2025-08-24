package main.java.player;

import javax.swing.*;
import java.awt.*;

public class PlayPauseBtn extends ContBtn {
    public PlayPauseBtn(String text) {
        super(text);
        setForeground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        setFont(getFont().deriveFont(Font.PLAIN, 40));
    }
}
