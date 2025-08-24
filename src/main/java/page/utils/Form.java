package main.java.page.utils;

import main.java.view.utils.CustomColor;
import main.java.view.utils.Padding;
import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class Form extends JDialog  {
    private final PlaceholderTextField txtName;
    private final JButton btnSubmit;
    private final JButton btnCancel;

    public Form(JFrame frame, Component parentComponent, String placeholder) {
        super(frame, true);
        setUndecorated(true);
        Point buttonLocation = parentComponent.getLocationOnScreen();
        setLocation(buttonLocation.x - 230 + parentComponent.getWidth(),
                buttonLocation.y + parentComponent.getHeight() + 8);

        JPanel pnl = new JPanel(new GridBagLayout());
        pnl.setBackground(CustomColor.FORM_BG);
        pnl.setBorder(Padding.PLAYLIST_FORM);

        txtName = getTextField(placeholder);
        pnl.add(txtName, getConstraint(0, 0, 2, new Insets(0, 0, 16, 0)));

        btnCancel = getCancelBtn("Cancel");
        pnl.add(btnCancel, getConstraint(0, 1, 1, new Insets(0, 0, 0, 4)));

        btnSubmit = getSubmitBtn("Create");
        pnl.add(btnSubmit, getConstraint(1, 1, 1, new Insets(0, 4, 0, 0)));

        add(pnl);
    }

    private PlaceholderTextField getTextField(String placeholder) {
        PlaceholderTextField txt = new PlaceholderTextField(CustomColor.PLAYLIST_INPUT_PLACEHOLDER, 14);
        txt.setBackground(CustomColor.PLAYLIST_INPUT_BG);
        txt.setForeground(CustomColor.BG_MAIN);
        txt.setFont(CustomFont.PLAYLIST_INPUT);
        txt.setBorder(Padding.PLAYLIST_INPUT_FIELD);
        txt.setPlaceholder(placeholder);
        return txt;
    }

    private JButton getSubmitBtn(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(CustomColor.FORM_BTN);
        btn.setFont(CustomFont.PLAYLIST_SUBMIT);
        btn.setForeground(Color.WHITE);
        btn.setBorder(Padding.INPUT_SUBMIT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
        return btn;
    }

    private JButton getCancelBtn(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(null);
        btn.setFont(CustomFont.PLAYLIST_SUBMIT);
        btn.setForeground(Color.WHITE);
        btn.setBorder(Padding.INPUT_SUBMIT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
        return btn;
    }

    public void addSubmitAction(ActionListener actionListener) {
        btnSubmit.addActionListener(actionListener);
    }

    public void addCancelAction(ActionListener actionListener) {
        btnCancel.addActionListener(actionListener);
    }

    public String getPlaylistName() {
        return txtName.getText();
    }

    private GridBagConstraints getConstraint(int gridx, int gridy, int gridwidth, Insets insets) {
        GridBagConstraints cons = new GridBagConstraints();
        cons.gridx = gridx;
        cons.gridy = gridy;
        cons.gridwidth = gridwidth;
        cons.insets = insets;
        cons.fill = GridBagConstraints.HORIZONTAL;
        cons.weightx = 1;
        return cons;
    }
}
