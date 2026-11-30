package model;

import java.time.LocalDateTime;

import dto.response.StatusResponseDTO;

public class Status {

  private int id;
  private String statusName;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;

  public static StatusResponseDTO toDTO(Status status) {
    StatusResponseDTO dto = new StatusResponseDTO();
    dto.setId(status.getId());
    dto.setStatusName(status.getStatusName());
    dto.setCreatedAt(status.getCreatedAt());
    dto.setUpdatedAt(status.getUpdatedAt());
    return dto;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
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
