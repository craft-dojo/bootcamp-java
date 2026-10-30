package service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import dto.request.RoleFormDTO;
import dto.response.RoleResponseDTO;
import helpers.Validate;
import model.Role;
import repository.RoleRepository;

public class RoleService {

  private static final int ROLE_NAME_MAX_LENGTH = 20;
  private static final int DESCRIPTION_MAX_LENGTH = 100;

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
    return Role.toDTO(getOrThrow(id));
  }

  public boolean create(RoleFormDTO dto) {
    Role role = validateAndBuild(dto, null);

    return roleRepository.save(role);
  }

  public boolean update(int id, RoleFormDTO dto) {
    getOrThrow(id);

    Role role = validateAndBuild(dto, id);
    role.setId(id);

    return roleRepository.update(role);
  }

  public boolean delete(int id) {
    return roleRepository.deleteById(id);
  }

  // helper -------------------------------------------------------------------

  private Role validateAndBuild(RoleFormDTO dto, Integer currentId) {
    boolean isCreate = currentId == null;
    Map<String, String> errors = new LinkedHashMap<>();

    String name = Validate.requiredString(errors, "name", "Tên quyền", dto.getName(), ROLE_NAME_MAX_LENGTH);
    String description = Validate.optionalString(errors, "description", "Mô tả", dto.getDescription(),
        DESCRIPTION_MAX_LENGTH);

    if (name != null) {
      roleRepository.findByName(name)
          .filter(other -> isCreate || other.getId() != currentId)
          .ifPresent(other -> Validate.reject(errors, "name", "Tên quyền đã tồn tại"));
    }
    Validate.throwIfAny(errors);

    Role role = new Role();
    role.setName(name);
    role.setDescription(description);
    return role;
  }

  private Role getOrThrow(int id) {
    return roleRepository
        .findById(id)
        .orElseThrow(() -> new NoSuchElementException("Không tìm thấy quyền với id = " + id));
  }

  private static RoleResponseDTO toDTO(Role role) {
    RoleResponseDTO dto = new RoleResponseDTO();

    dto.setId(role.getId());
    dto.setName(role.getName());
    dto.setDescription(role.getDescription());
    dto.setCreatedAt(role.getCreatedAt());
    dto.setUpdatedAt(role.getUpdatedAt());

    return dto;
  }
}
