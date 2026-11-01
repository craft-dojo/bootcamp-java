package controller;

import java.io.IOException;
import java.util.NoSuchElementException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dto.request.LoginFormDTO;
import exceptions.BadRequestException;
import exceptions.ValidationException;
import helpers.FormState;
import helpers.Navigator;
import helpers.Util;
import model.User;
import service.AuthService;

@WebServlet(name = "Auth Controller", urlPatterns = { "/auth", "/auth/*" })
public class AuthController extends HttpServlet {

  private static final long serialVersionUID = 1L;
  private static final String VIEW_LOGIN = "/views/login.jsp";

  private AuthService authService;

  public AuthController() {
    authService = new AuthService();
  }

  // GET ------------------------------------------------------------------
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String[] segments = Util.pathSegments(req);
    HttpSession session = req.getSession(false);

    try {
      // GET /auth/login - Đăng nhập - login.jsp
      if (segments.length == 1 && "login".equals(segments[0])) {

        if (session != null && session.getAttribute("currentUser") != null) {
          Navigator.redirect(req, resp, "/");
        } else {
          Navigator.forward(req, resp, VIEW_LOGIN);
        }
        return;
      }

      // GET /auth/lout - Đăng xuất
      if (segments.length == 1 && "logout".equals(segments[0])) {
        if (session != null) {
          session.invalidate();
        }
        Navigator.redirect(req, resp, "/");

        return;
      }

      Navigator.notFound(resp);
    } catch (BadRequestException e) {
      Navigator.badRequest(resp);
    } catch (NoSuchElementException e) {
      Navigator.notFound(resp);
    }
  }

  // POST ------------------------------------------------------------------
  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setCharacterEncoding("UTF-8");
    String[] seg = Util.pathSegments(req);

    try {
      // POST /auth/login - Đăng nhập
      if (seg.length == 1 && "login".equals(seg[0])) {
        handleLogin(req, resp);
        return;
      }

      Navigator.notFound(resp);
    } catch (BadRequestException e) {
      Navigator.badRequest(resp);
    } catch (NoSuchElementException e) {
      Navigator.notFound(resp);
    }
  }

  // helpers ------------------------------------------------------------------

  private void handleLogin(HttpServletRequest req, HttpServletResponse resp)
      throws ServletException, IOException {
    LoginFormDTO dto = new LoginFormDTO();
    dto.setEmail(req.getParameter("email"));
    dto.setPassword(req.getParameter("password"));

    try {
      User user = authService.login(dto);
      req.getSession(true);
      req.changeSessionId();
      HttpSession session = req.getSession();
      session.setAttribute("currentUser", user);
      session.setMaxInactiveInterval(30 * 60);
      Navigator.redirect(req, resp, "/");

    } catch (ValidationException e) {
      renderForm(req, resp, FormState.forCreate(dto).withErrors(e.getErrors()));
    }
  }

  private void renderForm(HttpServletRequest req, HttpServletResponse resp, FormState<LoginFormDTO> form)
      throws ServletException, IOException {
    req.setAttribute("form", form);
    Navigator.forward(req, resp, VIEW_LOGIN);
  }
}
