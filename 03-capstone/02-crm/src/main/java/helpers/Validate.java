package helpers;

import java.time.LocalDate;
import java.util.Map;

import exceptions.BadRequestException;
import exceptions.ValidationException;

public class Validate {

  // common ----------------------------------------------------------------

  public static void throwIfAny(Map<String, String> errors) {
    if (!errors.isEmpty()) {
      throw new ValidationException(errors);
    }
  }

  public static void reject(Map<String, String> errors, String field, String message) {
    errors.putIfAbsent(field, message);
  }

  // String ----------------------------------------------------------------

  public static String requiredString(Map<String, String> errors, String field, String label, String value,
      int maxLength) {
    return Validate.string(errors, field, label, value, maxLength, true);
  }

  public static String optionalString(Map<String, String> errors, String field, String label, String value,
      int maxLength) {
    return Validate.string(errors, field, label, value, maxLength, false);
  }

  // Integer ----------------------------------------------------------------

  public static Integer requiredInteger(Map<String, String> errors, String field, String label, String value,
      int min, int max) {
    return integer(errors, field, label, value, min, max, true);
  }

  public static Integer optionalInteger(Map<String, String> errors, String field, String label, String value,
      int min, int max) {
    return integer(errors, field, label, value, min, max, false);
  }

  // Date -------------------------------------------------------------------

  public static LocalDate requiredDate(Map<String, String> errors, String field, String label, String value) {
    return date(errors, field, label, value, true);
  }

  public static LocalDate optionalDate(Map<String, String> errors, String field, String label, String value) {
    return date(errors, field, label, value, false);
  }

  // internal helpers -------------------------------------------------------

  private static Integer integer(Map<String, String> errors, String field, String label, String value, int min, int max,
      boolean required) {
    String text = Parse.trim(value);
    if (text.isEmpty()) {
      if (required) {
        reject(errors, field, label + " không được để trống");
      }
      return null;
    }
    int number;
    try {
      number = Parse.integer(text);
    } catch (BadRequestException e) {
      reject(errors, field, label + " phải là số nguyên");
      return null;
    }
    if (number < min || number > max) {
      reject(errors, field, label + " phải từ " + min + " đến " + max);
      return null;
    }
    return number;
  }

  private static String string(Map<String, String> errors, String field, String label, String value, int maxLength,
      boolean required) {
    String text = Parse.trim(value);

    if (text.isEmpty()) {
      if (required) {
        reject(errors, field, label + " không được để trống");
        return null;
      }
      return text;
    }
    if (text.length() > maxLength) {
      reject(errors, field, label + " tối đa " + maxLength + " ký tự");
      return null;
    }
    return text;
  }

  private static LocalDate date(Map<String, String> errors, String field, String label, String value,
      boolean required) {
    String text = Parse.trim(value);
    if (text.isEmpty()) {
      if (required) {
        reject(errors, field, label + " không được để trống");
      }
      return null;
    }
    try {
      return Parse.isoDate(text);
    } catch (BadRequestException e) {
      reject(errors, field, label + " không hợp lệ");
      return null;
    }
  }

}
