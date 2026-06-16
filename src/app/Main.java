package app;

import controller.WelcomeScreenController;
import database.DatabaseManager;
import dao.*;
import services.*;
import view.WelcomeScreenView;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize Database Configuration / Manager
        DatabaseManager dbManager = DatabaseManager.getInstance();

        // 2. Initialize DAO Layer
        IAccountDAO accountDAO = new AccountDAOImpl(dbManager);
        ICustomerDAO customerDAO = new CustomerDAOImpl(dbManager, accountDAO);
        ITransactionDAO transactionDAO = new TransactionDAOImpl(dbManager);
        IAdminDAO adminDAO = new AdminDAOImpl(dbManager);

        // 3. Initialize Service Layer
        IUserService userService = new UserService(customerDAO, accountDAO, transactionDAO);
        IAdminService adminService = new AdminService(adminDAO);
        IReportService reportService = new ReportService(transactionDAO);

        // 4. Start Welcome Screen controller with injected services
        WelcomeScreenView welcomeView = new WelcomeScreenView();
        new WelcomeScreenController(welcomeView, userService, adminService, reportService);
    }
}
