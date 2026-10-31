package service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.regex.Pattern;

import org.mindrot.jbcrypt.BCrypt;

import dto.request.UserFormDTO;
import dto.response.TaskResponseDTO;
import dto.response.UserDetailsDTO;
import dto.response.UserResponseDTO;
import helpers.Util;
import helpers.Validate;
import model.StatusId;
import model.Task;
import model.User;
import repository.RoleRepository;
import repository.TaskRepository;
import repository.UserRepository;

public class UserService {

  private static final int NAME_MAX_LENGTH = 100;
  private static final int EMAIL_MAX_LENGTH = 255;
  private static final int PHONE_MAX_LENGTH = 20;
  private static final int COUNTRY_MAX_LENGTH = 56;
  private static final int PASSWORD_MIN_LENGTH = 6;
  private static final int PASSWORD_MAX_LENGTH = 72;

  private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
  private static final Pattern PHONE_PATTERN = Pattern.compile("^[0-9+\\-\\s()]+$");

  private final UserRepository userRepository;
  private final RoleRepository roleRepository;
  private final TaskRepository taskRepository;

  public UserService() {
    this.userRepository = new UserRepository();
    this.roleRepository = new RoleRepository();
    this.taskRepository = new TaskRepository();
  }

  public List<UserResponseDTO> getAll() {
    return userRepository
        .findAll()
        .stream()
        .map(User::toDTO)
        .toList();
  }

  public UserResponseDTO findById(int id) {
    return User.toDTO(getOrThrow(id));
  }

  public UserDetailsDTO findDetails(int id) {
    UserResponseDTO user = findById(id);

    List<TaskResponseDTO> tasks = taskRepository
        .findByUserId(id)
        .stream()
        .map(Task::toDTO)
        .toList();

    List<TaskResponseDTO> todo = TaskService.filterByStatus(tasks, StatusId.TODO);
    List<TaskResponseDTO> inProgress = TaskService.filterByStatus(tasks, StatusId.IN_PROGRESS);
    List<TaskResponseDTO> done = TaskService.filterByStatus(tasks, StatusId.DONE);
    int total = tasks.size();

    UserDetailsDTO userDetailsDTO = new UserDetailsDTO();
    userDetailsDTO.setUser(user);
    userDetailsDTO.setTodoTasks(todo);
    userDetailsDTO.setInProgressTasks(inProgress);
    userDetailsDTO.setDoneTasks(done);
    userDetailsDTO.setTodoPercent(Util.percent(todo.size(), total));
    userDetailsDTO.setInProgressPercent(Util.percent(inProgress.size(), total));
    userDetailsDTO.setDonePercent(Util.percent(done.size(), total));

    return userDetailsDTO;
  }

  public boolean create(UserFormDTO dto) {
    User user = validateAndBuild(dto, null);
    return userRepository.save(user);
  }

  public boolean update(int id, UserFormDTO dto) {
    getOrThrow(id);

    User user = validateAndBuild(dto, id);
    user.setId(id);

    return userRepository.update(user);
  }

  public boolean delete(int id) {
    return userRepository.deleteById(id);
  }

  private User validateAndBuild(UserFormDTO dto, Integer currentId) {
    boolean isCreate = currentId == null;

    Map<String, String> errors = new LinkedHashMap<>();

    String firstName = Validate.requiredString(errors, "firstName", "First name", dto.getFirstName(),
        NAME_MAX_LENGTH);
    String lastName = Validate.requiredString(errors, "lastName", "Last name", dto.getLastName(),
        NAME_MAX_LENGTH);
    String email = Validate.requiredString(errors, "email", "Email", dto.getEmail(), EMAIL_MAX_LENGTH);
    String phone = Validate.optionalString(errors, "phone", "Số điện thoại", dto.getPhone(), PHONE_MAX_LENGTH);
    String country = Validate.requiredString(errors, "country", "Quốc gia", dto.getCountry(),
        COUNTRY_MAX_LENGTH);
    Integer roleId = Validate.requiredInteger(errors, "roleId", "Quyền", dto.getRoleId(), 1, Integer.MAX_VALUE);
    String password = isCreate
        ? Validate.requiredString(errors, "password", "Mật khẩu", dto.getPassword(), PASSWORD_MAX_LENGTH)
        : Validate.optionalString(errors, "password", "Mật khẩu", dto.getPassword(), PASSWORD_MAX_LENGTH);

    if (email != null && !EMAIL_PATTERN.matcher(email).matches()) {
      Validate.reject(errors, "email", "Email không hợp lệ");
    }
    if (phone != null && !phone.isEmpty() && !PHONE_PATTERN.matcher(phone).matches()) {
      Validate.reject(errors, "phone", "Số điện thoại không hợp lệ");
    }
    if (password != null && !password.isEmpty() && password.length() < PASSWORD_MIN_LENGTH) {
      Validate.reject(errors, "password", "Mật khẩu tối thiểu " + PASSWORD_MIN_LENGTH + " ký tự");
    }
    if (email != null) {
      userRepository.findByEmail(email)
          .filter(other -> isCreate || other.getId() != currentId)
          .ifPresent(other -> Validate.reject(errors, "email", "Email đã tồn tại"));
    }
    if (roleId != null && roleRepository.findById(roleId).isEmpty()) {
      Validate.reject(errors, "roleId", "Quyền không tồn tại");
    }
    Validate.throwIfAny(errors);

    User user = new User();
    user.setFirstName(firstName);
    user.setLastName(lastName);
    user.setEmail(email);
    user.setPhone(phone);
    user.setCountry(country);
    user.setRoleId(roleId);
    user.setPassword(password.isEmpty() ? null : hashPassword(password));

    return user;
  }

  private static String hashPassword(String raw) {
    return BCrypt.hashpw(raw, BCrypt.gensalt(12));
  }

  private User getOrThrow(int id) {
    return userRepository
        .findById(id)
        .orElseThrow(() -> new NoSuchElementException("Không tìm thấy người dùng với id = " + id));
  }

}
