package main.java.page.utils;

import main.java.model.Playlist;
import main.java.view.utils.CustomColor;
import main.java.view.utils.Padding;
import main.java.view.utils.font.CustomFont;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class AddForm extends JDialog {
    private final JButton btnCancel;
    private final JButton btnSubmit;
    private final List<JCheckBox> checkBoxes = new ArrayList<>();

    public AddForm(JFrame frame, Playlist[] playlists) {
        super(frame, true);
        setUndecorated(true);

        JPanel pnl = new JPanel(new GridBagLayout());
        pnl.setBackground(CustomColor.FORM_BG);
        pnl.setBorder(Padding.PLAYLISTS_FORM);

        pnl.add(getHeading(), getConstraint(0, 0, 2, new Insets(8, 0, 8, 0)));


        JPanel checkContainer = new JPanel(new GridBagLayout());
        checkContainer.setBackground(null);
        checkContainer.setBorder(null);
        int gridy = 0;
        for (Playlist playlist : playlists) {
            JCheckBox c = getCheckBox(playlist.getName(), playlist.getId());
            checkBoxes.add(c);
            checkContainer.add(c, getConstraint(0, gridy++, 1,
                    new Insets(4, 0, 8, 0)));
        }

        JScrollPane scrollPane = getScrollPane(gridy);
        scrollPane.getViewport().add(checkContainer);
        pnl.add(scrollPane, getConstraint(0, 1, 2, new Insets(8, 0, 16, 0)));

        btnCancel = getCancelBtn("Cancel");
        pnl.add(btnCancel, getConstraint(0, 2, 1, new Insets(0, 0, 0, 0)));

        btnSubmit = getSubmitBtn("Add");
        pnl.add(btnSubmit, getConstraint(1, 2, 1, new Insets(0, 0, 0, 0)));

        add(pnl);
    }

    private JScrollPane getScrollPane(int count) {
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.getViewport().setBackground(null);
        scrollPane.setBackground(null);
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        if (count > 3) {
            scrollPane.getViewport().setPreferredSize(new Dimension(300, 100));
        }
        return scrollPane;
    }

    private JLabel getHeading() {
        JLabel lbl = new JLabel("Select playlists to add");
        lbl.setFont(CustomFont.ADD_PLAYLIST_HEADING);
        lbl.setForeground(Color.WHITE);
        return lbl;
    }

    private JCheckBox getCheckBox(String text, int id) {
        JCheckBox c = new JCheckBox(text);
        c.setBackground(null);
        c.setForeground(Color.WHITE);
        c.setFont(CustomFont.ADD_PLAYLIST_CHECKBOX);
        c.setBorder(null);
        c.setIconTextGap(8);
        c.setFocusPainted(false);
        c.setCursor(new Cursor(Cursor.HAND_CURSOR));
        c.setName(String.valueOf(id));

        return c;
    }

    private JButton getSubmitBtn(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(CustomColor.FORM_BTN);
        btn.setFont(CustomFont.PLAYLIST_SUBMIT);
        btn.setForeground(Color.WHITE);
        btn.setBorder(Padding.INPUT_SUBMIT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JButton getCancelBtn(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(null);
        btn.setFont(CustomFont.PLAYLIST_SUBMIT);
        btn.setForeground(Color.WHITE);
        btn.setBorder(Padding.INPUT_SUBMIT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public void addSubmitAction(ActionListener actionListener) {
        btnSubmit.addActionListener(actionListener);
    }

    public void addCancelAction(ActionListener actionListener) {
        btnCancel.addActionListener(actionListener);
    }

    public int[] getCheckboxValues() {
        List<Integer> playlistIds = new ArrayList<>();
        for (JCheckBox checkBox : checkBoxes) {
            if (checkBox.isSelected()) {
                playlistIds.add(Integer.valueOf(checkBox.getName()));
            }
        }

        return playlistIds.stream().mapToInt(i -> i).toArray();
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
