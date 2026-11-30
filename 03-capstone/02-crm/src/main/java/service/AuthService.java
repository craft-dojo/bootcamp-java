package service;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

import org.mindrot.jbcrypt.BCrypt;

import dto.request.LoginFormDTO;
import exceptions.ValidationException;
import helpers.Validate;
import model.User;
import repository.UserRepository;

public class AuthService {

  private static final int EMAIL_MAX_LENGTH = 255;
  private static final int PASSWORD_MAX_LENGTH = 72;
  private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
  private static final String MSG_INVALID_CREDENTIALS = "Email hoặc mật khẩu không đúng";

  private final UserRepository userRepository;

  public AuthService() {
    userRepository = new UserRepository();
  }

  public User login(LoginFormDTO dto) {
    User user = validateAndBuild(dto);
    return user;
  }

  private User validateAndBuild(LoginFormDTO dto) {
    Map<String, String> fieldErrors = new LinkedHashMap<>();

    String email = Validate.requiredString(fieldErrors, "email", "Email", dto.getEmail(), EMAIL_MAX_LENGTH);
    String password = Validate.requiredString(fieldErrors, "password", "Mật khẩu", dto.getPassword(),
        PASSWORD_MAX_LENGTH);

    if (email != null && !EMAIL_PATTERN.matcher(email).matches()) {
      Validate.reject(fieldErrors, "email", "Email không hợp lệ");
    }

    if (!fieldErrors.isEmpty()) {
      throw loginError("Vui lòng nhập email và mật khẩu hợp lệ");
    }

    User user = userRepository.findByEmail(email).orElse(null);
    if (user == null || !passwordMatches(password, user.getPassword())) {
      throw loginError(MSG_INVALID_CREDENTIALS);
    }

    user.setPassword(null);
    return user;
  }

  private static boolean passwordMatches(String raw, String hash) {
    if (hash == null) {
      return false;
    }
    try {
      return BCrypt.checkpw(raw, hash);
    } catch (IllegalArgumentException e) {
      return false;
    }
  }

  private static ValidationException loginError(String message) {
    Map<String, String> errors = new LinkedHashMap<>();
    errors.put("message", message);
    return new ValidationException(errors);
  }
}
