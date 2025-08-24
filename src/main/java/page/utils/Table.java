package main.java.page.utils;

import main.java.Config;
import main.java.State;
import main.java.db.Database;
import main.java.db.TracksDAO;
import main.java.model.Track;
import main.java.page.PlayerState;
import main.java.page.observer.PlayerStateObserver;
import main.java.page.observer.RefreshObserver;
import main.java.page.observer.Subscriber;
import main.java.page.observer.TrackObserver;
import main.java.view.utils.Padding;
import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Table extends JPanel implements Subscriber {
    private int gridy = 0;
    private final State state = State.getInstance();
    private final List<TableRow> rows = new ArrayList<>();
    private final PlayerState playerState = PlayerState.getInstance();
    private final Database database = Database.getInstance(Config.DB_NAME, Config.DB_USERNAME, Config.DB_PASSWORD);
    private final TracksDAO tracksDAO = TracksDAO.getInstance(database);
    private int[] favorites;

    public Table() {
        setLayout(new GridBagLayout());
        setBackground(null);

        TrackObserver.getInstance().addSubscriber(this);
        PlayerStateObserver.getInstance().addSubscriber(this);
        RefreshObserver.getInstance().addSubscriber(this);

        favorites = queryFavs();
    }

    public void addHeader() {
        JPanel pnl = new JPanel(new GridBagLayout());
        pnl.setBorder(Padding.TABLE_ROW);
        pnl.setBackground(null);

        JPanel pnlNumber = getCellHead("#", 70);
        pnl.add(pnlNumber, getCellConstraint(0.07, 0));

        JPanel pnlName = getCellHead("Name", 320);
        pnl.add(pnlName, getCellConstraint(0.32, 1));

        JPanel pnlArtist = getCellHead("Artist", 240);
        pnl.add(pnlArtist, getCellConstraint(0.24, 2));

        JPanel pnlDuration = getCellHeadRight("Duration", 200);
        pnl.add(pnlDuration, getCellConstraint(0.2, 3));

        JPanel pnlBox = getCellHeadRight("", 240);
        pnl.add(pnlBox, getCellConstraint(0.2, 4));

        add(pnl, getRowConstraint(gridy++));
    }

    public void addRow(TableRow tableRow) {
        rows.add(tableRow);
        add(tableRow, getRowConstraint(gridy++));
    }

    public void updateTable() {
        favorites = queryFavs();
        for (TableRow row : rows) {
            row.toggleBtnPlay(playerState.getCurrentTrack() != null
                    && row.getTrack().getId() == playerState.getCurrentTrack().getId()
                    && playerState.isPlaying());
            row.toggleBtnFav(Arrays.stream(favorites).anyMatch(i -> i == row.getTrack().getId()));
        }
    }

    public JPanel getCellHead(String text, int width) {
        JLabel lbl = getLabelHead(text);
        JPanel pnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnl.setBackground(null);
        pnl.setBorder(null);
        pnl.add(lbl);
        pnl.setPreferredSize(new Dimension(width, 50));
        return pnl;
    }

    public JPanel getCellHeadRight(String text, int width) {
        JLabel lbl = getLabelHead(text);
        JPanel pnl = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnl.setBackground(null);
        pnl.setBorder(null);
        pnl.add(lbl);
        pnl.setPreferredSize(new Dimension(width, 50));
        return pnl;
    }

    private JLabel getLabelHead(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setBackground(null);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(CustomFont.TABLE_HEAD);
        lbl.setBorder(null);
        return lbl;
    }

    private GridBagConstraints getRowConstraint(int gridy) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.weighty = 0;
        cons.weightx = 1;
        cons.gridy = gridy;
        cons.gridx = 0;
        return cons;
    }

    private GridBagConstraints getCellConstraint(double weightx, int gridx) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.weighty = 0;
        cons.weightx = weightx;
        cons.gridy = 0;
        cons.gridx = gridx;
        return cons;
    }

    public void updatePlayBtn(int trackId) {
        for (TableRow row : rows) {
            row.toggleBtnPlay(row.getTrack().getId() == trackId && playerState.isPlaying());
        }
    }

    private int[] queryFavs() {
        Track[] favs = tracksDAO.getByFavorites(state.getCurrentUser().getId());
        return Arrays.stream(favs).mapToInt(Track::getId).toArray();
    }

    @Override
    public void update(PlayerState playerState) {
        updateTrack(playerState);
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
