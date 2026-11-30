package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import connection.DBConnection;
import exceptions.DataAccessException;
import model.User;

public class UserRepository {

  private static final String SQL_SELECT_USER = """
      SELECT u.id,
            u.first_name,
            u.last_name,
            u.email,
            u.password,
            u.phone,
            u.country,
            u.role_id,
            u.created_at,
            u.updated_at,
            r.role_name
      FROM User u
      INNER JOIN Role r ON u.role_id = r.id
      """;

  public List<User> findAll() {
    String sql = SQL_SELECT_USER + " ORDER BY u.id DESC";

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql);
        ResultSet rs = pre.executeQuery()) {

      List<User> users = new ArrayList<>();
      while (rs.next()) {
        users.add(mapRowToUser(rs));
      }

      return users;
    } catch (SQLException e) {
      throw new DataAccessException("Không lấy được danh sách người dùng", e);
    }
  }

  public Optional<User> findById(int id) {
    return findOne(SQL_SELECT_USER + " WHERE u.id = ?", id);
  }

  public Optional<User> findByEmail(String email) {
    return findOne(SQL_SELECT_USER + " WHERE u.email = ?", email);
  }

  public boolean save(User user) {
    String sql = """
        INSERT INTO User (first_name, last_name, email, password, phone, country, role_id)
        VALUES (?, ?, ?, ?, ?, ?, ?)""";

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {
      pre.setString(1, user.getFirstName());
      pre.setString(2, user.getLastName());
      pre.setString(3, user.getEmail());
      pre.setString(4, user.getPassword());
      pre.setString(5, user.getPhone());
      pre.setString(6, user.getCountry());
      pre.setInt(7, user.getRoleId());

      return pre.executeUpdate() > 1;
    } catch (SQLException e) {
      throw new DataAccessException("Không tạo được người dùng", e);
    }
  }

  public boolean update(User user) {
    boolean changePassword = user.getPassword() != null;

    String sql = "UPDATE User SET first_name = ?, last_name = ?, email = ?, phone = ?, country = ?, role_id = ?"
        + (changePassword ? ", password = ?" : "")
        + " WHERE id = ?";

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {
      int i = 1;
      pre.setString(i++, user.getFirstName());
      pre.setString(i++, user.getLastName());
      pre.setString(i++, user.getEmail());
      pre.setString(i++, user.getPhone());
      pre.setString(i++, user.getCountry());
      pre.setInt(i++, user.getRoleId());
      if (changePassword) {
        pre.setString(i++, user.getPassword());
      }
      pre.setInt(i, user.getId());

      return pre.executeUpdate() > 0;
    } catch (SQLException e) {
      throw new DataAccessException("Không cập nhật được người dùng id=" + user.getId(), e);
    }
  }

  public boolean deleteById(int id) {
    String sql = "DELETE FROM User WHERE id = ?";

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {
      pre.setInt(1, id);
      return pre.executeUpdate() > 0;
    } catch (SQLException e) {
      throw new DataAccessException("Không xóa được người dùng id=" + id, e);
    }
  }

  private Optional<User> findOne(String sql, Object param) {
    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {

      pre.setObject(1, param);

      try (ResultSet rs = pre.executeQuery()) {
        return rs.next() ? Optional.of(mapRowToUser(rs)) : Optional.empty();
      }
    } catch (SQLException e) {
      throw new DataAccessException("Lỗi truy vấn người dùng", e);
    }
  }

  private static User mapRowToUser(ResultSet rs) throws SQLException {
    User user = new User();

    user.setId(rs.getInt("id"));
    user.setFirstName(rs.getString("first_name"));
    user.setLastName(rs.getString("last_name"));
    user.setEmail(rs.getString("email"));
    user.setPassword(rs.getString("password"));
    user.setPhone(rs.getString("phone"));
    user.setCountry(rs.getString("country"));
    user.setRoleId(rs.getInt("role_id"));
    user.setRoleName(rs.getString("role_name"));
    user.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
    user.setUpdatedAt(rs.getObject("updated_at", LocalDateTime.class));

    return user;
  }
}
