package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Conversion {

    private final String from;
    private final String to;
    private final double originalValue;
    private final double convertedValue;
    private final LocalDateTime dateTime;

    public Conversion(String from, String to,
                      double originalValue, double convertedValue) {
        this.from = from;
        this.to = to;
        this.originalValue = originalValue;
        this.convertedValue = convertedValue;
        this.dateTime = LocalDateTime.now();
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        return String.format(
                "%s | %.2f %s → %.2f %s",
                dateTime.format(formatter),
                originalValue,
                from,
                convertedValue,
                to
        );
    }
}