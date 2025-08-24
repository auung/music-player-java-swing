package main.java.player;

import main.java.Utils;
import main.java.page.observer.ProgressObserver;
import main.java.page.observer.Subscriber;
import main.java.page.PlayerState;
import main.java.view.utils.Padding;
import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;

public class ProgressControls extends JPanel implements Subscriber {
    private final JLabel lblCurrent = getTimeLabel();
    private final JLabel lblMax = getTimeLabel();
    private final ProgressSlider progressSlider = new ProgressSlider();
    private final PlayerState playerState;

    public ProgressControls() {
        playerState = PlayerState.getInstance();
        BorderLayout borderLayout = new BorderLayout();
        borderLayout.setHgap(6);
        setLayout(borderLayout);
        setBackground(null);
        setForeground(Color.WHITE);
        setBorder(Padding.PLAYER_PROGRESS_GROUP);

        progressSlider.setMajorTickSpacing(1);

        ProgressObserver progressObserver = ProgressObserver.getInstance();
        progressObserver.addSubscriber(this);

        add(lblCurrent, BorderLayout.WEST);
        add(lblMax, BorderLayout.EAST);


    }

    public void init() {
        lblCurrent.setText("--:--");
        lblMax.setText("--:--");
        progressSlider.setMaximum(180);
        progressSlider.addChangeListener((event) -> {
            if (progressSlider.getValueIsAdjusting()) {
                playerState.setCurrentDuration(progressSlider.getValue());
            }
        });

        add(progressSlider, BorderLayout.CENTER);
    }

    private JLabel getTimeLabel() {
        JLabel timeLabel = new JLabel();
        timeLabel.setFont(CustomFont.TIME);
        timeLabel.setForeground(Color.WHITE);
        return timeLabel;
    }

    public boolean getValueIsAdjusting() {
        return progressSlider.getValueIsAdjusting();
    }

    public double getSliderValue() {
        return progressSlider.getValue();
    }

    public ProgressSlider getProgressSlider() {
        return progressSlider;
    }

    @Override
    public void update(PlayerState playerState) {

    }

    @Override
    public void updateProgress(PlayerState playerState) {
        if (playerState.getCurrentTrack() != null) {
            progressSlider.setValue(playerState.getCurrentDuration());
            progressSlider.setMaximum(playerState.getMaxDuration());
            lblMax.setText(Utils.formatTime(playerState.getMaxDuration()));
            lblCurrent.setText(Utils.formatTime(playerState.getCurrentDuration()));
        }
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
