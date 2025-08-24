package main.java.controller;

import main.java.State;
import main.java.observer.StateObserver;
import main.java.observer.StateSubscriber;
import main.java.view.MainFrame;

public class MainController implements StateSubscriber {
    private final MainFrame mainView;
    private final State state = State.getInstance();

    public MainController() {
        StateObserver.addSubscriber(this);
        mainView = MainFrame.getInstance();

    }

    public void init() {
        state.setDevMode();
        // state.setMode("login");
        mainView.setVisible(true);
    }

    @Override
    public void update(State state) {
        if (state.getCurrentUser() == null) {
            if (state.getMode().equals("login")) {
                LoginController loginController = new LoginController();
                mainView.addAuthComponent(loginController.getPanel(), loginController.getPanel().getClass().getSimpleName());
                mainView.show(loginController.getPanel().getClass().getSimpleName());

            } else if (state.getMode().equals("sign up")) {
                SignupController signupController = new SignupController();
                mainView.addAuthComponent(signupController.getPanel(), signupController.getPanel().getClass().getSimpleName());
                mainView.show(signupController.getPanel().getClass().getSimpleName());

            } else {
                System.out.println("error");
            }

        } else if (state.getCurrentPage() == -1) {
            MainPanelController mainPanelController = new MainPanelController();
            SidePanelController sidePanelController = new SidePanelController();
            mainView.addMainComponents(mainPanelController.getPanel(), sidePanelController.getPanel(), "main");
            mainView.show("main");
            state.setCurrentPage(0);
        }
    }
}
