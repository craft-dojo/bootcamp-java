package dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import helpers.Parse;

public class ProjectResponseDTO {

  private int id;
  private String projectName;
  private LocalDate startDate;
  private LocalDate endDate;
  private int statusId;
  private String statusName;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;

  private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern(Parse.DATE_PATTERN);

  public String getStartDateText() {
    return startDate == null ? "" : startDate.format(DATE_FORMAT);
  }

  public String getEndDateText() {
    return endDate == null ? "" : endDate.format(DATE_FORMAT);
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
