package dto.response;

import java.util.List;

public class ProjectDetailsDTO {

  private ProjectResponseDTO project;
  private List<MemberTasksDTO> members;
  private int todoPercent;
  private int inProgressPercent;
  private int donePercent;

  public ProjectResponseDTO getProject() {
    return project;
  }

  public void setProject(ProjectResponseDTO project) {
    this.project = project;
  }

  public List<MemberTasksDTO> getMembers() {
    return members;
  }

  public void setMembers(List<MemberTasksDTO> members) {
    this.members = members;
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
