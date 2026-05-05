package model;

import java.math.BigDecimal;

public class Customer {

    private int userId;
    private String nic;
    private String fullName;
    private String email;
    private String username;
    private String password;
    private String address;
    private String role = "Customer"; // default

    private Account account;

    public Customer() {}

    public Customer(int userId, String fullName, String email,
                    String username, String role, Account account) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.username = username;
        this.role = role;
        this.account = account;
    }

    public Customer(String nic, String fullName, String email,
                    String username, String password, String address, String accountNumber) {
        this.nic = nic;
        this.fullName = fullName;
        this.email = email;
        this.username = username;
        this.password = password;
        this.address = address;

        this.account = new Account(accountNumber);
        this.account.deposit(new BigDecimal("100000.00")); // demo starting balance
    }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getNic() { return nic; }
    public void setNic(String nic) { this.nic = nic; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Account getAccount() { return account; }
    public void setAccount(Account account) { this.account = account; }
}