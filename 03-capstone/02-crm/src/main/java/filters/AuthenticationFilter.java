package filters;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import helpers.Navigator;

@WebFilter("/*")
public class AuthenticationFilter implements Filter {

  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
      throws IOException, ServletException {

    HttpServletRequest req = (HttpServletRequest) request;
    HttpServletResponse resp = (HttpServletResponse) response;

    String path = req.getRequestURI().substring(req.getContextPath().length());
    boolean isPublic = path.startsWith("/assets/") || path.equals("/auth/login");

    HttpSession session = req.getSession(false);

    boolean loggedIn = session != null && session.getAttribute("currentUser") != null;

    if (isPublic || loggedIn) {
      chain.doFilter(request, response);
      return;
    }

    // resp.sendRedirect(req.getContextPath() + "/auth/login");
    Navigator.redirect(req, resp, "/auth/login");

  }

}
