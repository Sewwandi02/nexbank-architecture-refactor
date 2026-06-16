package dao;

import model.Admin;
import java.sql.SQLException;

public interface IAdminDAO {
    Admin getAdminByUsername(String username) throws SQLException;
    String getAdminPasswordHash(String username) throws SQLException;
    int getTotalCustomers() throws SQLException;
    int getActiveAccountsCount() throws SQLException;
    int getTotalTransactionsCount() throws SQLException;
}
