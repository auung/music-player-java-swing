package main.java.command;

import main.java.model.Track;
import main.java.page.controller.PageController;

public class PageChangeCommand implements Command {
    PageController pageController;

    public PageChangeCommand(PageController pageController) {
        this.pageController = pageController;
    }

    @Override
    public void execute() {
        pageController.showOverviewPage();
    }

    @Override
    public void execute(int id) {
        pageController.showDetailsPage(id);
    }

    @Override
    public void execute(Track[] tracks) {

    }
}
