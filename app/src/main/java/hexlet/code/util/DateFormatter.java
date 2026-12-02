package hexlet.code.util;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public final class DateFormatter {
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm").withZone(ZoneId.systemDefault());

    private DateFormatter() {
    }

    public static String format(Instant instant) {
        return instant == null ? "" : FORMATTER.format(instant);
    }
}
