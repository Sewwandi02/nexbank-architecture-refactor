package controller;

import view.LoginView;
import view.WelcomeScreenView;
import model.Admin;

public class WelcomeScreenController {

    private WelcomeScreenView view;

    public WelcomeScreenController(WelcomeScreenView view) {
        this.view = view;

        // Customer button
        this.view.getCustomerBtn().addActionListener(e -> openLogin("CUSTOMER"));

        // Admin button
        this.view.getAdminBtn().addActionListener(e -> openLogin("ADMIN"));

        this.view.show();
    }

    private void openLogin(String userType) {
        LoginView loginView = new LoginView();
        new LoginController(loginView, userType); // pass user type to LoginController
        view.getFrame().dispose();
    }
}