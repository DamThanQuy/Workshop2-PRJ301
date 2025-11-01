/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import Model.User;
import Utils.DbUtils;

/**
 *
 * @author QUYDAM
 */
public class UserDAO {
    
    /**
     * Kiểm tra thông tin đăng nhập.
     * @param username tên người dùng
     * @param password mật khẩu
     * @return đối tượng User nếu hợp lệ, ngược lại null
     */
    public User login(String username, String password) {
        String sql = "SELECT userId, username, password, fullName, role FROM [User] WHERE username = ? AND password = ?";
        try (Connection conn = DbUtils.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setUserId(rs.getString("userId"));
                    user.setUsername(rs.getString("username"));
                    user.setPassword(rs.getString("password"));
                    user.setFullName(rs.getString("fullName"));
                    user.setRole(rs.getInt("role"));
                    return user;
                }
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

}
