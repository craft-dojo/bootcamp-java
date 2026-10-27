package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import connection.DBConnection;
import model.Role;

public class RoleRepository {

  public List<Role> findAll() {
    List<Role> roles = new ArrayList<>();
    String query = "SELECT * FROM Role";

    try (Connection conn = DBConnection.getConnection()) {
      if (conn == null) {
        throw new SQLException("Không connect được CDSL");
      }

      try (PreparedStatement pre = conn.prepareStatement(query)) {
        try (ResultSet rs = pre.executeQuery()) {
          while (rs.next()) {
            Role role = mapRowToRole(rs);
            roles.add(role);
          }
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }

    return roles;
  }

  public Role findById(int id) {
    String query = "SELECT * FROM Role WHERE id = ?";

    try (Connection conn = DBConnection.getConnection()) {
      if (conn == null) {
        throw new SQLException("Không connect được CDSL");
      }

      try (PreparedStatement pre = conn.prepareStatement(query)) {

        pre.setInt(1, id);
        try (ResultSet rs = pre.executeQuery()) {
          return rs.next() ? mapRowToRole(rs) : null;
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }

    return null;
  }

  public Role findByName(String roleName) {
    String query = "SELECT * FROM Role WHERE role_name = ?";

    try (Connection conn = DBConnection.getConnection()) {
      if (conn == null) {
        throw new SQLException("Không connect được CDSL");
      }

      try (PreparedStatement pre = conn.prepareStatement(query)) {

        pre.setString(1, roleName);
        try (ResultSet rs = pre.executeQuery()) {
          return rs.next() ? mapRowToRole(rs) : null;
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }

    return null;
  }

  public boolean save(Role role) {
    String query = "INSERT INTO Role (role_name, description) Values (?, ?)";

    try (Connection conn = DBConnection.getConnection()) {
      if (conn == null) {
        throw new SQLException("Khong ket noi duoc co so du lieu");
      }

      try (PreparedStatement pre = conn.prepareStatement(query)) {
        pre.setString(1, role.getName());
        pre.setString(2, role.getDescription());
        return pre.executeUpdate() == 1;
      }
    } catch (Exception e) {
      e.printStackTrace();
    }

    return false;
  }

  public boolean update(Role role) {
    String query = "UPDATE Role SET role_name = ?, SET description = ?  WHERE id = ?";

    try (Connection conn = DBConnection.getConnection()) {
      if (conn == null) {
        throw new SQLException("Khong ket noi duoc co so du lieu");
      }

      try (PreparedStatement pre = conn.prepareStatement(query)) {
        pre.setString(1, role.getName());
        pre.setString(2, role.getDescription());
        pre.setInt(3, role.getId());

        return pre.executeUpdate() == 1;
      }
    } catch (Exception e) {
      e.printStackTrace();
    }

    return false;
  }

  public boolean deleteById(int id) {
    String query = "DELETE FROM Role WHERE id = ?";

    try (Connection conn = DBConnection.getConnection()) {
      if (conn == null) {
        throw new SQLException("Khong ket noi duoc co so du lieu");
      }

      try (PreparedStatement pre = conn.prepareStatement(query)) {
        pre.setInt(1, id);
        return pre.executeUpdate() == 1;
      }
    } catch (Exception e) {
      e.printStackTrace();
    }

    return false;
  }

  // helper -------------------------------------------------------------------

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
