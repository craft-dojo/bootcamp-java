package controller;

import java.io.IOException;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import helpers.Navigator;

@WebServlet(name = "Home Controller", urlPatterns = { "", "/404", "/blank" })
public class HomeController extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private static final Map<String, String> VIEWS = Map.of(
			"", "/views/index.jsp",
			"/404", "/views/404.jsp",
			"/blank", "/views/blank.jsp");

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String view = VIEWS.get(req.getServletPath());

		if (view == null) {
			Navigator.notFound(resp);
			return;
		}

		Navigator.forward(req, resp, view);
	}

}
