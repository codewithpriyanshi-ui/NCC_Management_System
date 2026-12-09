/**
 * Custom checked exception thrown for invalid attendance statuses
 * or duplicate attendance entries for the same cadet and parade date.
 */
public class InvalidAttendanceException extends Exception {
    private static final long serialVersionUID = 1L;

    public InvalidAttendanceException(String message) {
        super(message);
    }
}
