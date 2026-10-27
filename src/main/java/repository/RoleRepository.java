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
import model.Role;

public class RoleRepository {

  public List<Role> findAll() {
    String query = "SELECT * FROM Role";

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(query);
        ResultSet rs = pre.executeQuery()) {

      List<Role> roles = new ArrayList<>();
      while (rs.next()) {
        roles.add(mapRowToRole(rs));
      }

      return roles;
    } catch (SQLException e) {
      throw new DataAccessException("Không lấy được danh sách role", e);
    }
  }

  public Optional<Role> findById(int id) {
    return findOne("SELECT * FROM Role WHERE id = ?", id);
  }

  public Optional<Role> findByName(String roleName) {
    return findOne("SELECT * FROM Role WHERE role_name = ?", roleName);
  }

  public boolean save(Role role) {
    String sql = "INSERT INTO Role (role_name, description) Values (?, ?)";

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {

      pre.setString(1, role.getName());
      pre.setString(2, role.getDescription());

      return pre.executeUpdate() == 1;
    } catch (SQLException e) {
      throw new DataAccessException("Không tạo được role", e);
    }
  }

  public boolean update(Role role) {
    String sql = "UPDATE Role SET role_name = ?, description = ?  WHERE id = ?";

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {

      pre.setString(1, role.getName());
      pre.setString(2, role.getDescription());
      pre.setInt(3, role.getId());

      return pre.executeUpdate() > 0;
    } catch (SQLException e) {
      throw new DataAccessException("Không cập nhật được role với id = " + role.getId(), e);
    }
  }

  public boolean deleteById(int id) {
    String sql = "DELETE FROM Role WHERE id = ?";

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {
      pre.setInt(1, id);

      return pre.executeUpdate() > 0;
    } catch (SQLException e) {
      throw new DataAccessException("Không xóa được role với id = " + id, e);
    }
  }

  // helper -------------------------------------------------------------------

  private Optional<Role> findOne(String sql, Object param) {
    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {

      pre.setObject(1, param);

      try (ResultSet rs = pre.executeQuery()) {
        return rs.next() ? Optional.of(mapRowToRole(rs)) : Optional.empty();
      }
    } catch (SQLException e) {
      throw new DataAccessException("Lỗi truy vấn role", e);
    }
  }

  private static Role mapRowToRole(ResultSet rs) throws SQLException {
    Role role = new Role();

    role.setId(rs.getInt("id"));
    role.setName(rs.getString("role_name"));
    role.setDescription(rs.getString("description"));
    role.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
    role.setUpdatedAt(rs.getObject("updated_at", LocalDateTime.class));

    return role;
  }

}
