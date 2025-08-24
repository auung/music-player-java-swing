package main.java.view;

import main.java.view.utils.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginPanel extends FormPanel {
    private final JTextField txtEmail;
    private final JTextField txtPassword;
    private final JButton btnSubmit;
    private final JButton btnLink;
    private final JLabel lblError;

    public LoginPanel() {
        super();

        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBorder(null);
        pnlForm.setBackground(null);

        int fieldLength = 320;

        txtEmail = new CustomTextField(fieldLength, 40);
        txtPassword = new CustomPasswordField(fieldLength, 40);
        btnSubmit = getBtnSubmit("Login");
        btnLink = getBtnLink("Click here");
        lblError = getLblError();

        pnlForm.add(getFormSection("Email", txtEmail), getConstraint(0, 0));
        pnlForm.add(getFormSection("Password", txtPassword), getConstraint(1, 0));
        pnlForm.add(btnSubmit, getConstraint(2, GridBagConstraints.HORIZONTAL));
        pnlForm.add(getFormLink("Don't have an account?", btnLink), getConstraint(3, 0));
        pnlForm.add(lblError, getConstraint(4, GridBagConstraints.HORIZONTAL));

        add(getFormHeading("Welcome to Groovy"), getConstraint(0, 0, new Insets(0, 0, 24, 0)));
        add(pnlForm, getConstraint(1, 0));
    }

    public void addSubmitHandler(ActionListener actionListener) {
        btnSubmit.addActionListener(actionListener);
    }

    public void addLinkHandler(ActionListener actionListener) {
        btnLink.addActionListener(actionListener);
    }

    public String getEmailInput() {
        return txtEmail.getText();
    }

    public String getPasswordInput() {
        return txtPassword.getText();
    }

    public void setErrorText(String errorText) {
        lblError.setText(errorText);
    }
}
