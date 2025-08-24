package main.java.view.utils.font;

import java.awt.*;
import java.io.InputStream;

public class IconFontLoader {
    public static Font getIconFont() {
        try {
            InputStream is = IconFontLoader.class.getResourceAsStream("/main/resources/icons/MaterialIconsRound-Regular.otf");
            assert is != null;
            Font font = Font.createFont(Font.TRUETYPE_FONT, is);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(font);
            return font.deriveFont(Font.PLAIN, 24);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}
