package dto.response;

import java.util.ArrayList;
import java.util.List;

public class UserDetailsDTO {

  private UserResponseDTO user = new UserResponseDTO();
  private List<TaskResponseDTO> todoTasks = new ArrayList<>();
  private List<TaskResponseDTO> inProgressTasks = new ArrayList<>();
  private List<TaskResponseDTO> doneTasks = new ArrayList<>();
  private int todoPercent = 0;
  private int inProgressPercent = 0;
  private int donePercent = 0;

  public UserResponseDTO getUser() {
    return user;
  }

  public void setUser(UserResponseDTO user) {
    this.user = user;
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

  public int getTodoPercent() {
    return todoPercent;
  }

  public void setTodoPercent(int todoPercent) {
    this.todoPercent = todoPercent;
  }

  public int getInProgressPercent() {
    return inProgressPercent;
  }

  public void setInProgressPercent(int inProgressPercent) {
    this.inProgressPercent = inProgressPercent;
  }

  public int getDonePercent() {
    return donePercent;
  }

  public void setDonePercent(int donePercent) {
    this.donePercent = donePercent;
  }

}
