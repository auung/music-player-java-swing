package main.java.view;

import main.java.view.utils.CustomPasswordField;
import main.java.view.utils.CustomTextField;
import main.java.view.utils.FormPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class SignupPanel extends FormPanel {
    private final JTextField txtName;
    private final JTextField txtEmail;
    private final JTextField txtPassword;
    private final JTextField txtPasswordConfirm;
    private final JButton btnSubmit;
    private final JButton btnLink;
    private final JLabel lblError;

    public SignupPanel() {
        super();

        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBorder(null);
        pnlForm.setBackground(null);

        int fieldLength = 320;

        txtName = new CustomTextField(fieldLength, 40);
        txtEmail = new CustomTextField(fieldLength, 40);
        txtPassword = new CustomPasswordField(fieldLength, 40);
        txtPasswordConfirm = new CustomPasswordField(fieldLength, 40);
        btnSubmit = getBtnSubmit("Create Account");
        btnLink = getBtnLink("Click here");
        lblError = getLblError();

        pnlForm.add(getFormSection("Name", txtName), getConstraint(0, 0));
        pnlForm.add(getFormSection("Email", txtEmail), getConstraint(1, 0));
        pnlForm.add(getFormSection("Password", txtPassword), getConstraint(2, 0));
        pnlForm.add(getFormSection("Confirm Password", txtPasswordConfirm), getConstraint(3, 0));
        pnlForm.add(btnSubmit, getConstraint(4, GridBagConstraints.HORIZONTAL, new Insets(16, 0, 0, 0)));
        pnlForm.add(getFormLink("Already have an account?", btnLink), getConstraint(5, 0));
        pnlForm.add(lblError, getConstraint(6, GridBagConstraints.HORIZONTAL, new Insets(32, 0, 0, 0)));

        add(getFormHeading("Create a New Groovy Account"), getConstraint(0, 0, new Insets(0, 0, 24, 0)));
        add(pnlForm, getConstraint(1, 0));
    }

    public void addSubmitHandler(ActionListener actionListener) {
        btnSubmit.addActionListener(actionListener);
    }

    public void addLinkHandler(ActionListener actionListener) {
        btnLink.addActionListener(actionListener);
    }

    public String getNameInput() {
        return txtName.getText();
    }

    public String getEmailInput() {
        return txtEmail.getText();
    }

    public String getPasswordInput() {
        return txtPassword.getText();
    }

    public String getPasswordConfirmInput() {
        return txtPasswordConfirm.getText();
    }

    public void setErrorText(String errorText) {
        lblError.setText(errorText);
    }
}
