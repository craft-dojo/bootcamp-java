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
import model.Status;

public class StatusRepository {

  public List<Status> findAll() {
    String query = "SELECT * FROM Status ORDER BY id";

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(query);
        ResultSet rs = pre.executeQuery()) {

      List<Status> statuses = new ArrayList<>();
      while (rs.next()) {
        statuses.add(mapRowToStatus(rs));
      }
      return statuses;
    } catch (SQLException e) {
      throw new DataAccessException("Không lấy được danh sách trạng thái", e);
    }
  }

  public Optional<Status> findById(int id) {
    String query = "SELECT * FROM Status WHERE id = ?";

    try (Connection conn = DBConnection.getConnection();
        PreparedStatement pre = conn.prepareStatement(query)) {
      pre.setInt(1, id);

      try (ResultSet rs = pre.executeQuery()) {
        return rs.next() ? Optional.of(mapRowToStatus(rs)) : Optional.empty();
      }
    } catch (SQLException e) {
      throw new DataAccessException("Lỗi truy vấn trạng thái", e);
    }
  }

  private static Status mapRowToStatus(ResultSet rs) throws SQLException {
    Status status = new Status();
    status.setId(rs.getInt("id"));
    status.setStatusName(rs.getString("status_name"));
    status.setCreatedAt(rs.getObject("created_at", LocalDateTime.class));
    status.setUpdatedAt(rs.getObject("updated_at", LocalDateTime.class));
    return status;
  }
}
