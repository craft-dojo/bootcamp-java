package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "Home Controller", urlPatterns = { "", "/404", "/blank" })
public class HomeController extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String path = req.getServletPath();
		String urlDirect;

		switch (path) {
			case "": {
				urlDirect = "/views/index.jsp";
				break;
			}
			case "/404": {
				urlDirect = "/views/404.jsp";
				break;
			}
			case "/blank": {
				urlDirect = "/views/blank.jsp";
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + path);
		}

		req.getRequestDispatcher(urlDirect).forward(req, resp);
	}

}
