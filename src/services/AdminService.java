package services;

import dao.IAdminDAO;
import model.Admin;
import security.PasswordHasher;

import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AdminService implements IAdminService {

    private static final Logger LOGGER = Logger.getLogger(AdminService.class.getName());
    private final IAdminDAO adminDAO;

    public AdminService(IAdminDAO adminDAO) {
        this.adminDAO = adminDAO;
    }

    @Override
    public Admin login(String username, String password) {
        try {
            Admin admin = adminDAO.getAdminByUsername(username);
            if (admin != null) {
                String storedHash = adminDAO.getAdminPasswordHash(username);
                if (storedHash != null) {
                    if (PasswordHasher.checkPassword(password, storedHash) || storedHash.equals(password)) {
                        return admin;
                    }
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error during admin login", e);
        }
        return null;
    }

    @Override
    public int getTotalCustomers() {
        try {
            return adminDAO.getTotalCustomers();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error retrieving total customers", e);
            return 0;
        }
    }

    @Override
    public int getActiveAccountsCount() {
        try {
            return adminDAO.getActiveAccountsCount();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error retrieving active accounts count", e);
            return 0;
        }
    }

    @Override
    public int getTotalTransactionsCount() {
        try {
            return adminDAO.getTotalTransactionsCount();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error retrieving total transactions count", e);
            return 0;
        }
    }
}