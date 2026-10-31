package dto.response;

import java.util.List;

public class MemberTasksDTO {

  private Integer userId;
  private String fullName;
  private List<TaskResponseDTO> todoTasks;
  private List<TaskResponseDTO> inProgressTasks;
  private List<TaskResponseDTO> doneTasks;

  public Integer getUserId() {
    return userId;
  }

  public void setUserId(Integer userId) {
    this.userId = userId;
  }

  public String getFullName() {
    return fullName;
  }

  public void setFullName(String fullName) {
    this.fullName = fullName;
  }

  public List<TaskResponseDTO> getTodoTasks() {
    return todoTasks;
  }

  public void setTodoTasks(List<TaskResponseDTO> todoTasks) {
    this.todoTasks = todoTasks;
  }

  public List<TaskResponseDTO> getInProgressTasks() {
    return inProgressTasks;
  }

  public void setInProgressTasks(List<TaskResponseDTO> inProgressTasks) {
    this.inProgressTasks = inProgressTasks;
  }

  public List<TaskResponseDTO> getDoneTasks() {
    return doneTasks;
  }

  public void setDoneTasks(List<TaskResponseDTO> doneTasks) {
    this.doneTasks = doneTasks;
  }

}
