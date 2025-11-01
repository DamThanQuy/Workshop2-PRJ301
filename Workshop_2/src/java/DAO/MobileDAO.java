package DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Model.Mobile;
import Utils.DbUtils;

/**
 * DAO cho bảng Mobile.
 * Cung cấp phương thức thêm sản phẩm bằng stored procedure
 * dbo.sp_Mobile_Insert (được tạo trong script trước).
 */
public class MobileDAO {
    /**
     * Lấy danh sách các sản phẩm đang bán (notSale = 0).
     *
     * @return danh sách Mobile
     */
    public List<Mobile> findAvailableMobiles() {
        List<Mobile> mobiles = new ArrayList<>();
        String sql = "SELECT mobileId, description, price, mobileName, yearOfProduction, quantity, notSale FROM Mobile WHERE notSale = 0";
        try (Connection conn = DbUtils.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Mobile m = new Mobile();
                m.setMobileId(rs.getInt("mobileId"));
                m.setDescription(rs.getString("description"));
                m.setPrice(rs.getBigDecimal("price"));
                m.setMobileName(rs.getString("mobileName"));
                m.setYearOfProduction(rs.getInt("yearOfProduction"));
                m.setQuantity(rs.getInt("quantity"));
                m.setNotSale(rs.getBoolean("notSale"));
                mobiles.add(m);
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return mobiles;
    }
    public List<Mobile> findAllMobiles() {
        List<Mobile> mobiles = new ArrayList<>();
        String sql = "SELECT mobileId, description, price, mobileName, yearOfProduction, quantity, notSale FROM Mobile WHERE notSale IN (0,1)";
        try (Connection conn = DbUtils.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Mobile m = new Mobile();
                m.setMobileId(rs.getInt("mobileId"));
                m.setDescription(rs.getString("description"));
                m.setPrice(rs.getBigDecimal("price"));
                m.setMobileName(rs.getString("mobileName"));
                m.setYearOfProduction(rs.getInt("yearOfProduction"));
                m.setQuantity(rs.getInt("quantity"));
                m.setNotSale(rs.getBoolean("notSale"));
                mobiles.add(m);
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return mobiles;
    }

    public List<Mobile> searchDevice(String keyword) {
        List<Mobile> mobiles = new ArrayList<>();
        if (keyword == null) {
            keyword = "";
        }
        String pattern = "%" + keyword.toLowerCase() + "%";
        String sql = "SELECT mobileId, description, price, mobileName, yearOfProduction, quantity, notSale "
                + "FROM Mobile WHERE LOWER(CAST(mobileId AS VARCHAR)) LIKE ? OR LOWER(mobileName) LIKE ?";
        try (Connection conn = DbUtils.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, pattern);
            stmt.setString(2, pattern);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Mobile m = new Mobile();
                    m.setMobileId(rs.getInt("mobileId"));
                    m.setDescription(rs.getString("description"));
                    m.setPrice(rs.getBigDecimal("price"));
                    m.setMobileName(rs.getString("mobileName"));
                    m.setYearOfProduction(rs.getInt("yearOfProduction"));
                    m.setQuantity(rs.getInt("quantity"));
                    m.setNotSale(rs.getBoolean("notSale"));
                    mobiles.add(m);
                }
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return mobiles;
    }
    
    /**
     * "Xóa" thiết bị bằng cách set notSale = 1 (không bán nữa).
     *
     * @param mobileId ID của thiết bị cần xóa
     * @return true nếu cập nhật thành công, false nếu không có dòng nào bị ảnh hưởng
     */
    public boolean deleteDevice(int mobileId) {
        String sql = "UPDATE Mobile SET notSale = 1 WHERE mobileId = ?";
        try (Connection conn = DbUtils.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, mobileId);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
