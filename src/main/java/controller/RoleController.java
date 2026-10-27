package controller;

import java.io.IOException;
import java.util.Map;
import java.util.NoSuchElementException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dto.request.CreateRoleDTO;
import dto.request.UpdateRoleDTO;
import dto.response.RoleResponseDTO;
import exceptions.BadRequestException;
import exceptions.ValidationException;
import helpers.Navigator;
import helpers.Parse;
import helpers.Util;
import service.RoleService;

@WebServlet(name = "Role Controller", urlPatterns = { "/roles", "/roles/*" })
public class RoleController extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private static final String VIEW_LIST = "/views/role-table.jsp";
	private static final String VIEW_FORM = "/views/role-add.jsp";

	private final RoleService roleService;

	public RoleController() {
		this.roleService = new RoleService();
	}

	// GET ------------------------------------------------------------------
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String[] segments = Util.pathSegments(req);

		try {
			// GET /roles - Danh sách quyền - role-table.jsp
			if (segments.length == 0) {
				req.setAttribute("roles", roleService.getAll());
				Navigator.forward(req, resp, VIEW_LIST);
				return;
			}

			// GET /roles/add - Form thêm quyền mới - role-add.jsp
			if (segments.length == 1 && "add".equals(segments[0])) {
				renderForm(req, resp, null, "", "", Map.of());
				return;
			}

			// GET /roles/{id}/edit - Form chỉnh sửa quyền - role-add.jsp
			if (segments.length == 2 && "edit".equals(segments[1])) {
				Integer id = Parse.integer(segments[0]);

				RoleResponseDTO role = roleService.findById(id);
				renderForm(req, resp, role.getId(), role.getName(), role.getDescription(), Map.of());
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

		String[] segments = Util.pathSegments(req);

		try {
			// POST /roles/add - Thêm quyền mới
			if (segments.length == 1 && "add".equals(segments[0])) {
				handleCreate(req, resp);
				return;
			}

			Integer id = Parse.integer(segments[0]);

			// POST /roles/{id}/edit - Cập nhật thông tin của quyền
			if (segments.length == 2 && "edit".equals(segments[1])) {
				handleUpdate(req, resp, id);
				return;
			}

			// POST /roles/{id}/delete - Xóa quyền
			if (segments.length == 2 && "delete".equals(segments[1])) {
				roleService.delete(id);
				Navigator.redirect(req, resp, "/roles");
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
		String name = req.getParameter("name");
		String description = req.getParameter("description");

		CreateRoleDTO dto = new CreateRoleDTO();
		dto.setName(name);
		dto.setDescription(description);

		try {
			roleService.create(dto);
			Navigator.redirect(req, resp, "/roles");
		} catch (ValidationException e) {
			renderForm(req, resp, null, name, description, e.getErrors());
		}
	}

	private void handleUpdate(HttpServletRequest req, HttpServletResponse resp, int id)
			throws ServletException, IOException {
		String name = req.getParameter("name");
		String description = req.getParameter("description");

		UpdateRoleDTO dto = new UpdateRoleDTO();
		dto.setName(name);
		dto.setDescription(description);
		dto.setId(id);

		try {
			roleService.update(dto);
			Navigator.redirect(req, resp, "/roles");
		} catch (ValidationException e) {
			renderForm(req, resp, id, name, description, e.getErrors());
		}
	}

	private void renderForm(HttpServletRequest req, HttpServletResponse resp, Integer id, String name, String description,
			Map<String, String> errors) throws ServletException, IOException {
		if (id != null) {
			req.setAttribute("id", id);
		}

		req.setAttribute("name", name);
		req.setAttribute("description", description);
		req.setAttribute("errors", errors);

		Navigator.forward(req, resp, VIEW_FORM);
	}

}
