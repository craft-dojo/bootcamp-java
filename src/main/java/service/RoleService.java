package service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import dto.request.CreateRoleDTO;
import dto.request.UpdateRoleDTO;
import dto.response.RoleResponseDTO;
import helpers.Validate;
import model.Role;
import repository.RoleRepository;

public class RoleService {

  private static final int ROLE_NAME_MAX_LENGTH = 50;
  private static final int DESCRIPTION_MAX_LENGTH = 255;

  private final RoleRepository roleRepository;

  public RoleService() {
    this.roleRepository = new RoleRepository();
  }

  public List<RoleResponseDTO> getAll() {
    return roleRepository
        .findAll()
        .stream()
        .map(Role::toDTO)
        .toList();
  }

  public RoleResponseDTO findById(int id) {
    Role role = roleRepository
        .findById(id)
        .orElseThrow(() -> new NoSuchElementException("Không tìm thấy quyền với id = " + id));

    return Role.toDTO(role);
  }

  public boolean create(CreateRoleDTO dto) {
    Map<String, String> errors = new LinkedHashMap<>();

    String name = Validate.requiredString(errors, "name", "Tên quyền", dto.getName(), ROLE_NAME_MAX_LENGTH);
    String description = Validate.optionalString(errors, "description", "Mô tả", dto.getDescription(),
        DESCRIPTION_MAX_LENGTH);

    if (name != null && roleRepository.findByName(name).isPresent()) {
      Validate.reject(errors, "name", "Tên quyền đã tồn tại");
    }
    Validate.throwIfAny(errors);

    Role role = new Role();
    role.setName(name);
    role.setDescription(description);

    return roleRepository.save(role);
  }

  public boolean update(UpdateRoleDTO dto) {
    Role role = roleRepository
        .findById(dto.getId())
        .orElseThrow(() -> new NoSuchElementException("Không tìm thấy quyền với id = " + dto.getId()));

    Map<String, String> errors = new LinkedHashMap<>();
    String name = Validate.requiredString(errors, "name", "Tên quyền", dto.getName(), ROLE_NAME_MAX_LENGTH);
    String description = Validate.optionalString(errors, "description", "Mô tả", dto.getDescription(),
        DESCRIPTION_MAX_LENGTH);

    if (name != null) {
      roleRepository
          .findByName(name)
          .filter(other -> other.getId() != role.getId())
          .ifPresent(exiting -> Validate.reject(errors, "name", "Tên quyền đã tồn tại"));
    }
    Validate.throwIfAny(errors);

    role.setName(name);
    role.setDescription(description);

    return roleRepository.update(role);
  }

  public boolean delete(int id) {
    return roleRepository.deleteById(id);
  }

  // helper -------------------------------------------------------------------

}
