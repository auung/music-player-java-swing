package main.java.page.utils;

import main.java.view.utils.CustomColor;
import main.java.view.utils.Padding;
import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class ConfirmForm extends JDialog {
    private final JButton btnSubmit;
    private final JButton btnCancel;

    public ConfirmForm(JFrame frame) {
        super(frame, true);
        setUndecorated(true);
        setLocationRelativeTo(null);

        JPanel pnl = new JPanel(new GridBagLayout());
        pnl.setBackground(CustomColor.FORM_BG);
        pnl.setBorder(Padding.PLAYLISTS_FORM);

        JLabel lblConfirm = getLblConfirm("Are you sure want to delete this playlist?");
        pnl.add(lblConfirm, getConstraint(0, 0, 2, new Insets(0, 0, 24, 0)));

        btnCancel = getCancelBtn("Cancel");
        pnl.add(btnCancel, getConstraint(0, 1, 1, new Insets(0, 0, 0, 4)));

        btnSubmit = getSubmitBtn("Delete");
        pnl.add(btnSubmit, getConstraint(1, 1, 1, new Insets(0, 4, 0, 0)));

        add(pnl);
    }

    private JLabel getLblConfirm(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(CustomFont.DELETE_CONFIRM);
        lbl.setForeground(Color.WHITE);

        return lbl;
    }

    private JButton getSubmitBtn(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(CustomColor.ERROR_BG);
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
