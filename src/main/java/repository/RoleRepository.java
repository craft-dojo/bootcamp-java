package repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import model.Role;

public class RoleRepository {
  private final List<Role> mockData = new ArrayList<>();

  public RoleRepository() {
    LocalDateTime now = LocalDateTime.now();

    Role role1 = new Role();
    role1.setId(0);
    role1.setName("ADMIN");
    role1.setDescription("Quản trị viên");
    role1.setCreatedAt(now);
    Role role2 = new Role();
    role2.setId(1);
    role2.setName("MANAGER");
    role2.setDescription("Quản lý");
    role2.setCreatedAt(now);
    Role role3 = new Role();
    role3.setId(2);
    role3.setName("EMPLOYEE");
    role3.setDescription("Nhân viên");
    role3.setCreatedAt(now);

    mockData.add(role1);
    mockData.add(role2);
    mockData.add(role3);
  }

  public List<Role> findAll() {
    return List.copyOf(mockData);
  }

}
