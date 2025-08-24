package main.java.view.utils;

import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;
import java.awt.font.TextAttribute;
import java.util.HashMap;
import java.util.Map;

public class FormPanel extends JPanel {
    public FormPanel() {
        setBackground(CustomColor.BG_MAIN);
        setBorder(null);
        setLayout(new GridBagLayout());
    }

    public JPanel getFormHeading(String lblText) {
        JPanel pnl = new JPanel(new BorderLayout());
        pnl.setBackground(null);
        pnl.setBorder(null);

        JLabel lbl = new JLabel(lblText);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(CustomFont.H1);

        pnl.add(lbl, BorderLayout.CENTER);

        return pnl;
    }

    public JPanel getFormSection(String lblText, JTextField txtInput) {
        JPanel pnl = new JPanel(new GridBagLayout());
        pnl.setBackground(null);
        pnl.setBorder(null);

        GridBagConstraints cons = new GridBagConstraints();

        JLabel lbl = new JLabel(lblText, SwingConstants.LEFT);
        lbl.setBorder(null);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(CustomFont.FORM_LABEL);
        lbl.setPreferredSize(new Dimension(200, 40));

        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.gridx = 0;
        cons.gridy = 0;
        pnl.add(lbl, cons);

        cons.gridx = 1;
        pnl.add(txtInput, cons);

        return pnl;
    }

    public JButton getBtnSubmit(String text) {
        JButton btn = new JButton(text);
        btn.setBorder(Padding.INPUT_SUBMIT);
        btn.setForeground(Color.WHITE);
        btn.setBackground(CustomColor.BG_PLAYER);
        btn.setFont(CustomFont.FORM_SUBMIT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return btn;
    }

    public JButton getBtnLink(String text) {
        JButton btn = new JButton(text);
        btn.setForeground(Color.WHITE);
        btn.setBackground(null);
        btn.setBorder(null);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        Font font = CustomFont.FORM_LINK;
        Map<TextAttribute, Object> attributes = new HashMap<>(font.getAttributes());
        attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
        btn.setFont(font.deriveFont(attributes));

        return btn;
    }

    public JPanel getFormLink(String text, JButton btnLink) {
        JPanel pnl = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pnl.setBackground(null);
        pnl.setBorder(null);

        JLabel lbl = new JLabel(text);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(CustomFont.FORM_LINK);

        pnl.add(lbl);
        pnl.add(btnLink);

        return pnl;
    }

    public JLabel getLblError() {
        JLabel lbl = new JLabel();
         lbl.setFont(CustomFont.FORM_ERROR);
         lbl.setForeground(CustomColor.ERROR);
        return lbl;
    }

    public GridBagConstraints getConstraint(int gridy, int fill) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.gridx = 0;
        cons.gridy = gridy;
        cons.insets = new Insets(8, 8, 8, 8);
        cons.fill = fill;

        return cons;
    }

    public GridBagConstraints getConstraint(int gridy, int fill, Insets insets) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.gridx = 0;
        cons.gridy = gridy;
        cons.insets = insets;
        cons.fill = fill;

        return cons;
    }
}
