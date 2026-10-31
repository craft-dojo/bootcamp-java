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
import helpers.Util;
import model.Project;

public class ProjectRepository {

  private static final String SQL_SELECT_PROJECT = """
      SELECT p.id,
             p.project_name,
             p.start_date,
             p.end_date,
             p.status_id,
             s.status_name,
             p.created_at,
             p.updated_at
      FROM Project p
               INNER JOIN Status s ON p.status_id = s.id
      """;

  public List<Project> findAll() {
    String sql = SQL_SELECT_PROJECT + " ORDER BY p.id DESC";

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql);
        ResultSet rs = pre.executeQuery()) {

      List<Project> projects = new ArrayList<>();
      while (rs.next()) {
        projects.add(mapRowToProject(rs));
      }

      return projects;
    } catch (SQLException e) {
      throw new DataAccessException("Không lấy được danh sách dự án", e);
    }
  }

  public Optional<Project> findById(int id) {
    String sql = SQL_SELECT_PROJECT + " WHERE p.id = ?";

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {
      pre.setInt(1, id);

      try (ResultSet rs = pre.executeQuery()) {
        return rs.next() ? Optional.of(mapRowToProject(rs)) : Optional.empty();
      }
    } catch (SQLException e) {
      throw new DataAccessException("Lỗi truy vấn dự án", e);
    }
  }

  public boolean save(Project project) {
    String sql = """
        INSERT INTO Project (project_name, start_date, end_date, status_id)
        VALUES (?, ?, ?, ?)
        """;

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {
      pre.setString(1, project.getProjectName());
      pre.setObject(2, project.getStartDate());
      pre.setObject(3, project.getEndDate());
      pre.setInt(4, project.getStatusId());

      return pre.executeUpdate() == 1;
    } catch (SQLException e) {
      throw new DataAccessException("Không tạo được dự án", e);
    }
  }

  public boolean update(Project project) {
    String sql = """
        UPDATE Project
        SET project_name = ?,
            start_date   = ?,
            end_date     = ?,
            status_id    = ?
        WHERE id = ?
        """;

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {
      pre.setString(1, project.getProjectName());
      pre.setObject(2, project.getStartDate());
      pre.setObject(3, project.getEndDate());
      pre.setInt(4, project.getStatusId());
      pre.setInt(5, project.getId());

      return pre.executeUpdate() > 0;
    } catch (SQLException e) {
      throw new DataAccessException("Không cập nhật được dự án id=" + project.getId(), e);
    }
  }

  public boolean deleteById(int id) {
    String sql = "DELETE FROM Project WHERE id = ?";

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {
      pre.setInt(1, id);

      return pre.executeUpdate() > 0;
    } catch (SQLException e) {
      throw new DataAccessException("Không xóa được dự án id=" + id, e);
    }
  }

  // helpers ------------------------------------------------------------------

  private static Project mapRowToProject(ResultSet rs) throws SQLException {
    Project project = new Project();

    project.setId(rs.getInt("id"));
    project.setProjectName(rs.getString("project_name"));
    project.setStartDate(Util.localDate(rs, "start_date"));
    project.setEndDate(Util.localDate(rs, "end_date"));
    project.setStatusId(rs.getInt("status_id"));
    project.setStatusName(rs.getString("status_name"));
    project.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
    project.setUpdatedAt(rs.getObject("updated_at", LocalDateTime.class));
    return project;
  }
}
