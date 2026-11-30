package helpers;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public final class Navigator {

  public static void forward(HttpServletRequest req, HttpServletResponse resp, String view)
      throws ServletException, IOException {
    req.getRequestDispatcher(view).forward(req, resp);
  }

  public static void redirect(HttpServletRequest req, HttpServletResponse resp, String path) throws IOException {
    if (path == null
        || !path.startsWith("/")
        || path.startsWith("//")
        || path.contains("\\")) {
      throw new IllegalArgumentException("Redirect path phải bắt đầu bằng một dấu '/': " + path);
    }
    resp.sendRedirect(resp.encodeRedirectURL(req.getContextPath() + path));
  }

  public static void notFound(HttpServletResponse resp) throws IOException {
    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
  }

  public static void forbidden(HttpServletResponse resp) throws IOException {
    resp.sendError(HttpServletResponse.SC_FORBIDDEN);
  }

  public static void badRequest(HttpServletResponse resp) throws IOException {
    resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
  }

}
