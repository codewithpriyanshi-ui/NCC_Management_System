import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Represents a single parade attendance record for an NCC Cadet.
 */
public class Attendance {
    private final String regtNo;
    private final String date;
    private String status;

    public Attendance(String regtNo, String date, String status) throws InvalidAttendanceException {
        this.regtNo = Cadet.validateRegtNo(regtNo);
        this.date = validateDate(date);
        this.status = validateStatus(status);
    }

    private static String validateStatus(String status) throws InvalidAttendanceException {
        if (status == null || status.trim().isEmpty()) {
            throw new InvalidAttendanceException("Attendance status cannot be empty. Use P/PRESENT or A/ABSENT.");
        }
        String normalized = status.trim().toUpperCase();
        if (normalized.equals("P") || normalized.equals("PRESENT")) {
            return "PRESENT";
        } else if (normalized.equals("A") || normalized.equals("ABSENT")) {
            return "ABSENT";
        } else {
            throw new InvalidAttendanceException(
                "Invalid attendance status '" + status + "'. Allowed values: PRESENT (P) or ABSENT (A)."
            );
        }
    }

    /**
     * Validates a date string in strict YYYY-MM-DD format.
     */
    public static String validateDate(String date) {
        if (date == null || date.trim().isEmpty()) {
            throw new IllegalArgumentException("Date cannot be empty.");
        }
        try {
            return LocalDate.parse(date.trim()).toString();
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date '" + date + "'. Expected YYYY-MM-DD (e.g., 2026-12-09).");
        }
    }

    public String getRegtNo() {
        return regtNo;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) throws InvalidAttendanceException {
        this.status = validateStatus(status);
    }

    @Override
    public String toString() {
        return String.format("Date: %-10s | Regt No: %-14s | Status: %s", date, regtNo, status);
    }
}
