package service;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import dto.request.TaskFormDTO;
import dto.response.TaskResponseDTO;
import helpers.Validate;
import model.Task;
import repository.ProjectRepository;
import repository.StatusRepository;
import repository.TaskRepository;
import repository.UserRepository;

public class TaskService {

  private static final int NAME_MAX_LENGTH = 100;

  private final TaskRepository taskRepository;
  private final ProjectRepository projectRepository;
  private final UserRepository userRepository;
  private final StatusRepository statusRepository;

  public TaskService() {
    this.taskRepository = new TaskRepository();
    this.projectRepository = new ProjectRepository();
    this.userRepository = new UserRepository();
    this.statusRepository = new StatusRepository();
  }

  public List<TaskResponseDTO> getAll() {
    return taskRepository
        .findAll()
        .stream()
        .map(Task::toDTO)
        .toList();
  }

  public TaskResponseDTO findById(int id) {
    return Task.toDTO(getOrThrow(id));
  }

  public boolean create(TaskFormDTO dto) {
    return taskRepository.save(validateAndBuild(dto));
  }

  public boolean update(int id, TaskFormDTO dto) {
    getOrThrow(id);

    Task task = validateAndBuild(dto);
    task.setId(id);

    return taskRepository.update(task);
  }

  public boolean delete(int id) {
    return taskRepository.deleteById(id);
  }

  public static List<TaskResponseDTO> filterByStatus(List<TaskResponseDTO> tasks, int statusId) {
    return tasks
        .stream()
        .filter(task -> task.getStatusId() == statusId)
        .toList();
  }

  // helpers ------------------------------------------------------------------

  private Task validateAndBuild(TaskFormDTO dto) {
    Map<String, String> errors = new LinkedHashMap<>();

    String name = Validate.requiredString(errors, "taskName", "Tên công việc", dto.getTaskName(),
        NAME_MAX_LENGTH);
    LocalDate startDate = Validate.requiredDate(errors, "startDate", "Ngày bắt đầu", dto.getStartDate());
    LocalDate endDate = Validate.requiredDate(errors, "endDate", "Ngày kết thúc", dto.getEndDate());
    Integer projectId = Validate.requiredInteger(errors, "projectId", "Dự án", dto.getProjectId(), 1,
        Integer.MAX_VALUE);
    Integer userId = Validate.optionalInteger(errors, "userId", "Người phụ trách", dto.getUserId(), 1,
        Integer.MAX_VALUE);
    Integer statusId = Validate.requiredInteger(errors, "statusId", "Trạng thái", dto.getStatusId(), 1,
        Integer.MAX_VALUE);

    if (startDate != null && endDate != null && endDate.isBefore(startDate)) {
      Validate.reject(errors, "endDate", "Ngày kết thúc phải sau hoặc bằng ngày bắt đầu");
    }
    if (projectId != null && projectRepository.findById(projectId).isEmpty()) {
      Validate.reject(errors, "projectId", "Dự án không tồn tại");
    }
    if (userId != null && userRepository.findById(userId).isEmpty()) {
      Validate.reject(errors, "userId", "Người phụ trách không tồn tại");
    }
    if (statusId != null && statusRepository.findById(statusId).isEmpty()) {
      Validate.reject(errors, "statusId", "Trạng thái không tồn tại");
    }
    Validate.throwIfAny(errors);

    Task task = new Task();
    task.setTaskName(name);
    task.setStartDate(startDate);
    task.setEndDate(endDate);
    task.setProjectId(projectId);
    task.setUserId(userId);
    task.setStatusId(statusId);

    return task;
  }

  private Task getOrThrow(int id) {
    return taskRepository
        .findById(id)
        .orElseThrow(() -> new NoSuchElementException("Không tìm thấy công việc với id = " + id));
  }
}
