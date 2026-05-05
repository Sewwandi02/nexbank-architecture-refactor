package model;

public class Admin {
    private int userId;
    private String fullName;
    private String email;
    private String userName;
    private String role;

    public Admin(int userId, String fullName, String email, String userName, String role) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.userName = userName;
        this.role = role;
    }

    // Getters
    public int getUserId() { return userId; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getUserName() { return userName; }
    public String getRole() { return role; }
}