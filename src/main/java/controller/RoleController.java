package controller;

import java.io.IOException;
import java.util.Collections;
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
import exceptions.ValidationException;
import helpers.Navigator;
import helpers.Parse;
import helpers.Util;
import service.RoleService;

@WebServlet(name = "Role Controller", urlPatterns = { "/roles", "/roles/*" })
public class RoleController extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private final RoleService roleService;

	private static final String VIEW_LIST = "/views/role-table.jsp";
	private static final String VIEW_FORM = "/views/role-add.jsp";

	public RoleController() {
		this.roleService = new RoleService();
	}

	// GET ------------------------------------------------------------------
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String[] segments = Util.pathSegments(req);

		// List role page
		if (segments.length == 0) {
			req.setAttribute("roles", roleService.getAll());
			Navigator.forward(req, resp, VIEW_LIST);
			return;
		}

		// Form create new role
		if (segments.length == 1 && "add".equals(segments[0])) {
			renderForm(req, resp, null, "", "", Collections.emptyMap());
			return;
		}

		// Form edit role
		if (segments.length == 2 && "edit".equals(segments[1])) {
			Integer id = Parse.integer(segments[0]);

			if (id != null) {
				RoleResponseDTO role = roleService.findById(id);
				if (role == null) {
					Navigator.notFound(resp);
					return;
				}

				renderForm(req, resp, id, role.getName(), role.getDescription(), Collections.emptyMap());

				return;
			}
		}

		Navigator.notFound(resp);
	}

	// POST ------------------------------------------------------------------
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");

		String[] segments = Util.pathSegments(req);

		// Handle create new role
		if (segments.length == 1 && "add".equals(segments[0])) {
			String name = req.getParameter("name");
			String description = req.getParameter("description");

			try {
				CreateRoleDTO createRoleDTO = new CreateRoleDTO();
				createRoleDTO.setName(name);
				createRoleDTO.setDescription(description);

				roleService.create(createRoleDTO);
				Navigator.redirect(req, resp, "/roles");
			} catch (ValidationException e) {
				renderForm(req, resp, null, name, description, e.getErrors());
			}

			return;
		}

		// Handle edit or delete role
		if (segments.length == 2) {
			Integer id = Parse.integer(segments[0]);

			if (id != null && "edit".equals(segments[1])) {
				String name = req.getParameter("name");
				String description = req.getParameter("description");

				try {
					UpdateRoleDTO updateRoleDTO = new UpdateRoleDTO();
					updateRoleDTO.setName(name);
					updateRoleDTO.setDescription(description);
					updateRoleDTO.setId(id);

					String errorMessage = roleService.update(updateRoleDTO);
					System.out.println(errorMessage);
					Navigator.redirect(req, resp, "/roles");
				} catch (ValidationException e) {
					renderForm(req, resp, id, name, description, e.getErrors());
				} catch (NoSuchElementException e) {
					Navigator.notFound(resp);
				}
				return;
			}

			if (id != null && "delete".equals(segments[1])) {
				boolean isSuccess = roleService.delete(id);
				if (isSuccess) {
					Navigator.redirect(req, resp, "/roles");
				} else {
					Navigator.notFound(resp);
				}
				return;
			}

			return;
		}

		Navigator.notFound(resp);
	}

	// helpers ------------------------------------------------------------------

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
