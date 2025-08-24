package main.java;

import main.java.controller.MainController;

import java.io.IOException;
import java.net.URISyntaxException;

public class Main {
    public static void main(String[] args) throws URISyntaxException, IOException {
        MainController mainController = new MainController();
        mainController.init();
    }
}
