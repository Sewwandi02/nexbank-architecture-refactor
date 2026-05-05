package services;

import model.Admin;
import database.DatabaseManager;

public class AdminService {

    private DatabaseManager db;

    public AdminService() {
        this.db = DatabaseManager.getInstance();
    }

    public Admin login(String username, String password) {
        // fetch admin from DB
        Admin admin = db.getAdminByUsername(username);
        if (admin != null) {

            if (db.verifyPassword(username, password)) {
                return admin;
            }
        }
        return null;
    }

}