package service;

import java.util.List;

import dto.response.RoleResponseDTO;
import model.Role;
import repository.RoleRepository;

public class RoleService {

  private final RoleRepository roleRepository;

  public RoleService() {
    this.roleRepository = new RoleRepository();
  }

  public List<RoleResponseDTO> getAll() {
    return roleRepository
        .findAll()
        .stream()
        .map(role -> RoleService.toDTO(role))
        .toList();
  }

  private static RoleResponseDTO toDTO(Role role) {
    RoleResponseDTO roleRes = new RoleResponseDTO();
    roleRes.setId(role.getId());
    roleRes.setName(role.getName());
    roleRes.setDescription(role.getDescription());
    roleRes.setCreatedAt(role.getCreatedAt());

    return roleRes;
  }
}
