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
import model.Task;

public class TaskRepository {

  private static final String SQL_SELECT_TASK = """
      SELECT t.id,
             t.task_name,
             t.start_date,
             t.end_date,
             t.project_id,
             p.project_name,
             t.user_id,
             u.first_name,
             u.last_name,
             t.status_id,
             s.status_name,
             t.created_at,
             t.updated_at
      FROM Task t
               INNER JOIN Project p ON t.project_id = p.id
               LEFT JOIN `User` u ON t.user_id = u.id
               INNER JOIN Status s ON t.status_id = s.id
      """;

  public List<Task> findAll() {
    return findMany(SQL_SELECT_TASK + " ORDER BY t.id DESC", null);
  }

  public List<Task> findByUserId(int userId) {
    return findMany(SQL_SELECT_TASK + " WHERE t.user_id = ? ORDER BY t.start_date, t.id", userId);
  }

  public Optional<Task> findById(int id) {
    List<Task> tasks = findMany(SQL_SELECT_TASK + " WHERE t.id = ?", id);
    return tasks.isEmpty() ? Optional.empty() : Optional.of(tasks.get(0));
  }

  public List<Task> findByProjectId(int projectId) {
    return findMany(SQL_SELECT_TASK + " WHERE t.project_id = ? ORDER BY t.start_date, t.id", projectId);
  }

  public boolean save(Task task) {
    String sql = """
        INSERT INTO Task (task_name, start_date, end_date, project_id, user_id, status_id)
        VALUES (?, ?, ?, ?, ?, ?)
        """;

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {

      pre.setString(1, task.getTaskName());
      pre.setObject(2, task.getStartDate());
      pre.setObject(3, task.getEndDate());
      pre.setInt(4, task.getProjectId());
      Util.setNullableInt(pre, 5, task.getUserId());
      pre.setInt(6, task.getStatusId());
      return pre.executeUpdate() > 0;
    } catch (SQLException e) {
      throw new DataAccessException("Không tạo được công việc", e);
    }
  }

  public boolean update(Task task) {
    String sql = """
        UPDATE Task
        SET task_name  = ?,
            start_date = ?,
            end_date   = ?,
            project_id = ?,
            user_id    = ?,
            status_id  = ?
        WHERE id = ?
        """;

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {
      pre.setString(1, task.getTaskName());
      pre.setObject(2, task.getStartDate());
      pre.setObject(3, task.getEndDate());
      pre.setInt(4, task.getProjectId());
      Util.setNullableInt(pre, 5, task.getUserId());
      pre.setInt(6, task.getStatusId());
      pre.setInt(7, task.getId());

      return pre.executeUpdate() > 0;
    } catch (SQLException e) {
      throw new DataAccessException("Không cập nhật được công việc id=" + task.getId(), e);
    }
  }

  public boolean deleteById(int id) {
    String sql = "DELETE FROM Task WHERE id = ?";

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {
      pre.setInt(1, id);
      return pre.executeUpdate() > 0;
    } catch (SQLException e) {
      throw new DataAccessException("Không xóa được công việc id=" + id, e);
    }
  }

  // helpers ------------------------------------------------------------------

  private List<Task> findMany(String sql, Integer param) {
    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(sql)) {
      if (param != null) {
        pre.setInt(1, param);
      }

      try (ResultSet rs = pre.executeQuery()) {
        List<Task> tasks = new ArrayList<>();
        while (rs.next()) {
          tasks.add(mapRowToTask(rs));
        }
        return tasks;
      }
    } catch (SQLException e) {
      throw new DataAccessException("Lỗi truy vấn công việc", e);
    }
  }

  private static Task mapRowToTask(ResultSet rs) throws SQLException {
    Task task = new Task();
    task.setId(rs.getInt("id"));
    task.setTaskName(rs.getString("task_name"));
    task.setStartDate(Util.localDate(rs, "start_date"));
    task.setEndDate(Util.localDate(rs, "end_date"));
    task.setProjectId(rs.getInt("project_id"));
    task.setProjectName(rs.getString("project_name"));
    task.setUserId(Util.nullableInt(rs, "user_id"));
    task.setUserFirstName(rs.getString("first_name"));
    task.setUserLastName(rs.getString("last_name"));
    task.setStatusId(rs.getInt("status_id"));
    task.setStatusName(rs.getString("status_name"));
    task.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
    task.setUpdatedAt(rs.getObject("updated_at", LocalDateTime.class));
    return task;
  }

}
