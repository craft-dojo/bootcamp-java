package helpers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

import exceptions.BadRequestException;

public final class Parse {

  public static final String DATE_PATTERN = "dd/MM/yyyy";

  private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter
      .ofPattern("dd/MM/uuuu")
      .withResolverStyle(ResolverStyle.STRICT);

  public static String trim(String value) {
    return value == null ? "" : value.trim();
  }

  public static int integer(String value) {
    String text = trim(value);

    if (text.isEmpty()) {
      throw new BadRequestException("Số nguyên không được để trống");
    }

    try {
      return Integer.parseInt(text);
    } catch (NumberFormatException e) {
      throw new BadRequestException("Không phải số nguyên hợp lệ", e);
    }
  }

  public static LocalDate localDate(String value) {
    String text = trim(value);
    if (text.isEmpty()) {
      throw new BadRequestException("Ngày không được để trống");
    }
    try {
      return LocalDate.parse(text, DATE_FORMAT);
    } catch (DateTimeParseException e) {
      throw new BadRequestException("Ngày phải theo định dạng " + DATE_PATTERN, e);
    }
  }

  public static LocalDate isoDate(String value) {
    String text = trim(value);
    if (text.isEmpty()) {
      throw new BadRequestException("Ngày không được để trống");
    }
    try {
      return LocalDate.parse(text);
    } catch (DateTimeParseException e) {
      throw new BadRequestException("Ngày phải theo định dạng yyyy-MM-dd", e);
    }
  }

}
