/**
 * Custom checked exception thrown when attempting to register a cadet
 * with a duplicate registration number or duplicate camp enrollment.
 */
public class DuplicateCadetException extends Exception {
    private static final long serialVersionUID = 1L;

    public DuplicateCadetException(String message) {
        super(message);
    }
}
