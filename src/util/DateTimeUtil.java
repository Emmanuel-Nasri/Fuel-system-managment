package util;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for date and time operations.
 */
public class DateTimeUtil {

    private static final String DEFAULT_PATTERN = "yyyy-MM-dd HH:mm:ss";

    /**
     * Converts an Instant to a formatted string.
     * @param instant the instant to format
     * @return formatted date-time string
     */
    public static String formatInstant(Instant instant) {
        if (instant == null) return "";
        LocalDateTime ldt = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
        return ldt.format(DateTimeFormatter.ofPattern(DEFAULT_PATTERN));
    }

    /**
     * Gets current date-time as formatted string.
     * @return formatted current date-time
     */
    public static String now() {
        return formatInstant(Instant.now());
    }

    /**
     * Parses a string to LocalDateTime using default pattern.
     * @param dateTimeStr formatted string
     * @return LocalDateTime object
     */
    public static LocalDateTime parse(String dateTimeStr) {
        return LocalDateTime.parse(dateTimeStr, DateTimeFormatter.ofPattern(DEFAULT_PATTERN));
    }
}
