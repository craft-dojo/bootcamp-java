package helpers;

import java.util.Map;

public final class FormState<T> {

  private final Integer id;
  private final T values;
  private final Map<String, String> errors;

  private FormState(Integer id, T values, Map<String, String> errors) {
    this.id = id;
    this.values = values;
    this.errors = errors;
  }

  public static <T> FormState<T> forCreate(T values) {
    return new FormState<>(null, values, Map.of());
  }

  public static <T> FormState<T> forEdit(int id, T values) {
    return new FormState<>(id, values, Map.of());
  }

  public FormState<T> withErrors(Map<String, String> errors) {
    return new FormState<>(id, values, errors);
  }

  public boolean isEdit() {
    return id != null;
  }

  public Integer getId() {
    return id;
  }

  public T getValues() {
    return values;
  }

  public Map<String, String> getErrors() {
    return errors;
  }
}
