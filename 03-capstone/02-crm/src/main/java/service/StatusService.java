package service;

import java.util.List;

import dto.response.StatusResponseDTO;
import model.Status;
import repository.StatusRepository;

public class StatusService {
  private final StatusRepository statusRepository;

  public StatusService() {
    this.statusRepository = new StatusRepository();
  }

  public List<StatusResponseDTO> getAll() {
    return statusRepository
        .findAll()
        .stream()
        .map(Status::toDTO)
        .toList();
  }

}
