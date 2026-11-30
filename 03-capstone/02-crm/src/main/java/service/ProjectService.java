package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import dto.request.ProjectFormDTO;
import dto.response.MemberTasksDTO;
import dto.response.ProjectDetailsDTO;
import dto.response.ProjectResponseDTO;
import dto.response.TaskResponseDTO;
import helpers.Util;
import helpers.Validate;
import model.Project;
import model.StatusId;
import model.Task;
import repository.ProjectRepository;
import repository.StatusRepository;
import repository.TaskRepository;

public class ProjectService {

  private static final int NAME_MAX_LENGTH = 100;

  private final ProjectRepository projectRepository;
  private final StatusRepository statusRepository;
  private final TaskRepository taskRepository;

  public ProjectService() {
    this.projectRepository = new ProjectRepository();
    this.statusRepository = new StatusRepository();
    this.taskRepository = new TaskRepository();
  }

  public List<ProjectResponseDTO> getAll() {
    return projectRepository
        .findAll()
        .stream()
        .map(Project::toDTO)
        .toList();
  }

  public ProjectDetailsDTO getDetails(int id) {
    ProjectResponseDTO project = findById(id);
    List<TaskResponseDTO> tasks = taskRepository
        .findByProjectId(id)
        .stream()
        .map(Task::toDTO)
        .toList();

    Map<Integer, List<TaskResponseDTO>> tasksByUser = new LinkedHashMap<>();
    for (TaskResponseDTO task : tasks) {
      tasksByUser.computeIfAbsent(task.getUserId(), key -> new ArrayList<>()).add(task);
    }

    List<MemberTasksDTO> members = new ArrayList<>();
    tasksByUser.forEach((userId, userTasks) -> {
      if (userId != null) {
        members.add(toMember(userId, userTasks));
      }
    });

    if (tasksByUser.containsKey(null)) {
      members.add(toMember(null, tasksByUser.get(null)));
    }

    int total = tasks.size();
    ProjectDetailsDTO projectDetailsDTO = new ProjectDetailsDTO();

    projectDetailsDTO.setProject(project);
    projectDetailsDTO.setMembers(members);
    projectDetailsDTO.setTodoPercent(Util.percent(TaskService.filterByStatus(tasks, StatusId.TODO).size(), total));
    projectDetailsDTO
        .setInProgressPercent(Util.percent(TaskService.filterByStatus(tasks, StatusId.IN_PROGRESS).size(), total));
    projectDetailsDTO.setDonePercent(Util.percent(TaskService.filterByStatus(tasks, StatusId.DONE).size(), total));

    return projectDetailsDTO;

  }

  public ProjectResponseDTO findById(int id) {
    return Project.toDTO(getOrThrow(id));
  }

  public boolean create(ProjectFormDTO dto) {
    return projectRepository.save(validateAndBuild(dto));
  }

  public boolean update(int id, ProjectFormDTO dto) {
    getOrThrow(id);

    Project project = validateAndBuild(dto);
    project.setId(id);

    return projectRepository.update(project);
  }

  public boolean delete(int id) {
    return projectRepository.deleteById(id);
  }

  // helpers ------------------------------------------------------------------

  private static MemberTasksDTO toMember(Integer userId, List<TaskResponseDTO> tasks) {
    MemberTasksDTO memberTasksDTO = new MemberTasksDTO();

    memberTasksDTO.setUserId(userId);
    memberTasksDTO.setFullName(tasks.get(0).getUserFullName());
    memberTasksDTO.setDoneTasks(TaskService.filterByStatus(tasks, StatusId.DONE));
    memberTasksDTO.setTodoTasks(TaskService.filterByStatus(tasks, StatusId.TODO));
    memberTasksDTO.setInProgressTasks(TaskService.filterByStatus(tasks, StatusId.IN_PROGRESS));

    return memberTasksDTO;
  }

  private Project validateAndBuild(ProjectFormDTO dto) {
    Map<String, String> errors = new LinkedHashMap<>();

    String name = Validate.requiredString(errors, "projectName", "Tên dự án", dto.getProjectName(),
        NAME_MAX_LENGTH);
    LocalDate startDate = Validate.requiredDate(errors, "startDate", "Ngày bắt đầu", dto.getStartDate());
    LocalDate endDate = Validate.requiredDate(errors, "endDate", "Ngày kết thúc", dto.getEndDate());
    Integer statusId = Validate.requiredInteger(errors, "statusId", "Trạng thái", dto.getStatusId(), 1,
        Integer.MAX_VALUE);

    if (startDate != null && endDate != null && endDate.isBefore(startDate)) {
      Validate.reject(errors, "endDate", "Ngày kết thúc phải sau hoặc bằng ngày bắt đầu");
    }
    if (statusId != null && statusRepository.findById(statusId).isEmpty()) {
      Validate.reject(errors, "statusId", "Trạng thái không tồn tại");
    }
    Validate.throwIfAny(errors);

    Project project = new Project();
    project.setProjectName(name);
    project.setStartDate(startDate);
    project.setEndDate(endDate);
    project.setStatusId(statusId);
    return project;
  }

  private Project getOrThrow(int id) {
    return projectRepository
        .findById(id)
        .orElseThrow(() -> new NoSuchElementException("Không tìm thấy dự án với id = " + id));
  }
}
