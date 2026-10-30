package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import dto.response.TaskResponseDTO;

public class Task {

  private int id;
  private String taskName;
  private LocalDate startDate;
  private LocalDate endDate;
  private int projectId;
  private String projectName;
  private Integer userId;
  private String userFirstName;
  private String userLastName;
  private int statusId;
  private String statusName;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;

  public static TaskResponseDTO toDTO(Task task) {
    TaskResponseDTO dto = new TaskResponseDTO();
    Integer userId = task.getUserId();

    dto.setId(task.getId());
    dto.setTaskName(task.getTaskName());
    dto.setStartDate(task.getStartDate());
    dto.setEndDate(task.getEndDate());
    dto.setProjectId(task.getProjectId());
    dto.setProjectName(task.getProjectName());
    dto.setUserId(userId);
    dto.setUserFullName(userId == null ? null : task.getUserFirstName() + " " + task.getUserLastName());
    dto.setStatusId(task.getStatusId());
    dto.setStatusName(task.getStatusName());
    dto.setCreatedAt(task.getCreatedAt());
    dto.setUpdatedAt(task.getUpdatedAt());
    return dto;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getTaskName() {
    return taskName;
  }

  public void setTaskName(String taskName) {
    this.taskName = taskName;
  }

  public LocalDate getStartDate() {
    return startDate;
  }

  public void setStartDate(LocalDate startDate) {
    this.startDate = startDate;
  }

  public LocalDate getEndDate() {
    return endDate;
  }

  public void setEndDate(LocalDate endDate) {
    this.endDate = endDate;
  }

  public int getProjectId() {
    return projectId;
  }

  public void setProjectId(int projectId) {
    this.projectId = projectId;
  }

  public String getProjectName() {
    return projectName;
  }

  public void setProjectName(String projectName) {
    this.projectName = projectName;
  }

  public Integer getUserId() {
    return userId;
  }

  public void setUserId(Integer userId) {
    this.userId = userId;
  }

  public String getUserFirstName() {
    return userFirstName;
  }

  public void setUserFirstName(String userFirstName) {
    this.userFirstName = userFirstName;
  }

  public String getUserLastName() {
    return userLastName;
  }

  public void setUserLastName(String userLastName) {
    this.userLastName = userLastName;
  }

  public int getStatusId() {
    return statusId;
  }

  public void setStatusId(int statusId) {
    this.statusId = statusId;
  }

  public String getStatusName() {
    return statusName;
  }

  public void setStatusName(String statusName) {
    this.statusName = statusName;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public LocalDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }

}
