package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import dto.response.ProjectResponseDTO;

public class Project {

  private int id;
  private String projectName;
  private LocalDate startDate;
  private LocalDate endDate;
  private int statusId;
  private String statusName;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;

  public static ProjectResponseDTO toDTO(Project project) {
    ProjectResponseDTO dto = new ProjectResponseDTO();
    dto.setId(project.getId());
    dto.setProjectName(project.getProjectName());
    dto.setStartDate(project.getStartDate());
    dto.setEndDate(project.getEndDate());
    dto.setStatusId(project.getStatusId());
    dto.setStatusName(project.getStatusName());
    dto.setCreatedAt(project.getCreatedAt());
    dto.setUpdatedAt(project.getUpdatedAt());
    return dto;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getProjectName() {
    return projectName;
  }

  public void setProjectName(String projectName) {
    this.projectName = projectName;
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
