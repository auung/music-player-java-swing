package main.java.player;

import main.java.model.Track;
import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;

public class TrackDetails extends JPanel {
    private final JLabel lblName;
    private final JLabel lblArtist;

    public TrackDetails() {
        GridBagConstraints cons = new GridBagConstraints();
        setLayout(new GridBagLayout());
        setBackground(null);
        setBorder(null);
        setPreferredSize(new Dimension(480, 32));

        JPanel pnlName = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel pnlArtist = new JPanel(new FlowLayout(FlowLayout.LEFT));

        lblName = getLblName();
        lblArtist = getLblArtist();

        cons.anchor = GridBagConstraints.WEST;
        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.gridx = 0;
        cons.gridy = 0;
        cons.gridheight = 1;
        add(lblName, cons);

        cons.gridy = 1;
        cons.gridheight = 1;
        add(lblArtist, cons);

        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.gridx = 1;
        cons.gridy = 1;
        cons.weightx = 1;
        cons.gridheight = 2;
        add(Box.createGlue(), cons);
    }

    public void init() {
        lblName.setText("");
        lblArtist.setText("No Current Track");
    }

    public void update(Track track) {
        lblName.setText(track.getName());
        lblArtist.setText(track.getArtist());
    }

    private JLabel getLblName() {
        JLabel trackName = new JLabel();
        trackName.setForeground(Color.WHITE);
        trackName.setFont(CustomFont.TRACK_NAME);
        return trackName;
    }

    private JLabel getLblArtist() {
        JLabel trackName = new JLabel();
        trackName.setForeground(Color.WHITE);
        trackName.setFont(CustomFont.TRACK_ARTIST);
        return trackName;
    }
}
