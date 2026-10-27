package exceptions;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class ValidationException extends RuntimeException {

  private static final long serialVersionUID = 1L;

  private final LinkedHashMap<String, String> errors;

  public ValidationException(Map<String, String> errors) {
    super("Validation failed: " + errors);
    this.errors = new LinkedHashMap<>(errors);
  }

  public Map<String, String> getErrors() {
    return Collections.unmodifiableMap(errors);
  }

}
