package main.java.view;

import main.java.State;
import main.java.player.Player;
import main.java.view.utils.CustomColor;

import javax.swing.*;
import java.awt.*;

public class MainPanel extends JPanel {
    private final State state = State.getInstance();
    private final JPanel cardPanel;
    JScrollPane scrollPane;

    public MainPanel() {
        this.cardPanel = getCardPanel();

        scrollPane = getScrollPane();
        scrollPane.getViewport().add(cardPanel);

        setLayout(new BorderLayout());
        setBackground(CustomColor.BG_MAIN);
        setBorder(null);

        add(scrollPane, BorderLayout.CENTER);
        add(new Player(), BorderLayout.SOUTH);
    }

    private JPanel getCardPanel() {
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new CardLayout());
        cardPanel.setBackground(null);
        return cardPanel;
    }

    private JScrollPane getScrollPane() {
        JScrollPane scrollPane = new JScrollPane(cardPanel);
        scrollPane.getViewport().setBackground(null);
        scrollPane.setBackground(null);
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        state.setScrollbar(scrollPane.getVerticalScrollBar());
        return scrollPane;
    }

    public void addPage(JPanel page, String pageName) {
        this.cardPanel.add(page, pageName);
    }

    public void updatePage(String page) {
        CardLayout cardLayout = (CardLayout) cardPanel.getLayout();
        cardLayout.show(cardPanel, page);
        refresh();
    }

    public void refresh() {
        scrollPane.getVerticalScrollBar().setValue(0);
    }
}
