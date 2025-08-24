package main.java;

import javazoom.jl.decoder.Bitstream;
import javazoom.jl.decoder.Header;
import main.java.page.type.ImageType;
import main.java.page.utils.ImagePanel;
import main.java.view.utils.font.CodepointsLoader;
import main.java.view.utils.font.CustomIconFont;
import net.coobird.thumbnailator.makers.FixedSizeThumbnailMaker;
import net.coobird.thumbnailator.resizers.DefaultResizerFactory;
import net.coobird.thumbnailator.resizers.Resizer;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Random;

public class Utils {
    public static int getTrackLength(File data) {
        try (FileInputStream fileInputStream = new FileInputStream(data)) {
            Bitstream bitstream = new Bitstream(fileInputStream);
            Header header = bitstream.readFrame();

            if (header == null) {
                throw new IOException("Unable to read MP3 header");
            }

            long duration = 0;
            while (header != null) {
                duration += (long) header.ms_per_frame();
                bitstream.closeFrame();
                header = bitstream.readFrame();
            }

            return (int) (duration / 1000);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String getTempDir(String dir) {
        String appDataDir;
        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("win")) {
            appDataDir = System.getenv("LOCALAPPDATA");
        } else if (os.contains("mac")) {
            appDataDir = System.getProperty("user.home") + "/Library/Application Support";
        } else if (os.contains("nix") || os.contains("nux") || os.contains("aix")) {
            appDataDir = System.getProperty("user.home") + "/.config";
        } else {
            appDataDir = System.getProperty("user.home");
        }
        File songDirectory = new File(appDataDir, "/MyMusic" + dir);

        if (!songDirectory.exists()) {
            boolean created = songDirectory.mkdirs();
            if (!created) {
                throw new RuntimeException("Could not create song directory: " + songDirectory.getAbsolutePath());
            }
        }
        return songDirectory.getPath();
    }

    public static File writeToTempDir(String outputPath, byte[] data) {
        try (FileOutputStream outputStream = new FileOutputStream(outputPath)) {
            outputStream.write(data);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return new File(outputPath);
    }

    public static GridBagConstraints getGlueConstraint(int gridy) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.fill = GridBagConstraints.BOTH;
        cons.weightx = 1;
        cons.weighty = 100;
        cons.gridy = gridy;
        return cons;
    }

    public static BufferedImage getScaledImage(BufferedImage imageToScale, int dWidth, int dHeight, ImageType compression) {
        BufferedImage scaledImage = null;
        if (imageToScale != null) {
            Resizer resizer = DefaultResizerFactory.getInstance()
                    .getResizer(new Dimension(imageToScale.getWidth(), imageToScale.getHeight()), new Dimension(dWidth, dHeight));

            scaledImage = new FixedSizeThumbnailMaker(dWidth, dHeight, false, true)
                    .resizer(resizer)
                    .make(imageToScale);

            if (!compression.hasTransparency) {
                BufferedImage convertedImg = new BufferedImage(scaledImage.getWidth(), scaledImage.getHeight(), BufferedImage.TYPE_INT_RGB);
                convertedImg.getGraphics().drawImage(scaledImage, 0, 0, null, null);
                scaledImage = convertedImg;
            }
        }
        return scaledImage;
    }

    public static String formatTime(int totalSeconds) {
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;

        if (hours == 0) {
            return String.format("%02d:%02d", minutes, seconds);
        } else {
            return String.format("%02d:%02d:%02d", hours, minutes, seconds);
        }
    }

    public static JLabel getLabelIcon(String icon, int fontSize) {
        JLabel lblIcon = new JLabel(CodepointsLoader.getCodepoint(icon));
        lblIcon.setBorder(null);
        lblIcon.setForeground(Color.WHITE);
        lblIcon.setBackground(null);
        lblIcon.setFont(CustomIconFont.materialIconFont);
        lblIcon.setFont(lblIcon.getFont().deriveFont(Font.PLAIN, fontSize));
        return lblIcon;
    }

    public static JLabel getLabelIcon(String icon) {
        JLabel lblIcon = new JLabel(CodepointsLoader.getCodepoint(icon));
        lblIcon.setBorder(null);
        lblIcon.setForeground(Color.WHITE);
        lblIcon.setFont(CustomIconFont.materialIconFont);
        return lblIcon;
    }

    public static void shuffleArray(int[] array)
    {
        int index, temp;
        Random random = new Random();
        for (int i = array.length - 1; i > 0; i--)
        {
            index = random.nextInt(i + 1);
            temp = array[index];
            array[index] = array[i];
            array[i] = temp;
        }
    }

    public static JPanel getPnlImg(File file, int width, int height, ImageType imageType) {
        try {
            BufferedImage img = ImageIO.read(file);
            return new ImagePanel(getScaledImage(img, width, height, imageType));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
