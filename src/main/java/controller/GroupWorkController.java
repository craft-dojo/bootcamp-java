package controller;

import java.io.IOException;
import java.util.NoSuchElementException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dto.request.ProjectFormDTO;
import dto.response.ProjectResponseDTO;
import exceptions.BadRequestException;
import exceptions.ValidationException;
import helpers.FormState;
import helpers.Navigator;
import helpers.Parse;
import helpers.Util;
import service.ProjectService;
import service.StatusService;

@WebServlet(name = "Groupwork Controller", urlPatterns = { "/groupworks", "/groupworks/*" })
public class GroupWorkController extends HttpServlet {

  private static final long serialVersionUID = 1L;
  private static final String VIEW_LIST = "/views/groupwork.jsp";
  private static final String VIEW_FORM = "/views/groupwork-add.jsp";
  private static final String VIEW_DETAILS = "/views/groupwork-details.jsp";

  private final ProjectService projectService;
  private final StatusService statusService;

  public GroupWorkController() {
    this.projectService = new ProjectService();
    this.statusService = new StatusService();
  };

  // GET ------------------------------------------------------------------
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String[] segments = Util.pathSegments(req);

    try {
      // GET /groupworks
      if (segments.length == 0) {
        req.setAttribute("groupworks", projectService.getAll());
        Navigator.forward(req, resp, VIEW_LIST);
        return;
      }

      // GET /groupworks/add
      if (segments.length == 1 && "add".equals(segments[0])) {
        renderForm(req, resp, FormState.forCreate(new ProjectFormDTO()));
        return;
      }

      // GET /groupworks/{id}/edit
      if (segments.length == 2 && "edit".equals(segments[1])) {
        ProjectResponseDTO project = projectService.findById(Parse.integer(segments[0]));
        renderForm(req, resp, FormState.forEdit(project.getId(), toForm(project)));
        return;
      }

      // GET /groupworks/{id}/details
      if (segments.length == 2 && "details".equals(segments[1])) {
        req.setAttribute("details", projectService.getDetails(Parse.integer(segments[0])));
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
      // POST /groupworks/add
      if (seg.length == 1 && "add".equals(seg[0])) {
        handleCreate(req, resp);
        return;
      }

      // POST /groupworks/{id}/edit
      if (seg.length == 2 && "edit".equals(seg[1])) {
        handleUpdate(req, resp, Parse.integer(seg[0]));
        return;
      }

      // POST /groupworks/{id}/delete
      if (seg.length == 2 && "delete".equals(seg[1])) {
        projectService.delete(Parse.integer(seg[0]));
        Navigator.redirect(req, resp, "/groupworks");
        return;
      }

      Navigator.notFound(resp);

    } catch (BadRequestException e) {
      Navigator.badRequest(resp);
    } catch (NoSuchElementException e) {
      Navigator.notFound(resp);
    }
  }

  private void handleCreate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    ProjectFormDTO dto = readForm(req);

    try {
      projectService.create(dto);
      Navigator.redirect(req, resp, "/groupworks");
    } catch (ValidationException e) {
      renderForm(req, resp, FormState.forCreate(dto).withErrors(e.getErrors()));
    }
  }

  private void handleUpdate(HttpServletRequest req, HttpServletResponse resp, int id)
      throws ServletException, IOException {
    ProjectFormDTO dto = readForm(req);

    try {
      projectService.update(id, dto);
      Navigator.redirect(req, resp, "/groupworks");
    } catch (ValidationException e) {
      renderForm(req, resp, FormState.forEdit(id, dto).withErrors(e.getErrors()));
    }
  }

  private void renderForm(HttpServletRequest req, HttpServletResponse resp, FormState<ProjectFormDTO> form)
      throws ServletException, IOException {
    req.setAttribute("form", form);
    req.setAttribute("statuses", statusService.getAll());
    Navigator.forward(req, resp, VIEW_FORM);
  }

  private static ProjectFormDTO readForm(HttpServletRequest req) {
    ProjectFormDTO dto = new ProjectFormDTO();
    dto.setProjectName(req.getParameter("projectName"));
    dto.setStartDate(req.getParameter("startDate"));
    dto.setEndDate(req.getParameter("endDate"));
    dto.setStatusId(req.getParameter("statusId"));
    return dto;
  }

  private static ProjectFormDTO toForm(ProjectResponseDTO project) {
    ProjectFormDTO dto = new ProjectFormDTO();
    dto.setProjectName(project.getProjectName());
    dto.setStartDate(Util.isoDate(project.getStartDate()));
    dto.setEndDate(Util.isoDate(project.getEndDate()));
    dto.setStatusId(String.valueOf(project.getStatusId()));
    return dto;
  }
}
