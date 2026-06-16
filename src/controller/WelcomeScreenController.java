package controller;

import view.LoginView;
import view.WelcomeScreenView;
import services.IUserService;
import services.IAdminService;
import services.IReportService;

public class WelcomeScreenController {

    private final WelcomeScreenView view;
    private final IUserService userService;
    private final IAdminService adminService;
    private final IReportService reportService;

    public WelcomeScreenController(WelcomeScreenView view, IUserService userService, IAdminService adminService, IReportService reportService) {
        this.view = view;
        this.userService = userService;
        this.adminService = adminService;
        this.reportService = reportService;

        this.view.addCustomerBtnListener(e -> openLogin("CUSTOMER"));
        this.view.addAdminBtnListener(e -> openLogin("ADMIN"));

        this.view.show();
    }

    private void openLogin(String userType) {
        LoginView loginView = new LoginView();
        new LoginController(loginView, userType, userService, adminService, reportService);
        view.getFrame().dispose();
    }
}