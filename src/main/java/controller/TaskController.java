package controller;

import java.io.IOException;
import java.util.NoSuchElementException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dto.request.TaskFormDTO;
import dto.response.TaskResponseDTO;
import exceptions.BadRequestException;
import exceptions.ValidationException;
import helpers.FormState;
import helpers.Navigator;
import helpers.Parse;
import helpers.Util;
import service.ProjectService;
import service.StatusService;
import service.TaskService;
import service.UserService;

@WebServlet(name = "Task Controller", urlPatterns = { "/tasks", "/tasks/*" })
public class TaskController extends HttpServlet {

  private static final long serialVersionUID = 1L;
  private static final String VIEW_LIST = "/views/task.jsp";
  private static final String VIEW_FORM = "/views/task-add.jsp";

  private final TaskService taskService;
  private final ProjectService projectService;
  private final UserService userService;
  private final StatusService statusService;

  public TaskController() {
    this.taskService = new TaskService();
    this.projectService = new ProjectService();
    this.userService = new UserService();
    this.statusService = new StatusService();
  }

  // GET ------------------------------------------------------------------
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String[] segments = Util.pathSegments(req);

    try {
      // GET /tasks - Danh sách tasks - task.jsp
      if (segments.length == 0) {
        req.setAttribute("tasks", taskService.getAll());
        Navigator.forward(req, resp, VIEW_LIST);
        return;
      }

      // GET /tasks/add - Form thêm task mới - tasks-add.jsp
      if (segments.length == 1 && "add".equals(segments[0])) {
        renderForm(req, resp, FormState.forCreate(new TaskFormDTO()));
        return;
      }

      // GET /tasks/{id}/edit - Form chỉnh sửa người dùng - tasks-add.jsp
      if (segments.length == 2 && "edit".equals(segments[1])) {
        Integer id = Parse.integer(segments[0]);
        TaskResponseDTO task = taskService.findById(id);

        renderForm(req, resp, FormState.forEdit(task.getId(), toForm(task)));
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
      // POST /tasks/add
      if (segments.length == 1 && "add".equals(segments[0])) {
        handleCreate(req, resp);
        return;
      }

      // POST /tasks/{id}/edit
      if (segments.length == 2 && "edit".equals(segments[1])) {
        handleUpdate(req, resp, Parse.integer(segments[0]));
        return;
      }

      // POST /tasks/{id}/delete
      if (segments.length == 2 && "delete".equals(segments[1])) {
        taskService.delete(Parse.integer(segments[0]));
        Navigator.redirect(req, resp, "/tasks");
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
    TaskFormDTO dto = readForm(req);

    try {
      taskService.create(dto);
      Navigator.redirect(req, resp, "/tasks");
    } catch (ValidationException e) {
      renderForm(req, resp, FormState.forCreate(dto).withErrors(e.getErrors()));
    }
  }

  private void handleUpdate(HttpServletRequest req, HttpServletResponse resp, int id)
      throws ServletException, IOException {
    TaskFormDTO dto = readForm(req);

    try {
      taskService.update(id, dto);
      Navigator.redirect(req, resp, "/tasks");
    } catch (ValidationException e) {
      renderForm(req, resp, FormState.forEdit(id, dto).withErrors(e.getErrors()));
    }
  }

  private void renderForm(HttpServletRequest req, HttpServletResponse resp, FormState<TaskFormDTO> form)
      throws ServletException, IOException {
    req.setAttribute("form", form);
    req.setAttribute("projects", projectService.getAll());
    req.setAttribute("users", userService.getAll());
    req.setAttribute("statuses", statusService.getAll());

    Navigator.forward(req, resp, VIEW_FORM);
  }

  private static TaskFormDTO readForm(HttpServletRequest req) {
    TaskFormDTO dto = new TaskFormDTO();
    dto.setTaskName(req.getParameter("taskName"));
    dto.setStartDate(req.getParameter("startDate"));
    dto.setEndDate(req.getParameter("endDate"));
    dto.setProjectId(req.getParameter("projectId"));
    dto.setUserId(req.getParameter("userId"));
    dto.setStatusId(req.getParameter("statusId"));
    return dto;
  }

  private static TaskFormDTO toForm(TaskResponseDTO task) {
    TaskFormDTO dto = new TaskFormDTO();
    dto.setTaskName(task.getTaskName());
    dto.setStartDate(Util.isoDate(task.getStartDate()));
    dto.setEndDate(Util.isoDate(task.getEndDate()));
    dto.setProjectId(String.valueOf(task.getProjectId()));
    dto.setUserId(task.getUserId() == null ? "" : String.valueOf(task.getUserId()));
    dto.setStatusId(String.valueOf(task.getStatusId()));
    return dto;
  }
}
