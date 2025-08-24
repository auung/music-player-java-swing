package main.java.page.view;

import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;

public class Overview extends JPanel {
    public Overview() {
        setLayout(new GridBagLayout());
        setBackground(null);
        setBorder(null);
    }

    public JLabel getHeading(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setBackground(null);
        lbl.setForeground(Color.WHITE);
        lbl.setBorder(null);
        lbl.setFont(CustomFont.H1);

        return lbl;
    }

    public JPanel getHeading(String text, JButton btn) {
        GridBagConstraints cons = new GridBagConstraints();
        JPanel pnl = new JPanel(new GridBagLayout());
        pnl.setBackground(null);
        pnl.setBorder(null);

        JLabel lbl = new JLabel(text);
        lbl.setForeground(Color.WHITE);
        lbl.setBorder(null);
        lbl.setFont(CustomFont.H1);

        cons.gridx = 0;
        cons.anchor = GridBagConstraints.WEST;
        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.weightx = 1;
        pnl.add(lbl, cons);

        cons.gridx = 1;
        cons.anchor = GridBagConstraints.EAST;
        cons.weightx = 0;
        pnl.add(btn, cons);

        return pnl;
    }

    public GridBagConstraints getConstraint(int gridy) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.anchor = GridBagConstraints.NORTH;
        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.weightx = 1;
        cons.gridx = 0;
        cons.gridy = gridy;

        return cons;
    }

    public GridBagConstraints getConstraint(int gridy, Insets insets) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.anchor = GridBagConstraints.NORTH;
        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.weightx = 1;
        cons.gridx = 0;
        cons.gridy = gridy;
        cons.insets = insets;

        return cons;
    }
}
