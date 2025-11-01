/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author QUYDAM
 */
public class User {
    // Fields matching dbo.Users table
    private String userId;
    private String username;
    private String password;
    private String fullName;
    private Integer role; // 0 = User, 1 = Staff

    // No‑arg constructor
    public User() {}

    // All‑args constructor
    public User(String userId, String username, String password, String fullName, Integer role) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
    }

    // Getters & Setters
    public String getUserId() { return userId; }
    public String getUsername() { return username; }
    public void setUserId(String userId) { this.userId = userId; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public Integer getRole() { return role; }
    public void setRole(Integer role) { this.role = role; }
}

