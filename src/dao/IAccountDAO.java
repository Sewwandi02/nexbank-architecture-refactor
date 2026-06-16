package dao;

import model.Account;
import java.math.BigDecimal;
import java.sql.SQLException;

public interface IAccountDAO {
    Account getPrimaryAccountByCustomerId(int customerId) throws SQLException;
    boolean updateBalance(String accNo, BigDecimal newBalance) throws SQLException;
    boolean updateBalanceTransfer(String fromAccNo, BigDecimal fromBalance, String toAccNo, BigDecimal toBalance) throws SQLException;
}
