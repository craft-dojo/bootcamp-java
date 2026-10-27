package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dto.response.RoleResponseDTO;
import service.RoleService;

@WebServlet(name = "Role Controller", urlPatterns = "/roles/*")
public class RoleController extends HttpServlet {

	private final RoleService roleService;

	public RoleController() {
		this.roleService = new RoleService();
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String pathInfo = req.getPathInfo();
		String endpoint = (pathInfo == null || "/".equals(pathInfo)) ? "/" : pathInfo;

		switch (endpoint) {
			case "/":
				List<RoleResponseDTO> roles = roleService.getAll();

				req.setAttribute("roles", roles);
				req.getRequestDispatcher("/views/role-table.jsp").forward(req, resp);
				break;
			case "/create":
				req.getRequestDispatcher("/views/role-add.jsp").forward(req, resp);
				break;
			case "/edit":
				req.getRequestDispatcher("/views/role-table.jsp").forward(req, resp);
				break;
			default:
				throw new IllegalArgumentException("Unexpected value: " + pathInfo);
		}
	}
}
