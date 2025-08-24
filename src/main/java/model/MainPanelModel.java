package main.java.model;

import javax.swing.*;

public class MainPanelModel {
    private JPanel[] pages;

    public MainPanelModel(JPanel[] pages) {
        this.pages = pages;
    }

    public JPanel[] getPages() {
        return pages;
    }

    public void setPages(JPanel[] pages) {
        this.pages = pages;
    }
}
