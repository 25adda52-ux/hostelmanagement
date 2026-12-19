
package in.kce.wad.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import in.kce.wad.model.User;
import in.kce.wad.util.DBUtil;

public class UserDAO {

    // Register a new user
    public boolean register(User u) throws SQLException {

        String sql = "INSERT INTO hostel_users "
                   + "(username, password, email) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getEmail());

            ps.executeUpdate();

            return true;

        } catch (SQLIntegrityConstraintViolationException e) {
            return false;
        }
    }

    // Check login details
    public boolean login(String username, String password)
            throws SQLException {

        String sql = "SELECT * FROM hostel_users "
                   + "WHERE username = ? AND password = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Retrieve all registered users
    public List<User> getAllUsers() throws SQLException {

        List<User> users = new ArrayList<>();

        String sql = "SELECT id, username, email, created_at "
                   + "FROM hostel_users ORDER BY id";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User u = new User();

                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));
                u.setCreatedAt(rs.getTimestamp("created_at"));

                users.add(u);
            }
        }

        return users;
    }
}
