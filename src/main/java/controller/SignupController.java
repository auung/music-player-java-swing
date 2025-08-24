package main.java.controller;

import main.java.Config;
import main.java.State;
import main.java.db.Database;
import main.java.db.UsersDAO;
import main.java.model.User;
import main.java.view.SignupPanel;
import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;

import javax.swing.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SignupController {
    private final State state = State.getInstance();
    private final Database database = Database.getInstance(Config.DB_NAME, Config.DB_USERNAME, Config.DB_PASSWORD);
    private final UsersDAO usersDAO = UsersDAO.getInstance(database);
    private final Pbkdf2PasswordEncoder pbkdf2PasswordEncoder = new Pbkdf2PasswordEncoder(
            Config.HASH_SECRET,
            Config.SALT_LENGTH,
            Config.HASH_ITERATIONS,
            Config.HASH_LENGTH
    );
    private final SignupPanel signupPanel;

    public SignupController() {
        signupPanel = new SignupPanel();
        signupPanel.addSubmitHandler(e -> handleSubmit());
        signupPanel.addLinkHandler(e -> handleLink());
    }

    public JPanel getPanel() {
        return signupPanel;
    }

    public void handleSubmit() {
        String name = signupPanel.getNameInput();
        String email = signupPanel.getEmailInput();
        String password = signupPanel.getPasswordInput();
        String passwordConfirm = signupPanel.getPasswordConfirmInput();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || passwordConfirm.isEmpty()) {
            signupPanel.setErrorText("*All fields required");

        } else if (!isValidName(name)) {
            signupPanel.setErrorText("*Invalid name");

        } else if (!isValidEmail(email)) {
            signupPanel.setErrorText("*Invalid email");

        } else if (usersDAO.getOne(email) != null) {
            signupPanel.setErrorText("*Email already exists");

        } else if (!password.equals(passwordConfirm)) {
            signupPanel.setErrorText("*Passwords do not match");

        } else {
            String hashedPassword = pbkdf2PasswordEncoder.encode(password);
            User user = new User(name, email, hashedPassword);
            int userId = usersDAO.insertOne(user);
            user.setId(userId);
            state.setCurrentUser(user);
        }
    }

    private boolean isValidEmail(String email) {
        String EMAIL_PATTERN = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
        Pattern pattern = Pattern.compile(EMAIL_PATTERN);

        if (email == null) {
            return false;
        }

        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    private boolean isValidName(String name) {
        String NAME_PATTERN = "^[A-Za-z\\s]+$";
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return name.matches(NAME_PATTERN);
    }

    private void handleLink() {
        state.setMode("login");
    }
}
