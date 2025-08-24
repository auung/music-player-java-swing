package main.java.controller;

import main.java.Config;
import main.java.State;
import main.java.db.Database;
import main.java.db.UsersDAO;
import main.java.model.User;
import main.java.view.LoginPanel;
import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;

import javax.swing.*;

public class LoginController {
    private final State state;
    private final Database database = Database.getInstance(Config.DB_NAME, Config.DB_USERNAME, Config.DB_PASSWORD);
    private final UsersDAO usersDAO = UsersDAO.getInstance(database);
    private final Pbkdf2PasswordEncoder pbkdf2PasswordEncoder = new Pbkdf2PasswordEncoder(
            Config.HASH_SECRET,
            Config.SALT_LENGTH,
            Config.HASH_ITERATIONS,
            Config.HASH_LENGTH
    );
    private final LoginPanel loginPanel;

    public LoginController() {
        state = State.getInstance();

        loginPanel = new LoginPanel();
        loginPanel.addSubmitHandler(e -> handleSubmit());
        loginPanel.addLinkHandler(e -> handleLink());
    }

    public JPanel getPanel() {
        return loginPanel;
    }

    private void handleSubmit() {
        String email = loginPanel.getEmailInput();
        String password = loginPanel.getPasswordInput();

        User user = usersDAO.getOne(email);

        if (user != null && pbkdf2PasswordEncoder.matches(password, user.getPassword())) {
            state.setCurrentUser(user);
        } else {
            loginPanel.setErrorText("*Incorrect email or password");
        }
    }

    private void handleLink() {
        state.setMode("sign up");
    }
}
