package dao;

import model.Customer;
import java.sql.SQLException;

public interface ICustomerDAO {
    Customer getCustomerByEmail(String email) throws SQLException;
    Customer getCustomerByAccountNumber(String accNo) throws SQLException;
    boolean registerCustomer(Customer customer) throws SQLException;
}
