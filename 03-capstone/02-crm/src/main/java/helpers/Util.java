package helpers;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;

import javax.servlet.http.HttpServletRequest;

public class Util {

  public static String[] pathSegments(HttpServletRequest req) {
    String pathInfo = req.getPathInfo();

    if (pathInfo == null || pathInfo.equals("/")) {
      return new String[0];
    }

    return pathInfo.substring(1).split("/");
  }

  public static LocalDate localDate(ResultSet rs, String column) throws SQLException {
    Date date = rs.getDate(column);
    return date == null ? null : date.toLocalDate();
  }

  public static int percent(int count, int total) {
    return total == 0 ? 0 : (int) Math.round(count * 100.0 / total);
  }

  public static String isoDate(LocalDate date) {
    return date == null ? "" : date.toString();
  }

  public static Integer nullableInt(ResultSet rs, String column) throws SQLException {
    int value = rs.getInt(column);
    return rs.wasNull() ? null : value;
  }

  public static void setNullableInt(PreparedStatement pre, int index, Integer value) throws SQLException {
    if (value == null) {
      pre.setNull(index, Types.INTEGER);
    } else {
      pre.setInt(index, value);
    }
  }

}
