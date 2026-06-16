package services;

import model.Admin;

public interface IAdminService {
    Admin login(String username, String password);
    int getTotalCustomers();
    int getActiveAccountsCount();
    int getTotalTransactionsCount();
}
