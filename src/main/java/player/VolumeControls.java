package main.java.player;

import main.java.page.PlayerState;
import main.java.page.observer.PlayerStateObserver;
import main.java.page.observer.Subscriber;

import javax.swing.*;
import java.awt.*;

public class VolumeControls extends JPanel implements Subscriber {
    private final PlayerState playerState = PlayerState.getInstance();
    private final JButton btnMute;
    private final JSlider sldVolume;

    public VolumeControls() {
        setBackground(null);
        setBorder(null);
        setLayout(new GridBagLayout());
        setPreferredSize(new Dimension(480, 32));

        PlayerStateObserver playerStateObserver = PlayerStateObserver.getInstance();
        playerStateObserver.addSubscriber(this);

        btnMute = new ContBtn(playerState.getVolume() < 50 ? "volume_down" : "volume_up");
        btnMute.addActionListener(e -> playerState.toggleVolume());

        sldVolume = new VolumeSlider(playerState.getVolume());
        sldVolume.addChangeListener(e -> {
            if (sldVolume.getValueIsAdjusting()) {
                playerState.setVolume(sldVolume.getValue());
            }
        });

        JPanel pnl = new JPanel(new BorderLayout());
        pnl.setBorder(null);
        pnl.setBackground(null);

        pnl.add(btnMute, BorderLayout.WEST);
        pnl.add(sldVolume, BorderLayout.CENTER);

        add(Box.createGlue(), getConstraint(0, 100));
        add(pnl, getConstraint(1, 0));
    }

    private GridBagConstraints getConstraint(int gridx, double weightx) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.gridx = gridx;
        cons.gridy = 0;
        cons.gridwidth = 1;
        cons.insets = new Insets(0, 0, 0, 0);
        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.anchor = GridBagConstraints.EAST;
        cons.weightx = weightx;
        return cons;
    }

    @Override
    public void update(PlayerState playerState) {
        btnMute.setText(playerState.isMuted() || playerState.getVolume() == 0 ? "volume_off" :
                playerState.getVolume() < 50 ? "volume_down" : "volume_up");
        sldVolume.setValue(playerState.getVolume());
    }

    @Override
    public void updateProgress(PlayerState playerState) {

    }

    @Override
    public void updateTrack(PlayerState playerState) {

    }

    @Override
    public void updatePlaybackMode(PlayerState playerState) {

    }

    @Override
    public void refresh(PlayerState playerState) {

    }
}
