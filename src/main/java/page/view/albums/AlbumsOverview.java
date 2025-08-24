package main.java.page.view.albums;

import main.java.Utils;
import main.java.page.utils.Section;
import main.java.page.view.Overview;

import javax.swing.*;

public class AlbumsOverview extends Overview {
    private int gridy = 0;

    public AlbumsOverview() {
        super();
    }

    public void addHeading(String text) {
        add(getHeading(text), getConstraint(gridy++));
    }

    public void addSection(Section section) {
        add(section, getConstraint(gridy++));
    }

    public void addGlue() {
        add(Box.createGlue(), Utils.getGlueConstraint(gridy++));
    }
}
