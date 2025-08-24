package test;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Objects;

public class PathTest {
    public static void main(String[] args) throws IOException, URISyntaxException {
        BufferedImage img = ImageIO.read(new File(PathTest.class.getResource("/covers/default.jpg").toURI()));
    }
}
