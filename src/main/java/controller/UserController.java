package controller;

import java.io.IOException;
import java.util.NoSuchElementException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dto.request.UserFormDTO;
import dto.response.UserResponseDTO;
import exceptions.BadRequestException;
import exceptions.ValidationException;
import helpers.FormState;
import helpers.Navigator;
import helpers.Parse;
import helpers.Util;
import service.RoleService;
import service.UserService;

@WebServlet(name = "User Controller", urlPatterns = { "/users", "/users/*" })
public class UserController extends HttpServlet {

  private static final long serialVersionUID = 1L;
  private static final String VIEW_LIST = "/views/user-table.jsp";
  private static final String VIEW_FORM = "/views/user-add.jsp";
  private static final String VIEW_DETAILS = "/views/user-details.jsp";

  private final UserService userService;
  private final RoleService roleService;

  public UserController() {
    this.userService = new UserService();
    this.roleService = new RoleService();
  }

  // GET ------------------------------------------------------------------
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String[] segments = Util.pathSegments(req);

    try {
      // GET /users - Danh sách người dùng - user-table.jsp
      if (segments.length == 0) {
        req.setAttribute("users", userService.getAll());
        Navigator.forward(req, resp, VIEW_LIST);
        return;
      }

      // GET /users/add - Form thêm người dùng mới - user-add.jsp
      if (segments.length == 1 && "add".equals(segments[0])) {
        renderForm(req, resp, FormState.forCreate(new UserFormDTO()));
        return;
      }

      // GET /users/{id}/edit - Form chỉnh sửa người dùng - user-add.jsp
      if (segments.length == 2 && "edit".equals(segments[1])) {
        Integer id = Parse.integer(segments[0]);
        UserResponseDTO user = userService.findById(id);

        renderForm(req, resp, FormState.forEdit(user.getId(), toForm(user)));
        return;
      }

      // GET /users/{id}/details - Trang thông tin chi tiết của user -
      // user-details.jsp
      if (segments.length == 2 && "details".equals(segments[1])) {
        Integer id = Parse.integer(segments[0]);
        req.setAttribute("details", userService.findDetails(id));
        Navigator.forward(req, resp, VIEW_DETAILS);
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
      // POST /users/add - Thêm mới người dùng
      if (seg.length == 1 && "add".equals(seg[0])) {
        handleCreate(req, resp);
        return;
      }

      // POST /users/{id}/edit - Cập nhật thông tin người dùng
      if (seg.length == 2 && "edit".equals(seg[1])) {
        handleUpdate(req, resp, Parse.integer(seg[0]));
        return;
      }

      // POST /users/{id}/delete - Xóa người dùng
      if (seg.length == 2 && "delete".equals(seg[1])) {
        userService.delete(Parse.integer(seg[0]));
        Navigator.redirect(req, resp, "/users");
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

  private void handleCreate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    UserFormDTO dto = readForm(req);

    try {
      userService.create(dto);
      Navigator.redirect(req, resp, "/users");
    } catch (ValidationException e) {
      renderForm(req, resp, FormState.forCreate(dto).withErrors(e.getErrors()));
    }
  }

  private void handleUpdate(HttpServletRequest req, HttpServletResponse resp, int id)
      throws ServletException, IOException {
    UserFormDTO dto = readForm(req);

    try {
      userService.update(id, dto);
      Navigator.redirect(req, resp, "/users");
    } catch (ValidationException e) {
      renderForm(req, resp, FormState.forEdit(id, dto).withErrors(e.getErrors()));
    }
  }

  private void renderForm(HttpServletRequest req, HttpServletResponse resp, FormState<UserFormDTO> form)
      throws ServletException, IOException {
    req.setAttribute("form", form);
    req.setAttribute("roles", roleService.getAll());

    Navigator.forward(req, resp, VIEW_FORM);
  }

  private static UserFormDTO toForm(UserResponseDTO user) {
    UserFormDTO dto = new UserFormDTO();
    dto.setFirstName(user.getFirstName());
    dto.setLastName(user.getLastName());
    dto.setEmail(user.getEmail());
    dto.setPhone(user.getPhone());
    dto.setRoleId(String.valueOf(user.getRoleId()));
    dto.setCountry(user.getCountry());
    return dto;
  }

  private static UserFormDTO readForm(HttpServletRequest req) {
    UserFormDTO dto = new UserFormDTO();
    dto.setFirstName(req.getParameter("firstName"));
    dto.setLastName(req.getParameter("lastName"));
    dto.setEmail(req.getParameter("email"));
    dto.setPassword(req.getParameter("password"));
    dto.setPhone(req.getParameter("phone"));
    dto.setRoleId(req.getParameter("roleId"));
    dto.setCountry(req.getParameter("country"));
    return dto;
  }

}
