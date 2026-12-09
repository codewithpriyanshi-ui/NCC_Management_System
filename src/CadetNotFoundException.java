/**
 * Custom checked exception thrown when a cadet cannot be found
 * by registration number in the system.
 */
public class CadetNotFoundException extends Exception {
    private static final long serialVersionUID = 1L;

    public CadetNotFoundException(String message) {
        super(message);
    }
}
