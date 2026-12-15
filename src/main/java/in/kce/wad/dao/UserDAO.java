
package in.kce.wad.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import in.kce.wad.model.User;
import in.kce.wad.util.DBUtil;

public class UserDAO {

    // Method 1: Register new resident
    public boolean register(User u) throws SQLException {

        String sql = "INSERT INTO hostel_users "
                   + "(username, password, email) VALUES (?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getEmail());

            return ps.executeUpdate() > 0;

        }
        catch (SQLException e) {

            // Duplicate username
            if (e.getSQLState() != null &&
                    e.getSQLState().startsWith("23")) {
                return false;
            }

            throw e;
        }
    }

    // Method 2: Login verification
    public boolean login(String username, String password)
            throws SQLException {

        String sql = "SELECT id FROM hostel_users "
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

    // Method 3: Display all residents
    public List<User> getAllUsers() throws SQLException {

        List<User> users = new ArrayList<>();

        String sql = "SELECT id, username, email, created_at "
                   + "FROM hostel_users";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User u = new User();

                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));

                users.add(u);
            }
        }

        return users;
    }
}
