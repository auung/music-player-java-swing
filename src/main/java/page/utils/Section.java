package main.java.page.utils;

import main.java.view.utils.Padding;
import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;

public class Section extends JPanel {
    public Section(String heading) {
        setLayout(new GridBagLayout());
        setBackground(null);
        setBorder(Padding.MAIN_SECTION);

        add(getHeading(heading), getConstraint(0));
    }

    private JLabel getHeading(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setBorder(Padding.MAIN_SECTION_HEADING);
        lbl.setBackground(null);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(CustomFont.H2);
        return lbl;
    }

    public void addContent(Card[] cards) {
        if (cards.length > 4) {
            JScrollPane scrollPane = getScrollPane();
            scrollPane.getViewport().add(getCardList(cards), BorderLayout.CENTER);
            add(scrollPane, getConstraint(1));
        } else {
            add(getCardList(cards), getConstraint(1));
        }
    }

    public void addContent(JPanel pnl) {
        add(pnl, getConstraint(1));
    }

    public JScrollPane getScrollPane() {
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBackground(null);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(null);
        scrollPane.getViewport().setBorder(null);
        scrollPane.getViewport().setPreferredSize(new Dimension(600, 320));
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        scrollPane.getHorizontalScrollBar().setUnitIncrement(16);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        return scrollPane;
    }

    private JPanel getCardList(Card[] cards) {
        JPanel pnl = new JPanel();
        pnl.setBackground(null);
        pnl.setLayout(new GridBagLayout());
        GridBagConstraints cons = new GridBagConstraints();

        for (int i = 0; i < cards.length; i++) {
            cons.gridx = i;
            cons.insets = new Insets(0, 32, 0, 0);
            Card card = cards[i];
            if (i == 0) {
                cons.insets = new Insets(0, 0, 0, 0);
            }
            pnl.add(card, cons);
        }

        cons.gridx = 100;
        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.weightx = 1;
        pnl.add(Box.createGlue(), cons);

        return pnl;
    }

    private GridBagConstraints getConstraint(int gridy) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.weightx = 1;
        cons.gridx = 0;
        cons.gridy = gridy;

        return cons;
    }
}
